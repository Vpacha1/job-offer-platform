package com.example.offer.repository;

import com.example.offer.model.Offer;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;
import java.util.UUID;

public interface OfferRepository extends MongoRepository<Offer, String> {

    Optional<Offer> findFirstByCandidateIdOrderByCreatedAtDesc(UUID candidateId);
}