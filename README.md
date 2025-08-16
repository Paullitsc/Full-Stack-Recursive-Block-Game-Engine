# Recursive Block Game Engine

A Java-based game engine that implements a recursive block manipulation game with multiple scoring goals and an interactive GUI.

## Overview

This project is a full-stack recursive block game engine that allows players to manipulate blocks through various operations like rotation, reflection, and subdivision. The game features multiple scoring systems and an interactive graphical interface built with Java Swing.

## Architecture

The project follows a modular design with clear separation of concerns:

- **Core Game Logic**: `Block.java` - Implements the recursive block structure
- **Game Interface**: `BlockGame.java` - Main game window and user interaction
- **Scoring System**: Goal-based scoring with multiple strategies
- **Utility Classes**: Supporting classes for colors, drawing, and testing

## Project Structure

```
├── Block.java              # Core recursive block implementation
├── BlockGame.java          # Main game interface and logic
├── Goal.java               # Abstract base class for scoring goals
├── BlobGoal.java           # Goal: Create largest connected blob
├── PerimeterGoal.java      # Goal: Maximize perimeter placement
├── BlockToDraw.java        # Utility for rendering blocks
├── GameColors.java         # Color management and utilities
├── MiniTester.java         # Comprehensive test suite
└── README.md               # This file
```

## Game Features

### Block Operations
- **Smash**: Subdivide blocks into smaller units
- **Rotate**: Clockwise and counter-clockwise rotation
- **Reflect**: Horizontal and vertical reflection
- **Recursive Structure**: Blocks can contain sub-blocks at multiple levels

### Scoring Goals
1. **Blob Goal**: Create the largest connected area of the same color
2. **Perimeter Goal**: Place blocks along the outer edge (corners count double)

### Interactive Interface
- Mouse-based block selection and manipulation
- Real-time score tracking
- Visual feedback for selected blocks
- Turn-based gameplay system

## Getting Started

### Prerequisites
- Java 8 or higher
- Java Swing (included in standard JDK)

### Running the Game
1. Compile all Java files:
   ```bash
   javac *.java
   ```

2. Run the main game:
   ```bash
   java BlockGame
   ```

### Running Tests
```bash
javac -cp .:junit-jupiter-api-5.8.2.jar:junit-jupiter-engine-5.8.2.jar:opentest4j-1.2.0.jar *.java
java -cp .:junit-jupiter-api-5.8.2.jar:junit-jupiter-engine-5.8.2.jar:opentest4j-1.2.0.jar org.junit.platform.console.ConsoleLauncher --class-path . --scan-class-path
```

## How to Play

1. **Select Blocks**: Click on any block to select it
2. **Manipulate Blocks**: Use the control panel buttons to:
   - Smash blocks into smaller pieces
   - Rotate blocks clockwise/counter-clockwise
   - Reflect blocks over X or Y axes
3. **Score Points**: Achieve goals by creating patterns that match the scoring criteria
4. **Take Turns**: Players alternate turns to optimize their scores

## Technical Details

### Block Structure
- Each block can have up to 4 children (quad-tree structure)
- Blocks maintain position, size, and color information
- Recursive subdivision allows for complex block hierarchies

### Rendering System
- Uses Java Swing for the graphical interface
- Efficient block drawing with proper layering
- Real-time updates during block manipulation

### Memory Management
- Efficient recursive algorithms for block operations
- Proper cleanup of block references
- Optimized for large block structures

## Testing

The project includes a comprehensive test suite (`MiniTester.java`) that covers:
- Block construction and manipulation
- Scoring algorithm validation
- Edge case handling
- Performance testing

## Contributing

This project is open for contributions! Areas that could use improvement:
- Additional scoring goals
- Enhanced UI/UX features
- Performance optimizations
- Additional block manipulation operations

## License

This project is provided as-is for educational and development purposes.

## Educational Value

This project demonstrates several important programming concepts:
- **Recursion**: Complex block subdivision and traversal
- **Object-Oriented Design**: Clean class hierarchy and inheritance
- **GUI Programming**: Interactive user interface with Java Swing
- **Algorithm Design**: Efficient scoring and manipulation algorithms
- **Testing**: Comprehensive test coverage and validation

## Future Enhancements

Potential improvements for future versions:
- Network multiplayer support
- Additional block types and operations
- Level-based progression system
- Enhanced visual effects and animations
- Mobile platform support
- AI opponent implementation
