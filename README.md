# Inkfall Arena

Inkfall Arena is an experimental anime-inspired top-down survival action RPG built from scratch in Java 21, without a game engine.

The goal is to survive an arena of continuously spawning enemies, earn points by defeating them, and compete on an online leaderboard.

The project is also a hands-on exploration of object-oriented programming, algorithms, linear algebra, computer graphics, databases, networking, and IT security.

## Development status

Early prototype. The game loop and basic rendering work; gameplay is not implemented yet.

- [x] Game window and canvas
- [x] Fixed-timestep game loop
- [x] Independent update and rendering rates
- [x] FPS and UPS monitoring
- [x] Double-buffered rendering
- [ ] Player movement and keyboard input
- [ ] Collision detection and combat
- [ ] Enemies and continuous spawning
- [ ] Health, scoring, game over, and restart
- [ ] Procedural vector-based anime graphics and animations
- [ ] Online leaderboard, API, and relational database

## Requirements

- JDK 21
- A desktop environment that supports Java AWT/Swing

## Build and run

Run these commands from the repository root on Linux or macOS:

```sh
mkdir -p out
javac -d out src/game/*.java src/window/*.java src/rendering/*.java
cp -r assets out/
java -cp out game.Main
```

The current prototype opens a window and renders a test object.

## Project structure

```text
assets/          Game resources
src/
  game/          Entry point and game loop
  rendering/     Canvas and rendering
  window/        Window management
```

## Technology

- Java 21
- Java AWT/Swing
- Java2D
- Git

The leaderboard backend and database will be introduced in a later development phase.

