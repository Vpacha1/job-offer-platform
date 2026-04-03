package com.example.calculation.messaging;

import com.example.calculation.model.CandidateGrade;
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
public class CandidateCreatedEvent {

    private UUID eventId;
    private UUID candidateId;
    private String name;
    private CandidateGrade grade;
    private Integer yearsOfExperience;
    private BigDecimal currentSalary;
    private Instant createdAt;
}
