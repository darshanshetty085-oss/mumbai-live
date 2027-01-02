# Mumbai Live

Real-time crowdsourced train, flood and road disruption map for Mumbai commuters.

## Problem

Mumbai commuters face daily disruption on local trains, roads and low-lying
areas during monsoon. Information is spread across many sources (Twitter/X,
WhatsApp groups, news, word of mouth), and it is hard to know what is
happening *right now* on the route you are about to take. There is no single
place where commuters can report a disruption and see nearby reports from
other commuters.

## Planned Features

- Crowdsourced disruption reports (train delay/block, waterlogging, road
  closure, traffic jam) with location and timestamps
- Interactive map showing live reports near the user's route
- Upvote / confirm reports so the community can flag stale or false data
- Report expiry after a time window, so the map stays current
- Filter by transport type (train line, road, flood zone)
- User accounts and basic moderation
- Ready for future integration with official sources (e.g. train running
  status, weather and tide data)

## Tech Stack

- **Backend:** Java 21, Spring Boot 4.2.1, Spring Web MVC, Spring Data JPA,
  PostgreSQL driver, Bean Validation, Spring Boot Actuator, Lombok, Maven
- **Frontend (coming later):** React
- **Database:** PostgreSQL 18, local native install (Docker is not set up yet;
  `docker-compose.yml` is kept for later. Its password is for local dev only —
  never reuse it). Hibernate `ddl-auto=update` for now.

## Status

Day 3 complete — POST/GET incident APIs with DTOs and validation.

Done on Day 1:
- Repository skeleton (`backend/`, `frontend/`, `README.md`)
- Spring Boot backend generated with the dependencies above
- Health endpoint: `GET /api/health` returns `Mumbai Live backend is running`

Done on Day 2:
- Backend connects to local PostgreSQL (`mumbai_live` database)
- Password kept out of git: `application.properties` uses the `local` profile,
  and the real password is in `application-local.properties` (ignored)
- `Incident` entity with `IncidentType` enum (stored as STRING), plus
  `IncidentRepository` extending `JpaRepository`
- Hibernate creates the `incidents` table on startup
- `HealthController` moved to the `controller` package

Done on Day 3:
- `POST /api/incidents` creates a report and returns 201 Created
- `GET /api/incidents` lists active reports (newest first), optional `?type=`
  filter; expired reports (`expiresAt` in the past) are filtered by query
- Request and response DTOs: the entity is never exposed directly, and the
  client cannot set `id`, `confirmationCount`, `createdAt` or `expiresAt`
- Bean Validation on input; `GlobalExceptionHandler` returns 400 with
  field-level error messages

Next (Day 4):
- Confirm endpoint (`POST /api/incidents/{id}/confirm`) and duplicate merge
