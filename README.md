GitHub Spec Kit commands will use stakeholder documentation to help generate the constitution.md, spec.md, and plan.md files.

# Commands

## Initialize speckit

specify init --here

## Constitution

```bash
/speckit.constitution --text "Code projects emphasize security, maintainability, and code quality. Ensure that all principles are specific, actionable, and relevant to the project context." --files StakeholderDocuments/ProjectGoals.md StakeholderDocuments/AppFeatures.md StakeholderDocuments/TechStack.md
```

## Spec

```bash
/speckit.specify --text "MVP RSS reader: a simple RSS/Atom feed reader that demonstrates the most basic capability (add subscriptions) without the complexity of a production-ready application." --files StakeholderDocuments/ProjectGoals.md StakeholderDocuments/AppFeatures.md
```

## Plan

```bash
/speckit.plan --files StakeholderDocuments/ProjectGoals.md StakeholderDocuments/TechStack.md
```

## Tasks

```bash
/speckit.tasks
```

## Implement

```bash
/speckit.implement Implement the MVP First strategy
```

```bash
/speckit.implement Phase 4: User Story 2 - View Subscription List
```

```bash
/speckit.implement Implement tasks in phase 5.
```
