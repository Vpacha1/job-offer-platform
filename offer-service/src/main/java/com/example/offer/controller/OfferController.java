package com.example.offer.controller;

import com.example.offer.model.Offer;
import com.example.offer.model.OfferHistory;
import com.example.offer.service.OfferService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/offers")
@RequiredArgsConstructor
public class OfferController {

    private final OfferService offerService;

    @GetMapping("/{candidateId}")
    public Offer getLatestOffer(@PathVariable UUID candidateId) {
        return offerService.getLatestOffer(candidateId);
    }

    @GetMapping("/{candidateId}/history")
    public List<OfferHistory> getOfferHistory(@PathVariable UUID candidateId) {
        return offerService.getOfferHistory(candidateId);
    }
}