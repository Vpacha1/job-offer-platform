package com.example.candidate.service;

import com.example.candidate.dto.CandidateCreatedEvent;
import com.example.candidate.dto.CandidateResponse;
import com.example.candidate.dto.CreateCandidateRequest;
import com.example.candidate.exception.CandidateNotFoundException;
import com.example.candidate.mapper.CandidateMapper;
import com.example.candidate.messaging.CandidateEventProducer;
import com.example.candidate.model.Candidate;
import com.example.candidate.repository.CandidateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CandidateService {

    private final CandidateRepository candidateRepository;
    private final CandidateMapper candidateMapper;
    private final CandidateEventProducer candidateEventProducer;

    @Transactional
    public CandidateResponse createCandidate(CreateCandidateRequest request) {
        Candidate candidate = Candidate.builder()
                .name(request.getName())
                .grade(request.getGrade())
                .yearsOfExperience(request.getYearsOfExperience())
                .currentSalary(request.getCurrentSalary())
                .createdAt(Instant.now())
                .build();

        Candidate savedCandidate = candidateRepository.save(candidate);

        CandidateCreatedEvent event = CandidateCreatedEvent.builder()
                .eventId(UUID.randomUUID())
                .candidateId(savedCandidate.getId())
                .name(savedCandidate.getName())
                .grade(savedCandidate.getGrade())
                .yearsOfExperience(savedCandidate.getYearsOfExperience())
                .currentSalary(savedCandidate.getCurrentSalary())
                .createdAt(savedCandidate.getCreatedAt())
                .build();

        candidateEventProducer.sendCandidateCreatedEvent(event);

        return candidateMapper.toResponse(savedCandidate);
    }

    public CandidateResponse getCandidateById(UUID id) {
        Candidate candidate = candidateRepository.findById(id)
                .orElseThrow(() -> new CandidateNotFoundException("Candidate not found with id: " + id));

        return candidateMapper.toResponse(candidate);
    }
}
