# Design Patterns: Game Engine

A Java game engine simulation demonstrating multiple **Gang of Four (GoF) design patterns**.

## Design Patterns Used
- **Prototype Pattern** — `PrototypeRegistry` clones unit types (Archer, Goblin, Dragon) efficiently
- **Factory Pattern** — `UnitFactory` creates units without exposing construction logic
- **Strategy Pattern** — `BattleSystem` allows interchangeable battle behaviors
- **Composite / Grid** — `Grid` and `Tile` manage the game map

## Features
- Cloneable game units (Archer, Goblin, Dragon, Warrior)
- Turn-based game loop via `TurnManager`
- Extensible unit creation system

## Concepts Demonstrated
- Prototype, Factory, Strategy patterns
- OOP with interfaces and abstract classes
- Game engine architecture

## How to Run
```
javac src/*.java -d bin/
java -cp bin Main1
```
