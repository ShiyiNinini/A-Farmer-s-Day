# A Farmer's Day

A Farmer's Day is a Java turn-based farming adventure game upgraded into a Spring Boot portfolio project. The original project was a FIT2099 terminal game where a farmer moves across ASCII maps, buys equipment, fights creatures, plants seeds, waters trees, harvests fruit, and travels between maps.

This version keeps the original Java engine and adds a browser-playable UI, REST API, persistent save/load support, OpenAPI docs, and a health endpoint.

![A Farmer's Day UI preview](docs/images/game-ui-preview.svg)

## Tech Stack

- Java 21
- Spring Boot 3
- Spring Web
- Spring Data JPA
- H2 file database
- Springdoc OpenAPI / Swagger UI
- Maven
- Plain HTML/CSS/JavaScript frontend
- Original FIT2099 game engine

## Run Locally

Run the app:

```bash
mvn spring-boot:run
```

Open:

```text
http://localhost:8080/
```

If port `8080` is already occupied, for example by Docker, run:

```bash
mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=8081
```

Then open:

```text
http://localhost:8081/
```

Swagger UI:

```text
http://localhost:8080/swagger-ui/index.html
```

Health endpoint:

```text
http://localhost:8080/actuator/health
```

## Gameplay Features

- Real engine-backed map rendering, not a simplified reimplementation.
- Direction-only control pad for movement: NW, N, NE, W, Wait, E, SW, S, SE.
- Farmer stat cards for HP, stamina, runes, current map, turn, and position.
- Inventory panel with grouped items and counts.
- Contextual actions generated from the original Java action menu.
- Game Guide modal explaining merchants, seeds, fruit trees, creatures, eggs, and map symbols.
- Event Log under the map for recent turns and action results.
- Save and Load buttons backed by H2 persistence.

Correct map symbols:

- `.` Soil / plantable
- `x` Blight / cursed
- `#` Wall
- `_` Floor
- `@` Farmer
- `s`, `k`, `g` NPCs
- `m`, `y`, `b` creatures
- `A` Teleport
- `?` Item

## Architecture

- `EngineGameSessionFactory` recreates the original `Application.java` world setup.
- `EngineGameSession` runs the original Java game in step mode for the web UI.
- `MenuBuilder` mirrors the FIT2099 terminal action collection logic.
- `EngineGameController` exposes session, command, save, and load APIs.
- Saves use command replay instead of Java object serialization: each save stores metadata and the command history needed to rebuild a session.
- Static frontend files live in `src/main/resources/static`.

## API

```text
POST /engine-game
GET /engine-game/{sessionId}
POST /engine-game/{sessionId}/commands
POST /engine-game/{sessionId}/saves
GET /engine-game/saves
POST /engine-game/saves/{saveId}/load
GET /actuator/health
```

Example command:

```json
{
  "key": "8"
}
```

Example save:

```json
{
  "name": "Valley of the Inheritree - Turn 12"
}
```

## Build And Test

Compile:

```bash
mvn clean -DskipTests compile
```

Run tests:

```bash
mvn test
```

If Maven has not downloaded the test plugins yet, run `mvn test` with network access once so dependencies can be cached locally.

## Deployment Notes

For Render, Railway, Fly.io, or similar Java hosting:

- Build command: `mvn clean package`
- Start command: `java -jar target/a-farmers-day-1.0.0.jar`
- Set the server port from the platform if required, for example `--server.port=$PORT`.
- H2 saves are stored under `./data/farmersday`; use a persistent disk/volume if the host supports one.

## Resume Bullets

- Built a Spring Boot web adapter for an existing Java terminal game engine, preserving original map, action, actor, terrain, combat, merchant, and farming mechanics.
- Designed REST APIs that expose engine-backed game sessions, command execution, save/load persistence, and health checks.
- Implemented command-replay persistence with Spring Data JPA and H2 to restore playable sessions without serializing the engine object graph.
- Converted a keyboard-driven console game into a browser-playable grid UI with inventory, farmer stats, contextual actions, logs, and a game guide.
- Added integration coverage for session creation, command execution, invalid sessions, save/load, and health behavior.
