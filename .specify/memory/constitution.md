<!-- Sync Impact Report
Version change: (none) → 1.0.0 (initial establishment)
Modified principles: N/A (all new)
Added sections: Core Principles (5 principles), Security & Quality Standards, Development Workflow, Governance
Removed sections: N/A
Templates requiring updates:
  - .specify/templates/plan-template.md ✅ no changes needed
  - .specify/templates/spec-template.md ✅ no changes needed
  - .specify/templates/tasks-template.md ✅ no changes needed
  - .specify/templates/checklist-template.md ✅ no changes needed
Follow-up TODOs: None
-->

# RSS Feed Reader Constitution

## Core Principles

### I. MVP-First Delivery
Every feature MUST be developed in the smallest viable increment; defer
non-essential capabilities to Extended-MVP or post-MVP phases; each increment
MUST be independently testable and demonstrable; prioritize rapid delivery of
working software over completeness or polish.

### II. Clear API Contracts
Backend-frontend API contracts MUST be designed and documented before
implementation begins; REST endpoints MUST follow consistent naming and response
conventions; API changes MUST be backward-compatible or explicitly versioned;
the contract serves as the single source of truth for integration.

### III. Test-First (NON-NEGOTIABLE)
Tests MUST be written and approved before implementation code; tests MUST
demonstrably fail before implementation begins; Red-Green-Refactor cycle MUST be
strictly followed; TDD applies to both backend (JUnit 5/Mockito) and frontend
(Angular testing utilities).

### IV. Separation of Concerns
Backend (Spring Boot) MUST handle APIs, business logic, and data operations;
Frontend (Angular) MUST handle UI rendering and user interaction; cross-cutting
concerns MUST NOT leak across architectural layers; each component, service, and
module MUST have a single clear responsibility.

### V. Simplicity & Maintainability
Start simple following YAGNI (You Ain't Gonna Need It); code MUST be
self-documenting with clear, intention-revealing names; complexity MUST be
explicitly justified and documented; no dead code, commented-out code, or unused
dependencies MAY be committed.

## Security & Quality Standards

- Input validation MUST be enforced on all API endpoints
- CORS configuration MUST restrict origins to known frontend URLs
- Secrets and credentials MUST NOT be committed to version control
- All dependencies MUST be scanned for known vulnerabilities
- Code formatting MUST be consistent (checkstyle/Spotless for Java, Prettier
  for Angular)
- Lint violations MUST be resolved before merge
- Every public method MUST have a meaningful name; comments MUST explain WHY,
  not WHAT

## Development Workflow

- MVP-first delivery order: subscription management → feed fetching → advanced
  features
- Backend endpoints MUST have JUnit 5 unit tests; integration tests MUST cover
  API contracts
- Frontend components MUST have Angular unit tests covering key interactions
- All code MUST pass lint and type checks before merging
- Feature branches MUST follow the `###-feature-name` convention
- Pull requests MUST be reviewed for constitution compliance before merging
- In-memory storage is acceptable for MVP; persistence MUST use Spring Data JPA
  when added

## Governance

This constitution supersedes all other project practices and informal
conventions. Amendments require documentation of rationale, approval, and a
constitution version bump. Versioning follows Semantic Versioning:

- **MAJOR**: Backward-incompatible governance changes or principle
  removals/redefinitions
- **MINOR**: New principle or section added, or materially expanded guidance
- **PATCH**: Clarifications, wording refinements, typo fixes

All pull requests and code reviews MUST verify compliance with these principles.
Any scope or complexity that violates a principle MUST be explicitly justified
in the implementation plan's Complexity Tracking section.

**Version**: 1.0.0 | **Ratified**: 2026-06-02 | **Last Amended**: 2026-06-02
