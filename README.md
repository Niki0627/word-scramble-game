# 🎮 Word Scramble Game (Java)

A terminal-based word scramble game built with core Java concepts —
perfect for a lab assignment or viva demonstration.

## 📌 Objective

The program randomly selects a word, scrambles its letters, and asks
the player to guess the original word. Points are earned for correct
answers, and the player has a limited number of lives and a time
limit per round.

## 🎯 Features

- ✅ Random word selection from multiple categories
- ✅ Random letter scrambling
- ✅ Score calculation (+10 per correct answer)
- ✅ Multiple rounds per game (8 rounds)
- ✅ Play Again option
- ✅ Hint system (reveals one letter, costs 3 points)
- ✅ Difficulty levels: Easy / Medium / Hard
- ✅ 3 lives — lose a life on a wrong or timed-out answer
- ✅ 30-second timer per word
- ✅ High score saved to `leaderboard.txt`

## 📚 Word Categories

| Category    | Words                                                   |
|-------------|----------------------------------------------------------|
| Programming | JAVA, PYTHON, CODING, ARRAY, STRING, METHOD, OBJECT, CLASS, LOOP, VARIABLE |
| Fruits      | APPLE, MANGO, BANANA, ORANGE, GRAPES                     |
| Countries   | INDIA, JAPAN, CANADA, BRAZIL, FRANCE                     |

## 🏆 Difficulty Levels

| Level  | Words                                              |
|--------|-----------------------------------------------------|
| Easy   | JAVA, CODE, BOOK, TREE                              |
| Medium | PYTHON, OBJECT, METHOD, STRING                      |
| Hard   | ALGORITHM, INHERITANCE, POLYMORPHISM, ENCAPSULATION |

## 🧠 Java Concepts Used

- Arrays & Collections (`List`, `Map`, `Set`)
- Strings & `StringBuilder`
- `Random` class
- Loops (`for`, `while`, `do-while`)
- `if-else` and `switch`
- Methods & classes (OOP structure)
- `Scanner` for input
- `ExecutorService` / `Future` for the round timer
- File I/O (`java.nio.file`) for the high score leaderboard

## 📂 Project Structure

```
WordScrambleGame/
│
├── src/
│   ├── Main.java          # Entry point
│   ├── Game.java           # Core gameplay loop, timer, hints, lives
│   ├── WordManager.java     # Word categories, scrambling, hints
│   └── ScoreManager.java    # Score, lives, high score persistence
│
├── README.md
└── .gitignore
```

## ▶️ How to Run

You'll need a JDK installed (Java 11+ recommended).

**macOS / Linux:**

```bash
cd WordScrambleGame/src
javac *.java -d ../out
cd ../out
java Main
```

**Windows (Command Prompt / PowerShell):**

```bat
cd WordScrambleGame\src
javac *.java -d ..\out
cd ..\out
java -cp . Main
```

> **Note for Windows users:** if you run `java Main` and see
> `Error: Could not find or load main class Main`, it's usually
> because a system `CLASSPATH` environment variable is set, which
> stops Java from automatically searching the current folder. Using
> `java -cp . Main` (as above) tells Java explicitly to look in the
> current directory and avoids the issue. You can check whether this
> applies to you with `echo %CLASSPATH%` — if it prints something,
> that's why.

## 🕹️ Sample Gameplay

```
=================================
      WORD SCRAMBLE GAME
=================================

Score: 0

Scrambled Word: ETUPMOCR

Your Guess: COMPUTER

✅ Correct!

Score: 10
```

```
Scrambled Word: AYTNOHP

Your Guess: JAVA

❌ Wrong!

Correct Answer: PYTHON

Score: 20
```

```
========================
GAME OVER

Final Score : 80

Excellent!

Play Again?

1. Yes
2. No
```

## ⭐ Possible Extensions

- Sound effects
- GUI version (JavaFX / Swing)
- Multiplayer / turn-based scoring
- Category selection menu (currently difficulty-based; categories are
  defined in `WordManager` and easy to wire into a menu)

## 📋 Sample Flow

```
WELCOME TO WORD SCRAMBLE
   1. Play Game
   2. Instructions
   3. Exit
        ↓
Choose Difficulty (Easy / Medium / Hard)
        ↓
Random Word Selected → Scrambled Word Displayed
        ↓
User Guess (or HINT)
        ↓
Correct? → Yes: +10 points | No: show correct word, lose a life
        ↓
Next Round (or Game Over if out of lives)
        ↓
Display Final Score + High Score
        ↓
Play Again?
```

---

Built as a lab project to demonstrate core Java concepts in a
compact, terminal-based application.
