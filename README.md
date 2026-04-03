# Job Offer Platform

Микросервисная система для оценки кандидатов на позицию Java-разработчика и формирования рекомендованного оффера.

## Архитектура

Система состоит из 3 микросервисов:

- **Candidate Service** — принимает и хранит данные кандидата в PostgreSQL, публикует `CandidateCreatedEvent`
- **Calculation Service** — слушает события, рассчитывает коэффициенты, кеширует результат в Redis, публикует `CalculationCompletedEvent`
- **Offer Service** — формирует оффер, хранит текущие офферы и историю в MongoDB

Взаимодействие сервисов происходит **только через Kafka**.  
Прямые REST-вызовы между микросервисами отсутствуют.

## Технологии

- Java 17
- Spring Boot
- Gradle
- PostgreSQL
- Redis
- MongoDB
- Apache Kafka
- Docker
- Docker Compose

## Структура проекта

```text
job-offer-platform/
├── candidate-service
├── calculation-service
├── offer-service
├── docker-compose.yml
└── README.md