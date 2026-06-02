# Tech Stack for RSS Feed Reader

Our RSS feed reader will use a Spring Boot backend and an Angular frontend styled with Bootstrap. This combination enables rapid MVP development while providing a clear path to production-ready enhancements.

## Why Spring Boot + Angular + Bootstrap?

Building an RSS feed reader with a Spring Boot backend and an Angular frontend offers several advantages:

1. **Clear Separation of Concerns**: Spring Boot handles APIs, business logic, and feed operations, while Angular handles user interaction and presentation.

2. **Industry Standard Architecture**: Angular and Spring Boot are widely used together for modern web applications.

3. **Rapid MVP Development**: Bootstrap provides responsive UI components out of the box, allowing development effort to focus on application functionality.

4. **Incremental Complexity**: Start with simple subscription management (MVP), then add feed fetching (Extended-MVP), then persistence and advanced features.

5. **Future-Ready Architecture**: While the MVP is intentionally minimal, the architecture supports future additions such as:

   * RSS/Atom feed parsing (ROME)
   * Database persistence (PostgreSQL, MySQL, H2)
   * Scheduled feed polling
   * User accounts and authentication
   * Read/unread tracking
   * Feed organization and search

6. **Independent Deployment**: Backend and frontend can be deployed separately and scaled independently if needed.

## Responsibilities

### MVP (subscription management only)

#### Backend responsibilities

* Expose REST APIs for subscription management
* Store subscriptions in memory
* Return subscription data to the frontend

#### Frontend responsibilities

* Subscription management UI
* URL input and add button
* Display subscription list
* Call backend APIs and render results

### Extended-MVP (feed fetching)

#### Backend adds

* Feed retrieval using Java HttpClient
* RSS/Atom parsing using ROME
* Feed item retrieval endpoints
* Basic error handling

#### Frontend adds

* Manual refresh functionality
* Feed item display
* Basic error messages
* Loading indicators

## MVP-first implementation approach

### MVP (subscription management only)

#### Storage

Use in-memory storage only.

Example:

```java
List<Subscription>
```

or

```java
ConcurrentHashMap<UUID, Subscription>
```

Subscriptions are lost when the application restarts.

#### API capabilities

* Add subscription
* List subscriptions

#### Out of scope

* Database
* Feed fetching
* Feed validation
* Scheduled jobs
* Authentication

#### Focus

* REST API design
* Angular component architecture
* Frontend/backend integration

### Extended-MVP (feed fetching)

#### Feed retrieval

* Use Java HttpClient
* Manual refresh only

#### Parsing

* Use ROME (`com.rometools:rome`)
* Support RSS 2.0 and Atom feeds only

#### Error handling

* Display simple "Failed to load feed" messages
* No advanced diagnostics required

#### Content display

* Display title and link only
* No HTML rendering required

This approach keeps development fast while maintaining a clean architecture for future enhancements.

## Local Development

### Spring Boot Project Initialization

Create a standard Spring Boot project with:

* Spring Web
* Spring Boot Actuator (optional)
* Spring Boot Test

Recommended package structure:

```text
backend/
└── src/main/java/com/example/rssreader
    ├── controller
    ├── service
    ├── repository
    ├── model
    └── config
```

### Angular Project Initialization

Create an Angular project and install Bootstrap:

```bash
ng new rss-feed-reader --routing --style=css
cd rss-feed-reader

npm install bootstrap
```

Add Bootstrap to `angular.json`.

Recommended structure:

```text
frontend/
└── src/app
    ├── components
    ├── services
    ├── models
    └── pages
```

### Port Configuration

The backend API and frontend UI run on separate localhost ports.

#### Backend

Default:

```text
http://localhost:8080
```

Configured in:

```properties
server.port=8080
```

#### Frontend

Default Angular development server:

```text
http://localhost:4200
```

#### Angular API Configuration

Store the backend URL in:

```typescript
src/environments/environment.ts
```

Example:

```typescript
export const environment = {
  production: false,
  apiBaseUrl: 'http://localhost:8080/api'
};
```

#### Spring Boot CORS Configuration

Allow requests from the Angular frontend origin.

Example:

```java
@Configuration
public class CorsConfig {

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/api/**")
                        .allowedOrigins("http://localhost:4200");
            }
        };
    }
}
```

### Configuration Best Practices

#### Angular

* Use environment files for API URLs
* Avoid hardcoded backend URLs inside components

#### Spring Boot

* Externalize configuration using application.properties
* Keep CORS configuration centralized

### Local Development Checklist

Before testing the MVP, verify:

* Backend starts successfully on the configured port
* Angular application starts successfully
* Angular environment configuration points to the correct backend URL
* Spring Boot CORS configuration allows the Angular origin
* Browser console shows no API or CORS errors
* Network requests succeed in the browser DevTools Network tab

### MVP Testing

Verify:

1. User can add a subscription URL
2. Subscription appears immediately in the list
3. Page refresh reflects current backend state
4. No frontend or backend errors occur

### Extended-MVP Testing

Test using a known-good feed:

https://devblogs.microsoft.com/dotnet/feed/

Verify:

1. Feed loads successfully
2. Items display correctly
3. Title and link are shown
4. Invalid feed URLs produce a user-friendly error message

## Future Enhancements (Post-MVP)

This architecture supports:

### Persistence

* Spring Data JPA
* PostgreSQL
* MySQL
* File-based H2

### Background Polling

* Spring Scheduler
* Scheduled feed refresh

### HTML Content Support

* HTML sanitization
* Rich content rendering

### Feed Discovery

* Automatic RSS discovery from website URLs

### Better Error Handling

* Retries
* Timeouts
* Detailed diagnostics

### Testing

* JUnit 5
* Mockito
* Spring Boot integration tests
* Angular unit tests
* Angular component tests

### Performance Improvements

* HTTP caching (ETag, Last-Modified)
* Feed item de-duplication
* Pagination
* Efficient refresh strategies

## Summary

Spring Boot, Angular, and Bootstrap provide a straightforward path to building the RSS feed reader incrementally:

* MVP: Subscription management only (add + list)
* Extended-MVP: Feed retrieval and item display
* Future: Persistence, scheduling, organization, and advanced features

The architecture intentionally prioritizes simplicity and rapid development while supporting future production-ready enhancements without requiring a major redesign.
