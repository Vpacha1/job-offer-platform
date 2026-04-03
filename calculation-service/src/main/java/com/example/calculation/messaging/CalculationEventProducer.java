package com.example.calculation.messaging;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CalculationEventProducer {

    private final KafkaTemplate<String, CalculationCompletedEvent> kafkaTemplate;

    @Value("${app.kafka.topics.calculation-completed}")
    private String calculationCompletedTopic;

    public void sendCalculationCompletedEvent(CalculationCompletedEvent event) {
        kafkaTemplate.send(calculationCompletedTopic, event.getCandidateId().toString(), event);
    }
}
