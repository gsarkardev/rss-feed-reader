# Implementation Plan: MVP Subscription Management

**Branch**: `001-subscription-mvp` | **Date**: 2026-06-02 | **Spec**: [spec.md](spec.md)

**Input**: Feature specification from `/specs/001-subscription-mvp/spec.md`

**Note**: This template is filled in by the `/speckit.plan` command. See `.specify/templates/plan-template.md` for the execution workflow.

## Summary

Build the MVP of an RSS feed reader: a web application that allows a single local
user to add feed subscriptions by URL and view the subscription list. No feed
fetching, parsing, or persistence is required. The backend exposes REST APIs for
add/list subscriptions using in-memory storage. The frontend provides a simple
Bootstrap-styled Angular UI with a URL input field and subscription list display.

## Technical Context

**Language/Version**: Java 21 (backend), TypeScript (Angular frontend)

**Primary Dependencies**: Spring Boot 3.x (Spring Web, Spring Boot Test),
Angular, Bootstrap

**Storage**: In-memory only (ConcurrentHashMap or List for MVP)

**Testing**: JUnit 5, Mockito, Spring Boot integration tests (backend);
Angular testing utilities (frontend)

**Target Platform**: Modern web browser (local development on localhost)

**Project Type**: Web application (Spring Boot backend + Angular frontend)

**Performance Goals**: N/A — single user, local deployment

**Constraints**: In-memory storage only; data lost on restart; single user;
no feed fetching or parsing

**Scale/Scope**: Single user on local machine; MVP scope includes add
subscription + list subscriptions only

## Constitution Check

*GATE: Must pass before Phase 0 research. Re-check after Phase 1 design.*

**Principle I — MVP-First Delivery**: PASS. This feature IS the MVP.
Subscription management is the smallest viable increment. Feed fetching and
advanced features are deferred.

**Principle II — Clear API Contracts**: GATE. API contracts (POST/GET
subscriptions endpoints) MUST be documented in `contracts/` before
implementation. Passes with Phase 1 output.

**Principle III — Test-First (NON-NEGOTIABLE)**: GATE. Tests MUST be written
and failing before implementation. Passes when test tasks are included in
Phase 2.

**Principle IV — Separation of Concerns**: GATE. Backend handles
API/logic/storage; frontend handles UI. Project structure MUST reflect this
separation.

**Principle V — Simplicity & Maintainability**: PASS. In-memory storage, no
unnecessary frameworks, YAGNI applied. No complexity justification needed.

**No violations detected.** All gates pass with Phase 1 design artifacts and
Phase 2 test tasks.

## Project Structure

### Documentation (this feature)

```text
specs/001-subscription-mvp/
├── plan.md              # This file (/speckit.plan command output)
├── research.md          # Phase 0 output (/speckit.plan command)
├── data-model.md        # Phase 1 output (/speckit.plan command)
├── quickstart.md        # Phase 1 output (/speckit.plan command)
├── contracts/           # Phase 1 output (/speckit.plan command)
└── tasks.md             # Phase 2 output (/speckit.tasks command - NOT created by /speckit.plan)
```

### Source Code (repository root)

```text
backend/
├── src/
│   ├── main/java/com/example/rssreader/
│   │   ├── controller/
│   │   │   └── SubscriptionController.java
│   │   ├── service/
│   │   │   └── SubscriptionService.java
│   │   ├── repository/
│   │   │   └── InMemorySubscriptionRepository.java
│   │   ├── model/
│   │   │   └── Subscription.java
│   │   └── config/
│   │       └── CorsConfig.java
│   └── test/java/com/example/rssreader/
│       ├── controller/
│       │   └── SubscriptionControllerTest.java
│       └── service/
│           └── SubscriptionServiceTest.java

frontend/
├── src/app/
│   ├── components/
│   │   └── subscription-list/
│   ├── services/
│   │   └── subscription.service.ts
│   ├── models/
│   │   └── subscription.model.ts
│   └── pages/
│       └── subscriptions-page/
└── src/environments/
    └── environment.ts
```

**Structure Decision**: Option 2 — Web application with separate `backend/`
(Spring Boot) and `frontend/` (Angular) directories. This matches the
Separation of Concerns principle and the stakeholder TechStack.

## Complexity Tracking

> **Fill ONLY if Constitution Check has violations that must be justified**

No violations detected. Complexity Tracking is not required.
