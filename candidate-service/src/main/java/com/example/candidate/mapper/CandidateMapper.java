package com.example.candidate.mapper;

import com.example.candidate.dto.CandidateResponse;
import com.example.candidate.model.Candidate;
import org.springframework.stereotype.Component;

@Component
public class CandidateMapper {

    public CandidateResponse toResponse(Candidate candidate) {
        return CandidateResponse.builder()
                .id(candidate.getId())
                .name(candidate.getName())
                .grade(candidate.getGrade())
                .yearsOfExperience(candidate.getYearsOfExperience())
                .currentSalary(candidate.getCurrentSalary())
                .createdAt(candidate.getCreatedAt())
                .build();
    }
}
