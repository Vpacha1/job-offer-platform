package com.example.offer.messaging;

import com.example.offer.service.OfferService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class CalculationEventConsumer {

    private final OfferService offerService;

    @KafkaListener(topics = "${app.kafka.topics.calculation-completed}")
    public void handleCalculationCompleted(CalculationCompletedEvent event) {
        offerService.createOffer(event);
        log.info("Offer created for candidate {}", event.getCandidateId());
    }
}