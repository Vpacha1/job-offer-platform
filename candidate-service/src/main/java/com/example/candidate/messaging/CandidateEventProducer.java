package com.example.candidate.messaging;

import com.example.candidate.dto.CandidateCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class CandidateEventProducer {

    private final KafkaTemplate<String, CandidateCreatedEvent> kafkaTemplate;

    @Value("${app.kafka.topics.candidate-created}")
    private String candidateCreatedTopic;

    public void sendCandidateCreatedEvent(CandidateCreatedEvent event) {
        kafkaTemplate.send(candidateCreatedTopic, event.getCandidateId().toString(), event);
    }
}
