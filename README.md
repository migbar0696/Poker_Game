# Texas Hold'em Poker Game - Java Swing Project

## 🎯 Project Goal
Build a complete, **educational** Texas Hold'em Poker Game using Java and Java Swing. This project prioritizes learning and code clarity over speed.

## 📚 Learning Approach
- **Heavy explanations** in comments and code
- **Step-by-step** development in distinct phases
- **No advanced tricks** — clarity first
- **OOP concepts** explained as we go
- **Beginner-friendly** language throughout

## 🏗️ Project Structure
```
poker_game/
├── src/
│   ├── model/           # Data models (Card, Deck, Player)
│   ├── game/            # Game logic (PokerGame, HandEvaluator, Betting)
│   ├── gui/             # Swing GUI components
│   ├── util/            # Utility classes (CardImageLoader, etc.)
│   └── Main.java        # Application entry point
├── README.md            # This file
└── PROJECT_LOG.md       # Development progress tracker
```

## 🎮 Game Features (To Be Implemented)
- **Texas Hold'em Rules**: Pre-Flop, Flop, Turn, River, Showdown
- **Betting Actions**: Fold, Check, Call, Raise, All-In
- **Hand Rankings**: Recognizes all 9 poker hand types
- **Java Swing GUI**: Interactive desktop interface
- **Multiple Players**: Support for 2-6 players

## 📖 Development Phases

### Phase 1: ✅ Card System (COMPLETED)
- ✅ Suit enum (HEARTS, DIAMONDS, CLUBS, SPADES)
- ✅ Rank enum (TWO through ACE with numeric values)
- ✅ Card class (immutable card representation)
- ✅ Deck class (52-card management, shuffle, deal)
- ✅ Phase1Test.java (test program)
- ✅ PHASE1_LEARNING_GUIDE.md (comprehensive guide)
- **Focus**: Understanding enums, ArrayLists, and object design
- **Status**: Ready for testing - run `java -cp bin Phase1Test`

### Phase 2: Players (NEXT)
- Implement Player class
- Manage player state and chips
- Hold player's hole cards
- **Focus**: Encapsulation and object state management

### Phase 3: Basic Game Flow
- Implement PokerGame class
- Game stages and turn management
- **Focus**: Game orchestration and control flow

### Phase 4: Hand Evaluation
- Implement HandEvaluator class
- Detect all poker hand types
- **Focus**: Algorithms and card analysis

### Phase 5: Betting System
- Implement BettingManager class
- Pot management and validation
- **Focus**: State management and business logic

### Phase 6: Swing GUI
- Build interactive user interface
- Visual card display and player interface
- **Focus**: Event-driven programming and Swing components

## 🚀 How to Use This Project

1. **Read the code carefully** - comments explain every important part
2. **Understand before coding** - try to grasp concepts before implementation
3. **Experiment** - modify code and see what happens
4. **Ask questions** - the code will prompt with learning questions
5. **Complete the phases** - one phase at a time, in order

## 💡 Key Java Concepts Covered
- Object-Oriented Programming (OOP)
- Enums
- Collections (ArrayList, Collections utility)
- Encapsulation and Access Modifiers
- Method design
- Event-driven programming (GUI)
- Lambda expressions (in GUI)
- Testing strategies

## 📝 Current Phase: PHASE 1 - Card System

Starting implementation of the foundation card system...

## 🎓 Educational Goals
By completing this project, you will understand:
- How to structure a complete Java application
- OOP design principles in practice
- How to separate concerns (Model, Game Logic, GUI)
- Card game mechanics and algorithms
- Event-driven GUI programming
- Professional coding practices

---
**Status**: Phase 1 starting  
**Last Updated**: May 20, 2026
