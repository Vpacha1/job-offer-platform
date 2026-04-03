package com.example.offer.repository;

import com.example.offer.model.OfferHistory;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.UUID;

public interface OfferHistoryRepository extends MongoRepository<OfferHistory, String> {

    List<OfferHistory> findByCandidateIdOrderByCreatedAtDesc(UUID candidateId);
}