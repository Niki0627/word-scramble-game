import java.io.*;
import java.nio.file.*;

/**
 * ScoreManager
 * ------------
 * Tracks the current score, lives, and persists the
 * all-time high score to a text file (leaderboard.txt).
 */
public class ScoreManager {

    private int score;
    private int lives;
    private static final int STARTING_LIVES = 3;
    private static final int POINTS_PER_CORRECT = 10;
    private static final int HINT_PENALTY = 3;
    private static final String HIGH_SCORE_FILE = "leaderboard.txt";

    public ScoreManager() {
        this.score = 0;
        this.lives = STARTING_LIVES;
    }

    public void addPoints() {
        score += POINTS_PER_CORRECT;
    }

    public void applyHintPenalty() {
        score = Math.max(0, score - HINT_PENALTY);
    }

    public void loseLife() {
        lives--;
    }

    public boolean isGameOver() {
        return lives <= 0;
    }

    public int getScore() {
        return score;
    }

    public int getLives() {
        return lives;
    }

    public void reset() {
        score = 0;
        lives = STARTING_LIVES;
    }

    /**
     * Reads the current high score from the leaderboard file.
     * Returns 0 if the file doesn't exist yet.
     */
    public int getHighScore() {
        try {
            Path path = Paths.get(HIGH_SCORE_FILE);
            if (!Files.exists(path)) {
                return 0;
            }
            String content = new String(Files.readAllBytes(path)).trim();
            if (content.isEmpty()) {
                return 0;
            }
            return Integer.parseInt(content.split("\\r?\\n")[0].trim());
        } catch (IOException | NumberFormatException e) {
            return 0;
        }
    }

    /**
     * Saves the score to the leaderboard file if it's a new high score.
     * Also appends the score to a running history below the high score line.
     */
    public void updateHighScore(int finalScore) {
        int currentHigh = getHighScore();
        int newHigh = Math.max(currentHigh, finalScore);

        try {
            StringBuilder sb = new StringBuilder();
            sb.append(newHigh).append(System.lineSeparator());
            sb.append("--- Score History ---").append(System.lineSeparator());

            Path path = Paths.get(HIGH_SCORE_FILE);
            if (Files.exists(path)) {
                String content = new String(Files.readAllBytes(path));
                String[] lines = content.split("\\r?\\n");
                for (int i = 2; i < lines.length; i++) {
                    sb.append(lines[i]).append(System.lineSeparator());
                }
            }
            sb.append("Score: ").append(finalScore).append(System.lineSeparator());

            Files.write(path, sb.toString().getBytes());
        } catch (IOException e) {
            System.out.println("(Could not save high score: " + e.getMessage() + ")");
        }
    }
}
