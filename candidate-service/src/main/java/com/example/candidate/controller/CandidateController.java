package com.example.candidate.controller;

import com.example.candidate.dto.CandidateResponse;
import com.example.candidate.dto.CreateCandidateRequest;
import com.example.candidate.service.CandidateService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/candidates")
@RequiredArgsConstructor
public class CandidateController {

    private final CandidateService candidateService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CandidateResponse createCandidate(@Valid @RequestBody CreateCandidateRequest request) {
        return candidateService.createCandidate(request);
    }

    @GetMapping("/{id}")
    public CandidateResponse getCandidateById(@PathVariable UUID id) {
        return candidateService.getCandidateById(id);
    }
}
