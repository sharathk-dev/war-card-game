# War Card Game

A Java implementation of the classic War card game for two players.

## How to Play

War is a simple card game where players compete to win all cards:

1. **Setup**: A standard 52-card deck is shuffled and split evenly between two players
2. **Gameplay**: Each round, both players play their top card simultaneously
3. **Winning Rounds**: Player with the higher card wins both cards (Ace is highest)
4. **War**: When cards are equal, each player puts 3 cards face-down and 1 face-up
5. **Victory**: Game ends when one player runs out of cards or after 1000 rounds

## Running the Game

```bash
# Compile the project
mvn compile

# Run the game
java -cp target/classes dev.sharathk.WarGame
```

## Features

- Interactive gameplay with player name input
- Random name generation for empty inputs
- Automatic card shuffling
- War mechanics with 3 face-down cards for faster gameplay
- Round counter and game statistics
- Maximum round limit to prevent infinite games

## Card Rankings

2 < 3 < 4 < 5 < 6 < 7 < 8 < 9 < 10 < J < Q < K < A