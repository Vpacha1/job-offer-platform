package com.example.candidate.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "candidates")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Candidate {
    @Id
    @GeneratedValue
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CandidateGrade grade;

    @Column(nullable = false)
    private Integer yearsOfExperience;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal currentSalary;

    @Column(nullable = false)
    private Instant createdAt;


}
