import java.util.*;
import java.util.concurrent.*;

/**
 * Game
 * ----
 * Drives the main gameplay loop: difficulty selection,
 * scrambling, timed guessing, hints, lives, and scoring.
 */
public class Game {

    private final Scanner scanner;
    private final WordManager wordManager;
    private final ScoreManager scoreManager;
    private static final int TIME_LIMIT_SECONDS = 30;
    private static final int ROUNDS_PER_GAME = 8;

    public Game() {
        scanner = new Scanner(System.in);
        wordManager = new WordManager();
        scoreManager = new ScoreManager();
    }

    public void start() {
        printWelcomeBanner();

        boolean playing = true;
        while (playing) {
            int choice = readMenuChoice();
            switch (choice) {
                case 1:
                    playGame();
                    break;
                case 2:
                    showInstructions();
                    break;
                case 3:
                    System.out.println("\nThanks for playing! Goodbye.");
                    playing = false;
                    break;
                default:
                    System.out.println("Invalid choice, please try again.");
            }
        }
        scanner.close();
    }

    private void printWelcomeBanner() {
        System.out.println("=================================");
        System.out.println("      WORD SCRAMBLE GAME");
        System.out.println("=================================");
    }

    private int readMenuChoice() {
        System.out.println("\n1. Play Game");
        System.out.println("2. Instructions");
        System.out.println("3. Exit");
        System.out.print("Choose an option: ");
        return readInt();
    }

    private void showInstructions() {
        System.out.println("\n--- INSTRUCTIONS ---");
        System.out.println("- A scrambled word will be shown to you.");
        System.out.println("- Type your guess of the original word and press Enter.");
        System.out.println("- You have " + TIME_LIMIT_SECONDS + " seconds per word.");
        System.out.println("- Correct answers earn +10 points.");
        System.out.println("- You start with 3 lives; a wrong/timed-out answer costs one life.");
        System.out.println("- Type 'HINT' instead of a guess to reveal one letter (costs 3 points).");
        System.out.println("- The game ends when you run out of lives or finish all rounds.");
    }

    private void playGame() {
        int difficulty = chooseDifficulty();
        scoreManager.reset();

        for (int round = 1; round <= ROUNDS_PER_GAME; round++) {
            if (scoreManager.isGameOver()) {
                break;
            }
            playRound(difficulty, round);
        }

        showGameOver();
        offerPlayAgain();
    }

    private int chooseDifficulty() {
        System.out.println("\nChoose Difficulty");
        System.out.println("1. Easy");
        System.out.println("2. Medium");
        System.out.println("3. Hard");
        System.out.print("Enter choice: ");
        int choice = readInt();
        if (choice < 1 || choice > 3) {
            System.out.println("Invalid choice, defaulting to Medium.");
            return 2;
        }
        return choice;
    }

    private void playRound(int difficulty, int roundNumber) {
        String word = wordManager.getRandomWord(difficulty);
        String scrambled = wordManager.scrambleWord(word);

        System.out.println("\n---------------------------------");
        System.out.println("Round " + roundNumber + "   |   Score: " + scoreManager.getScore()
                + "   |   Lives: " + livesDisplay());
        System.out.println("Scrambled Word: " + scrambled);
        System.out.println("(Type your guess, or 'HINT' for a letter clue)");

        boolean roundOver = false;
        Set<Integer> revealedIndexes = new HashSet<>();

        while (!roundOver) {
            String guess = readGuessWithTimeout(TIME_LIMIT_SECONDS);

            if (guess == null) {
                System.out.println("\n Time's up!");
                System.out.println("Correct Answer: " + word);
                scoreManager.loseLife();
                roundOver = true;
                continue;
            }

            guess = guess.trim().toUpperCase();

            if (guess.equals("HINT")) {
                int hintIndex = pickHintIndex(word, revealedIndexes);
                revealedIndexes.add(hintIndex);
                scoreManager.applyHintPenalty();
                System.out.println("Hint: " + wordManager.getHint(word, hintIndex)
                        + "   (Score: " + scoreManager.getScore() + ")");
                System.out.print("Your Guess: ");
                continue;
            }

            System.out.println("\nYour Guess: " + guess);

            if (guess.equals(word)) {
                System.out.println("Correct!");
                scoreManager.addPoints();
                System.out.println("Score: " + scoreManager.getScore());
            } else {
                System.out.println(" Wrong!");
                System.out.println("Correct Answer: " + word);
                scoreManager.loseLife();
                System.out.println("Score: " + scoreManager.getScore());
            }
            roundOver = true;
        }

        if (scoreManager.isGameOver()) {
            System.out.println("\n You're out of lives!");
        }
    }

    private int pickHintIndex(String word, Set<Integer> revealed) {
        Random random = new Random();
        int index;
        if (revealed.size() >= word.length()) {
            return 0;
        }
        do {
            index = random.nextInt(word.length());
        } while (revealed.contains(index));
        return index;
    }

    /**
     * Reads a guess from the user, enforcing a time limit using a
     * separate thread so the main game loop isn't blocked forever.
     * Returns null if the time limit is exceeded.
     */
    private String readGuessWithTimeout(int timeoutSeconds) {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        System.out.print("Your Guess: ");
        Future<String> future = executor.submit(scanner::nextLine);

        try {
            return future.get(timeoutSeconds, TimeUnit.SECONDS);
        } catch (TimeoutException e) {
            future.cancel(true);
            return null;
        } catch (InterruptedException | ExecutionException e) {
            return null;
        } finally {
            executor.shutdownNow();
        }
    }

    private String livesDisplay() {
        return String.valueOf(scoreManager.getLives());
    }

    private void showGameOver() {
        int finalScore = scoreManager.getScore();
        scoreManager.updateHighScore(finalScore);

        System.out.println("\n========================");
        System.out.println("GAME OVER");
        System.out.println();
        System.out.println("Final Score : " + finalScore);
        System.out.println(rating(finalScore));
        System.out.println("High Score  : " + scoreManager.getHighScore());
        System.out.println("========================");
    }

    private String rating(int score) {
        if (score >= 70) return "Excellent!";
        if (score >= 40) return "Great job!";
        if (score >= 20) return "Not bad!";
        return "Keep practicing!";
    }

    private void offerPlayAgain() {
        System.out.println("\nPlay Again?");
        System.out.println("1. Yes");
        System.out.println("2. No");
        System.out.print("Enter choice: ");
        int choice = readInt();
        if (choice == 1) {
            playGame();
        }
    }

    private int readInt() {
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // consume newline
        return value;
    }
}