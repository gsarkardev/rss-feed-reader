# Research: MVP Subscription Management

## Language & Framework

- **Decision**: Spring Boot 3.x (Java 21) + Angular + Bootstrap
- **Rationale**: Stakeholder TechStack document specifies these as the project
  technology choices. Spring Boot provides rapid REST API development. Angular
  with Bootstrap enables quick UI prototyping.
- **Alternatives considered**: Flask + React (not chosen — tech stack is
  pre-defined by stakeholders)

## Storage

- **Decision**: In-memory storage using ConcurrentHashMap
- **Rationale**: MVP explicitly requires no persistence. ConcurrentHashMap
  provides thread-safe storage without a database.
- **Alternatives considered**: File-based JSON storage (rejected — adds
  complexity not needed for MVP)

## API Design

- **Decision**: RESTful JSON API with two endpoints:
  `POST /api/subscriptions` and `GET /api/subscriptions`
- **Rationale**: Clean, standard REST pattern. JSON is the standard for
  Angular-Spring Boot communication.
- **Alternatives considered**: GraphQL (overkill for 2 endpoints)

## Testing

- **Decision**: JUnit 5 + Mockito for backend unit/integration tests; Angular
  testing utilities for frontend
- **Rationale**: Industry standard for Spring Boot and Angular. The
  Test-First principle requires testing infrastructure from day one.
- **Alternatives considered**: None — testing tools are pre-defined

## CORS

- **Decision**: Allow `http://localhost:4200` (Angular dev server)
- **Rationale**: Frontend runs on port 4200, backend on port 8080 during
  development. CORS must be configured to allow browser requests.
- **Alternatives considered**: Same-origin deployment (not applicable —
  different ports during development)

## Frontend State Management

- **Decision**: Service-based state with manual refresh
- **Rationale**: MVP has only two operations (add, list). Angular services
  with RxJS BehaviorSubject provide sufficient reactive state without
  additional libraries.
- **Alternatives considered**: NgRx (overkill for MVP scope)
