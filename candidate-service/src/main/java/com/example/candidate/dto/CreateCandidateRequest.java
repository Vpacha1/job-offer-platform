package com.example.candidate.dto;

import com.example.candidate.model.CandidateGrade;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateCandidateRequest {

    @NotBlank
    @Size(max = 255)
    private String name;

    @NotNull
    private CandidateGrade grade;

    @NotNull
    @Min(0)
    @Max(50)
    private Integer yearsOfExperience;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = false)
    private BigDecimal currentSalary;
}
