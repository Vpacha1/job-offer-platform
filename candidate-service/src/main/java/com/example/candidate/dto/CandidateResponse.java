package com.example.candidate.dto;

import com.example.candidate.model.CandidateGrade;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CandidateResponse {

    private UUID id;
    private String name;
    private CandidateGrade grade;
    private Integer yearsOfExperience;
    private BigDecimal currentSalary;
    private Instant createdAt;
}
