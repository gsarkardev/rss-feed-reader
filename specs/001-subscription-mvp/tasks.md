---
description: "Task list for MVP Subscription Management"
---

# Tasks: MVP Subscription Management

**Input**: Design documents from `specs/001-subscription-mvp/`

**Prerequisites**: plan.md (required), spec.md (required for user stories), research.md, data-model.md, contracts/

**Tests**: Constitution mandates Test-First (NON-NEGOTIABLE). Test tasks are included per Principle III.

**Organization**: Tasks are grouped by user story to enable independent implementation and testing of each story.

## Format: `[ID] [P?] [Story] Description`

- **[P]**: Can run in parallel (different files, no dependencies)
- **[Story]**: Which user story this task belongs to (e.g., US1, US2, US3)
- Include exact file paths in descriptions

## Path Conventions

- **Web app**: `backend/src/`, `frontend/src/`
- Paths follow the plan.md structure for Spring Boot + Angular

---

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: Project initialization and basic structure

- [x] T001 Create project directory structure per plan.md (backend/, frontend/, and package scaffolds)
- [x] T002 [P] Initialize Spring Boot Maven project with Spring Web dependency in `backend/pom.xml`
- [x] T003 [P] Initialize Angular project with routing and Bootstrap in `frontend/`
- [x] T004 [P] Configure backend port in `backend/src/main/resources/application.properties` (server.port=8080)
- [x] T005 [P] Create Angular environment file at `frontend/src/environments/environment.ts` with apiBaseUrl
- [x] T006 Configure CORS in `backend/src/main/java/com/example/rssreader/config/CorsConfig.java`

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: Core infrastructure that MUST be complete before ANY user story can be implemented

**⚠️ CRITICAL**: No user story work can begin until this phase is complete

- [x] T007 [P] Create Subscription entity in `backend/src/main/java/com/example/rssreader/model/Subscription.java`
- [x] T008 [P] Create Subscription model interface in `frontend/src/app/models/subscription.model.ts`
- [x] T009 Create InMemorySubscriptionRepository in `backend/src/main/java/com/example/rssreader/repository/InMemorySubscriptionRepository.java`

**Checkpoint**: Foundation ready - user story implementation can now begin in parallel

---

## Phase 3: User Story 1 - Add a Feed Subscription (Priority: P1) 🎯 MVP

**Goal**: User enters a feed URL and sees it appear immediately in the subscription list

**Independent Test**: Open the application, paste a URL into the input field, click add, and verify the URL appears in the subscription list. No page refresh required. Can be tested entirely against a running backend with no external dependencies.

### Tests for User Story 1 (Constitution: Test-First mandatory) ⚠️

> **NOTE: Write these tests FIRST, ensure they FAIL before implementation**

- [x] T010 [P] [US1] Unit test for SubscriptionService.addSubscription in `backend/src/test/java/com/example/rssreader/service/SubscriptionServiceTest.java`
- [x] T011 [P] [US1] Unit test for SubscriptionService.getAllSubscriptions in `backend/src/test/java/com/example/rssreader/service/SubscriptionServiceTest.java`
- [x] T012 [US1] Integration test for POST `/api/subscriptions` and GET `/api/subscriptions` in `backend/src/test/java/com/example/rssreader/controller/SubscriptionControllerTest.java`

### Implementation for User Story 1

- [x] T013 [US1] Implement SubscriptionService (addSubscription, getAllSubscriptions) in `backend/src/main/java/com/example/rssreader/service/SubscriptionService.java`
- [x] T014 [US1] Implement SubscriptionController (POST + GET endpoints) in `backend/src/main/java/com/example/rssreader/controller/SubscriptionController.java`
- [x] T015 [P] [US1] Create SubscriptionService in `frontend/src/app/services/subscription.service.ts`
- [x] T016 [US1] Build subscription management page with URL input and list display in `frontend/src/app/pages/subscriptions-page/`
- [x] T017 [US1] Wire frontend subscription service to backend API and verify end-to-end flow

**Checkpoint**: At this point, User Story 1 should be fully functional and testable independently

---

## Phase 4: User Story 2 - View Subscription List (Priority: P2)

**Goal**: User sees a polished subscription list with empty state, loading indicators, and session persistence across page refreshes

