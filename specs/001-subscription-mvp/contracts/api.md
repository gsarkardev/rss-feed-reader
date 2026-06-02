# API Contracts: MVP Subscription Management

Base URL: `http://localhost:8080/api`

## Add Subscription

Creates a new subscription entry with the provided feed URL.

### Request

**POST** `/subscriptions`

**Content-Type**: `application/json`

```json
{
  "url": "https://example.com/feed"
}
```

### Response (201 Created)

```json
{
  "id": "550e8400-e29b-41d4-a716-446655440000",
  "url": "https://example.com/feed",
  "addedAt": "2026-06-02T12:00:00Z"
}
```

### Error Responses

| Status | Condition | Body |
|--------|-----------|------|
| 400    | Empty or missing URL | `{ "error": "url must not be empty" }` |

---

## List Subscriptions

Returns all subscriptions added during the current session.

### Request

**GET** `/subscriptions`

### Response (200 OK)

```json
[
  {
    "id": "550e8400-e29b-41d4-a716-446655440000",
    "url": "https://example.com/feed",
    "addedAt": "2026-06-02T12:00:00Z"
  }
]
```

An empty list is returned when no subscriptions have been added:

```json
[]
```
