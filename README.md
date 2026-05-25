# Cricket API (Cricinfo-style)

Spring Boot 3 REST backend for cricket scores, fixtures, teams, players, and ball-by-ball commentary.

## Stack

- Java 21
- Spring Boot 3.3 (Web, Data JPA, Validation)
- H2 in-memory database (dev)

## Run

```bash
mvn spring-boot:run
```

API base URL: `http://localhost:8080`

H2 console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:cricketdb`)

## Run with pgvector + PostgreSQL

Start the local database with Docker Compose:

```bash
docker compose up -d
```

This starts PostgreSQL with the `vector` extension enabled and exposes it on `localhost:5432`.

Connection details:

- host: `localhost`
- port: `5432`
- database: `cricketdb`
- username: `postgres`
- password: `postgres`

Run Spring Boot against PostgreSQL instead of H2:

```bash
SPRING_PROFILES_ACTIVE=postgres mvn spring-boot:run
```

Stop the database:

```bash
docker compose down
```

Reset the database volume:

```bash
docker compose down -v
```

## API Endpoints

| Resource | Method | Path |
|----------|--------|------|
| Teams | GET/POST | `/api/v1/teams` |
| Players | GET/POST | `/api/v1/players?teamId=` |
| Series | GET/POST | `/api/v1/series?format=T20` |
| Venues | GET/POST | `/api/v1/venues` |
| Matches | GET/POST | `/api/v1/matches?live=true&status=LIVE` |
| Scorecard | GET | `/api/v1/matches/{id}/scorecard` |
| Commentary | GET/POST | `/api/v1/matches/{matchId}/commentary` |

Sample data is loaded on startup (India vs Australia live Test at MCG).

## Project structure

```
src/main/java/com/cricinfo/
├── controller/     REST controllers
├── service/        Business logic
├── repository/     Spring Data JPA
├── domain/
│   ├── entity/     JPA entities
│   └── enums/      Match format, status, roles, etc.
├── dto/            Request/response records
├── mapper/         Entity ↔ DTO mapping
├── exception/      Global error handling
└── config/         Sample data seeder
```

## Example

```bash
curl http://localhost:8080/api/v1/matches?live=true
curl http://localhost:8080/api/v1/matches/1/scorecard
curl http://localhost:8080/api/v1/matches/1/commentary
```
