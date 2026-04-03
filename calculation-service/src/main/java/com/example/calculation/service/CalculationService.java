package com.example.calculation.service;


import com.example.calculation.messaging.CandidateCreatedEvent;
import com.example.calculation.model.CalculationResult;
import com.example.calculation.model.CandidateGrade;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;

@Service
public class CalculationService {

    public CalculationResult calculate(CandidateCreatedEvent event) {
        double experienceCoefficient = calculateExperienceCoefficient(event.getYearsOfExperience());
        double gradeCoefficient = calculateGradeCoefficient(event.getGrade());

        BigDecimal recommendedSalary = event.getCurrentSalary()
                .multiply(BigDecimal.valueOf(experienceCoefficient))
                .multiply(BigDecimal.valueOf(gradeCoefficient));

        return CalculationResult.builder()
                .candidateId(event.getCandidateId())
                .recommendedSalary(recommendedSalary)
                .experienceCoefficient(experienceCoefficient)
                .gradeCoefficient(gradeCoefficient)
                .calculatedAt(Instant.now())
                .build();
    }

    private double calculateExperienceCoefficient(int years) {
        if (years < 2) return 1.0;
        if (years < 5) return 1.2;
        return 1.5;
    }

    private double calculateGradeCoefficient(CandidateGrade grade) {
        return switch (grade) {
            case JUNIOR -> 0.8;
            case MIDDLE -> 1.0;
            case SENIOR -> 1.3;
        };
    }
}