**Independent Test**: Add two subscriptions, refresh the browser page, and verify both URLs are still displayed. Then clear all data by restarting the app and verify the empty state message is shown.

### Tests for User Story 2 (Constitution: Test-First mandatory) ⚠️

> **NOTE: Write these tests FIRST, ensure they FAIL before implementation**

- [x] T018 [P] [US2] Unit test for empty state behavior in `frontend/src/app/components/subscription-list/subscription-list.component.spec.ts`

### Implementation for User Story 2

- [x] T019 [P] [US2] Create SubscriptionListComponent in `frontend/src/app/components/subscription-list/`
- [x] T020 [US2] Add empty state message ("No subscriptions yet") to subscription list UI
- [x] T021 [US2] Add loading indicator during API calls in subscription list component
- [x] T022 [US2] Wire frontend list component to fetch subscriptions on page load via SubscriptionService

**Checkpoint**: At this point, User Stories 1 AND 2 should both work independently

---

## Phase 5: Polish & Cross-Cutting Concerns

**Purpose**: Improvements that affect multiple user stories

- [ ] T023 [P] Add input validation — reject empty/blank URL with 400 response in SubscriptionController
- [x] T024 [P] Run full backend test suite (`mvn test`) and frontend build (`ng build --configuration=production`)
- [ ] T025 Run quickstart.md validation by verifying end-to-end setup steps

---

## Dependencies & Execution Order

### Phase Dependencies

- **Setup (Phase 1)**: No dependencies - can start immediately
- **Foundational (Phase 2)**: Depends on Setup completion - BLOCKS all user stories
- **User Stories (Phase 3+)**: All depend on Foundational phase completion
  - US1 (Phase 3) → US2 (Phase 4): US2 builds on US1's backend endpoints
- **Polish (Final Phase)**: Depends on all desired user stories being complete

### User Story Dependencies

- **User Story 1 (P1)**: Can start after Foundational (Phase 2) - No dependencies on other stories
- **User Story 2 (P2)**: Depends on US1 backend (GET `/api/subscriptions` endpoint) but frontend component can be developed in parallel

### Within Each User Story

- Tests (included per constitution) MUST be written and FAIL before implementation
- Models before services
- Services before endpoints
- Core implementation before integration
- Story complete before moving to next priority

### Parallel Opportunities

- All Setup tasks marked [P] can run in parallel
- All Foundational tasks marked [P] can run in parallel (within Phase 2)
- Tests within a user story marked [P] can run in parallel
- Frontend and backend tasks marked [P] within a story can run in parallel

---

## Parallel Example: User Story 1

```bash
# Launch all tests for User Story 1 together:
Task: "T010 [P] [US1] Unit test for addSubscription"
Task: "T011 [P] [US1] Unit test for getAllSubscriptions"

# Launch backend + frontend foundational tasks together:
Task: "T013 [US1] Implement SubscriptionService.java"
Task: "T015 [P] [US1] Create subscription.service.ts"
```

---

## Implementation Strategy

### MVP First (User Story 1 Only)

1. Complete Phase 1: Setup
2. Complete Phase 2: Foundational (CRITICAL - blocks all stories)
3. Complete Phase 3: User Story 1 (add subscription + basic list)
4. **STOP and VALIDATE**: Test User Story 1 independently
5. Deploy/demo if ready

### Incremental Delivery

1. Complete Setup + Foundational → Foundation ready
2. Add User Story 1 → Test independently → Deploy/Demo (MVP!)
3. Add User Story 2 → Test independently → Deploy/Demo
4. Each story adds value without breaking previous stories

### Parallel Team Strategy

With multiple developers:

1. Team completes Setup + Foundational together
2. Once Foundational is done:
   - Developer A (Backend): T013, T014 (Service + Controller)
   - Developer B (Frontend): T015, T016, T017 (UI + integration)
3. Both stories complete independently

---

## Notes

- [P] tasks = different files, no dependencies
- [Story] label maps task to specific user story for traceability
- Each user story should be independently completable and testable
- Verify tests fail before implementing (Test-First principle)
- Commit after each task or logical group
- Stop at any checkpoint to validate story independently
- Avoid: vague tasks, same file conflicts, cross-story dependencies that break independence
