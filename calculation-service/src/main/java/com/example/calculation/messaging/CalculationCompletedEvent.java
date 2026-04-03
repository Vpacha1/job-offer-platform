package com.example.calculation.messaging;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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
