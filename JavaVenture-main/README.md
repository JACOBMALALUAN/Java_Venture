# JavaVenture
### An Educational Java Console Adventure Game

---

## 📖 Description / Overview

**JavaVenture** is a console-based educational adventure game that transforms Java programming revision into an exciting five-level quest. Players battle themed enemies by answering multiple-choice Java programming questions, testing their knowledge while having fun.

**Main Features:**
- 🎮 5 challenging levels with themed enemies (Code Bugs, Syntax Errors, Logic Exceptions)
- ❓ 40 curated Java programming questions with shuffled deck system
- 💯 Health, score, and combo streak tracking
- 🏆 Persistent leaderboard system (Top 10 players)
- 📊 Game statistics and detailed logging
- 💡 Hint system (3 hints per game)

**Problem it Solves:**
JavaVenture makes learning Java programming concepts engaging and interactive. Instead of passive reading, students actively test their knowledge in a gamified environment, reinforcing OOP concepts through practical application.

---

## 🎯 OOP Concepts Applied

### 1. Encapsulation
**Definition:** Bundling data (fields) with methods that operate on that data, restricting direct access.

**Implementation in JavaVenture:**
- `Player.java`: Private fields (`username`, `health`, `score`) with public getters/setters
- `Question.java`: Private fields (`questionText`, `choices`, `correctAnswerIndex`) accessed through getters
- `Leaderboard.java`: Private `entries` list with controlled access via `addEntry()`, `display()`
- **Example:**
```java
public class Player extends GameObject {
    private int health;         // Private field
    private int score;          // Private field
    
    public int getHealth() { return health; }           // Controlled access
    public void takeDamage(int amount) {                // Controlled modification
        health = Math.max(0, health - amount);
    }
}
```

### 2. Inheritance
**Definition:** A mechanism where a child class inherits properties and behaviors from a parent class.

**Implementation in JavaVenture:**
- `Player extends GameObject` - inherits name, position, and abstract methods
- `Enemy extends GameObject` - inherits from the same base class
- `MinorEnemy extends Enemy` - specific enemy type
- `MajorEnemy extends Enemy` - specific enemy type  
- `BossEnemy extends Enemy` - specific enemy type

**Class Hierarchy:**
```
GameObject (abstract parent)
    ├── Player (inherits name, x, y, interact(), getDescription())
    └── Enemy (inherits from GameObject)
            ├── MinorEnemy   (inherits from Enemy)
            ├── MajorEnemy   (inherits from Enemy)
            └── BossEnemy    (inherits from Enemy)
```

### 3. Polymorphism
**Definition:** Objects of different classes responding to the same method call in different ways.

**Implementation in JavaVenture:**
- `interact()` method behaves differently for Player vs different Enemy types
- `displayArt()` shows different ASCII art based on enemy type (MinorEnemy, MajorEnemy, BossEnemy)
- `getDescription()` returns type-specific descriptions
- **Example:**
```java

List<Enemy> enemies = level.getEnemies();
for (Enemy enemy : enemies) {
    enemy.interact();      
    enemy.displayArt();    
}
```

### 4. Abstraction
**Definition:** Hiding complex implementation details and showing only essential features.

**Implementation in JavaVenture:**
- `GameObject` is an **abstract class** with abstract methods `interact()` and `getDescription()`
- Subclasses MUST implement these methods - enforces a contract
- `QuestionBank` hides shuffling logic; callers just call `getNextQuestion()`
- **Example:**
```java
public abstract class GameObject {
    public abstract void interact();        
    public abstract String getDescription(); 
}
```

### 5. Exception Handling
**Definition:** Mechanism to handle runtime errors gracefully without crashing.

**Implementation in JavaVenture:**
- **NumberFormatException**: Handles invalid user input when parsing menu choices
- **IOException**: Handles file read/write errors in `Leaderboard.java`
- **try-with-resources**: Automatic stream closing for file operations
- **Example:**
```java


try (java.io.BufferedReader reader = new java.io.BufferedReader(
        new java.io.FileReader(DATA_FILENAME))) {
    // Read file safely
} catch (java.io.IOException e) {
    System.out.println("Could not load leaderboard: " + e.getMessage());
}


try {
    int choice = Integer.parseInt(input);
} catch (NumberFormatException e) {
    System.out.println("Invalid input. Please enter a number.");
}
```

---

## 📁 Program Structure

### Class Diagram (Text-Based)
```
┌─────────────────────────────────────────────────────────────────┐
│                         JavaVenture                             │
│   (Main Controller - Game loop, menu, combat, Q&A system)       │
└─────────────────────────────────────────────────────────────────┘
                                │
        ┌───────────────────────┼───────────────────────┐
        ▼                       ▼                       ▼
┌──────────────┐      ┌──────────────┐      ┌──────────────────┐
│    Level     │      │ QuestionBank │      │   Leaderboard    │
│ (5 themed    │      │ (40 questions│      │ (Score tracking, │
│  levels)     │      │  shuffled)   │      │  CSV storage)    │
└──────────────┘      └──────────────┘      └──────────────────┘
        │                     │
        ▼                     ▼
┌──────────────┐      ┌──────────────┐
│    Enemy     │      │   Question   │
│ (Base class) │      │ (Model class)│
└──────────────┘      └──────────────┘
        │
        ├── MinorEnemy (1 question to defeat)
        ├── MajorEnemy (2 questions to defeat)
        └── BossEnemy  (3 questions to defeat)

┌─────────────────────────────────────────────────────────────────┐
│                    GameObject (Abstract)                         │
│   - name, x, y coordinates                                      │
│   - abstract interact(), abstract getDescription()              │
└─────────────────────────────────────────────────────────────────┘
                    ▲                   ▲
                    │                   │
            ┌───────┴───────┐   ┌───────┴───────┐
            │    Player     │   │     Enemy     │
            │ (health,score)│   │ (questionCount│
            │               │   │  subclasses)  │
            └───────────────┘   └───────────────┘
```

