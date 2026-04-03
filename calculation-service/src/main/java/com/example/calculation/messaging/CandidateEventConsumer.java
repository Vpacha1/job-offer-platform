package com.example.calculation.messaging;

import com.example.calculation.model.CalculationResult;
import com.example.calculation.service.CalculationCacheService;
import com.example.calculation.service.CalculationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class CandidateEventConsumer {

    private final CalculationService calculationService;
    private final CalculationCacheService calculationCacheService;
    private final CalculationEventProducer calculationEventProducer;

    @KafkaListener(topics = "${app.kafka.topics.candidate-created}")
    public void handleCandidateCreated(CandidateCreatedEvent event) {
        CalculationResult result = calculationService.calculate(event);

        calculationCacheService.save(result);

        CalculationCompletedEvent completedEvent = CalculationCompletedEvent.builder()
                .eventId(UUID.randomUUID())
                .candidateId(result.getCandidateId())
                .recommendedSalary(result.getRecommendedSalary())
                .experienceCoefficient(result.getExperienceCoefficient())
                .gradeCoefficient(result.getGradeCoefficient())
                .calculatedAt(result.getCalculatedAt())
                .build();

        calculationEventProducer.sendCalculationCompletedEvent(completedEvent);
        log.info("Calculation completed and published: {}", completedEvent);
    }
}