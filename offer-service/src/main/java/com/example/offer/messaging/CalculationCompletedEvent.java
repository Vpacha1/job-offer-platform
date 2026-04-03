package com.example.offer.messaging;

import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CalculationCompletedEvent {

    private UUID eventId;
    private UUID candidateId;
    private BigDecimal recommendedSalary;
    private double experienceCoefficient;
    private double gradeCoefficient;
    private Instant calculatedAt;
}