### File Descriptions
| File | Role | OOP Concepts |
|------|------|--------------|
| `JavaVenture.java` | Main controller, game loop, menu system | Uses all classes |
| `GameObject.java` | Abstract base class for entities | **Abstraction** |
| `Player.java` | Player character with health/score | **Inheritance, Encapsulation** |
| `Enemy.java` | Base enemy + MinorEnemy, MajorEnemy, BossEnemy | **Inheritance, Polymorphism** |
| `Level.java` | Generates themed levels with enemies | **Encapsulation, Polymorphism** |
| `Question.java` | Question data model | **Encapsulation** |
| `QuestionBank.java` | 40 questions with shuffle system | **Encapsulation, Abstraction** |
| `Leaderboard.java` | Score persistence to CSV | **Encapsulation, Exception Handling** |

---

## 🚀 How to Run the Program

### Prerequisites
- Java Development Kit (JDK) 17 or higher
- Command line / Terminal access

### Step-by-Step Instructions

**Step 1: Open Terminal/Command Prompt**
```powershell

cd "c:\Users\Jacob Malaluan\Downloads\JavaVenture-main\JavaVenture-main"
```

**Step 2: Compile all Java files**
```powershell
javac *.java
```

**Step 3: Run the game**
```powershell
java JavaVenture
```

### Alternative (If javac is not in PATH)
```powershell

& "C:\Program Files\Java\jdk-21\bin\javac.exe" *.java
& "C:\Program Files\Java\jdk-21\bin\java.exe" JavaVenture
```

---

## 📺 Sample Output

### Main Menu
```
╔══════════════════════════════════════════════════════════╗
║           J  A  V  A     V  E  N  T  U  R  E             ║
╠══════════════════════════════════════════════════════════╣
║                                                          ║
║        An Epic Educational Java Adventure Game!          ║
║                                                          ║
╚══════════════════════════════════════════════════════════╝

╔══════════════════════════════════════════════════════════╗
║                      MAIN MENU                           ║
╠══════════════════════════════════════════════════════════╣
║  [1] Start New Game     - Begin your adventure           ║
║  [2] View Leaderboard   - See top players                ║
║  [3] Game Instructions  - Learn how to play              ║
║  [4] Statistics         - View game stats                ║
║  [5] Reset Leaderboard  - Clear saved scores             ║
║  [6] Exit               - Quit game                      ║
╚══════════════════════════════════════════════════════════╝

Choose an option (1-6 or 'exit'): 
```

### Gameplay Example
```
╔══════════════════════════════════════════════════════════╗
║                     LEVEL 1                              ║
╠══════════════════════════════════════════════════════════╣
║  The Basics                                              ║
╚══════════════════════════════════════════════════════════╝

╔════════════════════════════════════════════════╗
║            ENEMY 1 OF 3                        ║
╚════════════════════════════════════════════════╝

╔══════════════════════════════════════════════════════════╗
║  [BUG] Minor threat detected: Null Nibbler!              ║
╚══════════════════════════════════════════════════════════╝

╔══════════════════════════════════════════════════════════╗
║  [QUESTION] Question 1 of 1                              ║
╠══════════════════════════════════════════════════════════╣
║  Which symbol is used for multiplication?
╚══════════════════════════════════════════════════════════╝
1. *
2. x
3. X
4. #

-> Enter your answer (1-4 or type 'hint' (3 left) or 'exit'): 1

✅ Correct! +10 points!

[HP] [▰▰▰▰▰▰▰▰▰▰] 100/100 | [SCORE] 10

Progress [▰▰▰▰▰▰▰▱▱▱▱▱▱▱▱▱▱▱▱▱] 1/3 (33%)
```

### Leaderboard Display
```
╔════════════════════════════════════════════════════════╗
║                    LEADERBOARD                         ║
╠════════════════════════════════════════════════════════╣
║  Rank  Username                          Score         ║
║────────────────────────────────────────────────────────║
║  #1    PlayerOne                          1250         ║
║  #2    JavaMaster                         1100         ║
║  #3    CodeNinja                           950         ║
╚════════════════════════════════════════════════════════╝
```

---

## 👨‍💻 Author and Acknowledgement

### Authors
- **Arguilles, Ashley F.**
- **Gonzales, Christian B.**
- **Malaluan, Jacob Marcus C.**

### Team Name
**Game Set Go**

### Acknowledgements
- First and foremost, we would like to express our heartfelt appreciation to **Ma'am Grace Alib** for her unwavering guidance throughout this project.
- We also extend our gratitude to our parents, siblings, classmates, friends, and dormmates for their continued support and encouragement.
- Our special thanks to **Batangas State University – Alangilan Campus** and the **College of Informatics and Computing Sciences** for providing a supportive learning environment and the resources we needed to complete this work.

---

## 🔮 Future Enhancements

- [ ] Add more question categories (Data Structures, Algorithms)
- [ ] Implement difficulty settings (Easy, Medium, Hard)
- [ ] Add sound effects and background music
- [ ] Create a GUI version using JavaFX
- [ ] Add multiplayer mode
- [ ] Implement achievement system

---

## 📚 References

- Oracle Java Documentation: https://docs.oracle.com/en/java/
- Object-Oriented Programming Concepts
- Java Collections Framework
- Educational quiz sources curated from Java textbooks and lecture materials

---

*Enjoy learning Java concepts while keeping your combo streak alive!*

*Last Updated: December 2024*