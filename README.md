# Othello Game — Java

**Course:** CSC207 – Software Design  
**Institution:** University of Toronto  
**Project Type:** Object-Oriented Programming Assignment  
**Technologies:** Java, Maven, JUnit

## Project Overview

A Java implementation of Othello (Reversi), a two-player strategy board game. The project implements game mechanics, move validation, automated player strategies, and statistical analysis of simulated games.

## Key Features

- **Game Logic:** Implements board initialization, legal move detection, piece flipping, turn management, and game progression.
- **Human Player:** Supports user-selected moves through console-based interaction.
- **Random Player:** Identifies legal moves and randomly selects among them.
- **Greedy Player:** Evaluates possible moves and selects the move maximizing the player's immediate piece count.
- **Game Simulations:** Supports automated matches between different player strategies.
- **Statistical Analysis:** Includes analysis of results from 10,000 random-versus-random games using a hypothesis test.

## Technical Implementation

### Object-Oriented Design

The project separates responsibilities across several classes:

- `OthelloBoard.java` — Board representation, legal moves, and piece manipulation.
- `Othello.java` — Game state and turn management.
- `Move.java` — Representation of board moves.
- `PlayerHuman.java` — Human player interaction.
- `PlayerRandom.java` — Randomized move selection.
- `PlayerGreedy.java` — Greedy decision-making.
- `OthelloController*.java` — Game execution for different player combinations.

### Algorithmic Decision-Making

The greedy player evaluates candidate moves using copies of the current board, allowing potential outcomes to be assessed without modifying the active game state.

The random player generates a collection of valid moves and selects one using Java's random number generation functionality.

### Statistical Analysis

The project includes a two-sided proportion z-test examining whether the first player's win probability differs from 0.5 in random-versus-random games, excluding tied games.

## Testing

JUnit test classes cover:

- Move representation
- Board functionality
- Game mechanics

## Skills Demonstrated

- Object-oriented programming and class design
- Two-dimensional array manipulation
- Algorithm development and simulation
- State management and defensive copying
- Randomized decision-making
- Unit testing
- Basic statistical hypothesis testing

## Project Structure

- `src/main/java/` — Game implementation, controllers, and player strategies
- `src/test/java/` — JUnit tests
- `pom.xml` — Maven project configuration
