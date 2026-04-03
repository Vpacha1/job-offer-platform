package com.example.offer.service;

import com.example.offer.exception.OfferNotFoundException;
import com.example.offer.messaging.CalculationCompletedEvent;
import com.example.offer.model.Offer;
import com.example.offer.model.OfferHistory;
import com.example.offer.repository.OfferHistoryRepository;
import com.example.offer.repository.OfferRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OfferService {

    private final OfferRepository offerRepository;
    private final OfferHistoryRepository offerHistoryRepository;

    @Transactional
    public Offer createOffer(CalculationCompletedEvent event) {
        Offer offer = Offer.builder()
                .candidateId(event.getCandidateId())
                .salary(event.getRecommendedSalary())
                .experienceCoefficient(event.getExperienceCoefficient())
                .gradeCoefficient(event.getGradeCoefficient())
                .createdAt(Instant.now())
                .build();

        Offer savedOffer = offerRepository.save(offer);

        OfferHistory history = OfferHistory.builder()
                .candidateId(event.getCandidateId())
                .salary(event.getRecommendedSalary())
                .experienceCoefficient(event.getExperienceCoefficient())
                .gradeCoefficient(event.getGradeCoefficient())
                .createdAt(savedOffer.getCreatedAt())
                .build();

        offerHistoryRepository.save(history);

        return savedOffer;
    }

    public Offer getLatestOffer(UUID candidateId) {
        return offerRepository.findFirstByCandidateIdOrderByCreatedAtDesc(candidateId)
                .orElseThrow(() -> new OfferNotFoundException("Offer not found for candidate id: " + candidateId));
    }

    public List<OfferHistory> getOfferHistory(UUID candidateId) {
        return offerHistoryRepository.findByCandidateIdOrderByCreatedAtDesc(candidateId);
    }
}