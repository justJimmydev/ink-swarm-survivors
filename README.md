# Ink Swarm Survivors

Ink Swarm Survivors is an experimental 2D, anime-inspired, top-down arena survival action RPG built from scratch with Java 21, without an external game engine.

Survive endless waves of enemies, earn points for defeating them, and compete for the highest score on a planned online leaderboard. The game aims to use mathematically defined vector graphics for its characters and animations.

## Development status

**Early prototype** — the game window, game loop and basic rendering are implemented. The current build displays a test rectangle; playable combat, characters and online features are not implemented yet.

### Implemented

- [x] Game window and canvas
- [x] Fixed-timestep game loop (target: 60 updates per second)
- [x] Independent frame timing (current cap: 165 FPS)
- [x] FPS and UPS monitoring
- [x] Double-buffered rendering

### Planned

- [ ] Player movement and keyboard input
- [ ] Collision detection and combat
- [ ] Enemy types and continuous spawning
- [ ] Health, scoring, game over and restart
- [ ] Programmatically rendered vector-based anime characters and animations
- [ ] Frame rate settings
- [ ] Online leaderboard, backend API and relational database

## Requirements

- JDK 21
- A desktop environment that supports Java AWT/Swing

## Build and run

From the repository root on Linux or macOS:

```sh
mkdir -p out
javac -d out src/game/*.java src/window/*.java src/rendering/*.java && cp -r assets out/ && java -cp out game.Main
```

No external libraries or game engine are required for the current prototype.

## Project structure

```text
assets/          Game resources
src/
  game/          Entry point and game loop
  rendering/     Canvas and rendering
  window/        Window management
```

## Learning objectives

This project explores computer science concepts through game development:

- Object-oriented programming and software architecture
- Algorithms and data structures
- Linear algebra, geometry and computer graphics
- Concurrency and performance optimization
- Relational databases, networking and IT security

The backend, database and online leaderboard are planned for later development stages.
