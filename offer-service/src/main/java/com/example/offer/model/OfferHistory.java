package com.example.offer.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "offer_history")
public class OfferHistory {

    @Id
    private String id;

    private UUID candidateId;
    private BigDecimal salary;
    private double experienceCoefficient;
    private double gradeCoefficient;
    private Instant createdAt;
}