# A Farmer's Day

A Farmer's Day is a Java turn-based farming adventure game visualized as a Spring Boot web app. The original project was a terminal game built on the FIT2099 engine: a farmer moves through ASCII maps with numpad-style directions, interacts with terrain, buys equipment from merchants, fights creatures, collects seeds, plants fruit trees, waters them, harvests fruit, and travels between maps.

This version keeps the original Java game mechanics and adds a browser interface over the same engine. The web UI does not reimplement a simplified game model; it renders the real `GameMap`, exposes the real action menu, and executes the original `Action` classes.

## Tech Stack

- Java 21
- Spring Boot 3
- Spring Web
- Springdoc OpenAPI / Swagger UI
- Maven
- Original FIT2099 console game engine
- Plain HTML/CSS/JavaScript frontend

## Play The Game

Run the backend:

```bash
mvn spring-boot:run
```

Open the playable browser UI:

```text
http://localhost:8080/
```

The browser UI shows:

- The original map grid from `Application.java`
- Farmer position and player status
- Current inventory
- Real available actions generated from the Java engine
- Numpad-style movement keys: `7 8 9 / 4 6 / 1 2 3`
- Event log for movement, combat, purchases, planting, watering, harvesting, and NPC turns

Swagger UI is available for API inspection:

```text
http://localhost:8080/swagger-ui/index.html
```

## Original Mechanics Preserved

- The player moves across the original map layouts.
- Terrain rules still come from the original `Ground` classes.
- Soil, walls, floors, blight, teleport circles, items, and actors display from the original map state.
- Kale and Sellen still expose their original purchase actions.
- Omen Sheep, Spirit Goats, Golden Beetles, Guts, and Bed of Chaos still use their original actor logic.
- Killing creatures still triggers their original drops, such as fruit tree seeds.
- Seeds, watering cans, axes, fruit trees, harvesting, gifting, favorability, and combat use the existing Java classes.

## Architecture

- `game.backend.engine.EngineGameSessionFactory` recreates the original `Application.java` world setup.
- `game.backend.engine.EngineGameSession` runs the game in step mode for the web.
- `game.backend.engine.MenuBuilder` mirrors the FIT2099 engine's terminal action collection logic.
- `game.backend.api.EngineGameController` exposes session creation, state lookup, and command execution.
- `src/main/resources/static` contains the browser UI.
- `src/game` and `src/edu` keep the original game and engine code.

## API

```text
POST /engine-game
GET /engine-game/{sessionId}
POST /engine-game/{sessionId}/commands
```

Example command request:

```json
{
  "key": "8"
}
```

## Build

```bash
mvn test
```

If dependencies are already downloaded, this compiles the original engine, backend adapter, and tests.

## Resume Bullets

- Built a Spring Boot web adapter for an existing Java terminal game engine, preserving original map, action, actor, terrain, combat, merchant, and farming mechanics.
- Converted a keyboard-driven console game into a browser-playable grid UI by exposing engine state and action menus through REST APIs.
- Designed a step-based game session layer that executes original Java `Action` classes and advances NPC turns after each player command.
- Documented and packaged the project as a portfolio-ready full-stack Java simulation.
