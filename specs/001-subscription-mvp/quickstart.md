# Quickstart: MVP Subscription Management

## Prerequisites

- Java 21+ (LTS only)
- Node.js 24.16.0+ (LTS only)
- npm

## Backend (Spring Boot)

```bash
# Navigate to backend directory
cd backend/

# Build the project
./mvnw clean compile

# Run tests
./mvnw test

# Start the server
./mvnw spring-boot:run
```

Backend starts on `http://localhost:8080`.

## Frontend (Angular)

```bash
# Navigate to frontend directory
cd frontend/

# Install dependencies
npm install

# Start the dev server
ng serve
```

Frontend starts on `http://localhost:4200`.

## Verify MVP

1. Open `http://localhost:4200` in a browser
2. Enter a feed URL (e.g., `https://devblogs.microsoft.com/dotnet/feed/`)
3. Click Add
4. Confirm the URL appears in the subscription list

## Configuration

- Backend port: `server.port=8080` in `backend/src/main/resources/application.properties`
- Frontend API URL: `apiBaseUrl: 'http://localhost:8080/api'` in `frontend/src/environments/environment.ts`
- CORS allowed origin: `http://localhost:4200` configured in `CorsConfig.java`
