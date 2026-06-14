# A Farmer's Day

A Farmer's Day is a Java farming-adventure simulation rebuilt as a Spring Boot backend project. The original coursework game used a turn-based console engine with farmers, merchants, creatures, fruit trees, stamina, inventory, and NPC favorability. This version keeps those mechanics recognizable while adding a portfolio-ready backend API, persistence, validation, tests, and API documentation.

## Tech Stack

- Java 21
- Spring Boot 3
- Spring Web
- Spring Data JPA
- H2 database
- JUnit 5
- Springdoc OpenAPI / Swagger UI
- Maven

## Features

- Create persistent game saves identified by `gameId`
- Query player state, inventory, stamina, runes, NPC favorability, and farm plots
- Purchase tools and weapons from merchants
- Plant apple, banana, and pear trees
- Water crops until they bear fruit
- Harvest fruit or chop trees down with an axe
- Gift tradable items to NPCs and update favorability with bounded rules
- Advance turns and recover stamina over time
- Preserve the original console game source under `src/game`

## Architecture

The backend is layered so the gameplay rules are testable without the web layer:

- `game.backend.api` exposes REST endpoints and error handling.
- `game.backend.service` coordinates gameplay workflows.
- `game.backend.domain` contains game state, crop rules, merchant stock, and favorability rules.
- `game.backend.repository` persists saves through a repository port with a JPA/H2 adapter.
- `src/game` contains the original console game implementation and FIT2099 engine code.

## API

Run the backend:

```bash
mvn spring-boot:run
```

Then visit the playable browser UI:

```text
http://localhost:8080/
```

Swagger UI is still available for API inspection:

```text
http://localhost:8080/swagger-ui/index.html
```

Core endpoints:

```text
POST /games
GET /games/{gameId}
POST /games/{gameId}/actions/purchase
POST /games/{gameId}/actions/plant
POST /games/{gameId}/actions/water
POST /games/{gameId}/actions/harvest
POST /games/{gameId}/actions/gift
POST /games/{gameId}/turns
```

Example purchase request:

```json
{
  "merchant": "Kale",
  "itemName": "Watering Can"
}
```

Example planting request:

```json
{
  "cropType": "APPLE",
  "x": 1,
  "y": 1
}
```

## Run Tests

```bash
mvn test
```

The test suite covers purchasing, resource validation, planting, watering, harvesting, favorability bounds, invalid saves, and an HTTP-level farming flow.

## Resume Bullets

- Built a Spring Boot REST API for a turn-based farming adventure simulation with persistent game saves and modular domain services.
- Refactored a console-based Java game into layered architecture with controllers, services, repositories, DTOs, and testable domain logic.
- Designed extensible systems for merchant inventories, crop growth, stamina management, NPC favorability, and turn progression.
- Added JUnit and Spring integration tests for core gameplay workflows including purchasing, planting, watering, harvesting, and gifting.

## Original Game

The original console entrypoint remains available at:

```text
src/game/systems/Application.java
```
