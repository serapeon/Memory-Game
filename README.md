# 🎮 Memory Game 🧠✨

A classic memory matching game built with Java Swing, featuring two difficulty levels and timed challenges.

## Getting Started

### Run the Game

1. **Clone the repository**
   ```bash
   git clone https://github.com/serapeon/memory-game.git
   cd memory-game
   ```

2. **Compile and run**
   ```bash
   javac -cp src src/game/UI/*.java src/game/process/*.java
   java -cp src game.UI.GameUI
   ```

## How to Play

1. Select Easy (2 pairs) or Medium (10 pairs) mode
2. Click on buttons to reveal the colours underneath
3. Remember the colours and find matching pairs
4. Complete all matches before time runs out
5. Avoid incorrect matches to maintain your score
6. Successfully match all pairs to win the game

## Project Structure

```
src/game/
├── UI/              # User interface components
│   ├── GameUI.java  # Main game window and controls
│   └── CellListener.java # Button click event handling
└── process/         # Core game logic
    ├── Board.java   # Game board management and scoring
    └── BordInterface.java # Board interface definition
```

Built with Java Swing | (https://github.com/serapeon)

## License
This project is licensed under the [MIT License](LICENSE). You are free to use, modify, and distribute this code, provided the original copyright notice is retained.