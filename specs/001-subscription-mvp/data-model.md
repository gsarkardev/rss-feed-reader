# Data Model: MVP Subscription Management

## Entity: Subscription

Represents a single RSS/Atom feed subscription added by the user.

### Fields

| Field      | Type     | Required | Description                            |
|------------|----------|----------|----------------------------------------|
| `id`       | UUID     | Yes      | Unique identifier for the subscription |
| `url`      | String   | Yes      | The feed URL provided by the user      |
| `addedAt`  | Instant  | Yes      | Timestamp when the subscription was added |

### Validation Rules

- `url` MUST be a non-empty string
- No URL format validation is required for MVP (user provides valid URLs)
- No uniqueness constraint — duplicate URLs are permitted

### State Transitions

- **Created**: User submits a URL → Subscription is added to the in-memory store
- **Read**: Subscription is returned in the list endpoint
- **Deleted**: Not supported in MVP (subscriptions persist until app restart)

### Relationships

- None in MVP scope. Subscription is a standalone entity with no relationships
  to other entities.

### JSON Representation (API contract)

```json
{
  "id": "550e8400-e29b-41d4-a716-446655440000",
  "url": "https://example.com/feed",
  "addedAt": "2026-06-02T12:00:00Z"
}
```
