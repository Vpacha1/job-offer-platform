package com.example.calculation.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CalculationResult implements Serializable {

    private UUID candidateId;
    private BigDecimal recommendedSalary;
    private double experienceCoefficient;
    private double gradeCoefficient;
    private Instant calculatedAt;
}
