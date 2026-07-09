import java.util.*;

/**
 * WordManager
 * ------------
 * Responsible for:
 *  - Storing word categories
 *  - Picking random words based on difficulty
 *  - Scrambling words
 *  - Providing hints (reveal one letter)
 */
public class WordManager {

    private final Map<String, List<String>> categories;
    private final Random random;

    // Difficulty word banks (mixed across categories)
    private final List<String> easyWords;
    private final List<String> mediumWords;
    private final List<String> hardWords;

    // Tracks the last word given out per difficulty so the same
    // word doesn't appear twice in a row.
    private final Map<Integer, String> lastWordByDifficulty;

    public WordManager() {
        random = new Random();
        categories = new HashMap<>();

        categories.put("Programming", Arrays.asList(
                "JAVA", "PYTHON", "CODING", "ARRAY", "STRING",
                "METHOD", "OBJECT", "CLASS", "LOOP", "VARIABLE"
        ));

        categories.put("Fruits", Arrays.asList(
                "APPLE", "MANGO", "BANANA", "ORANGE", "GRAPES"
        ));

        categories.put("Countries", Arrays.asList(
                "INDIA", "JAPAN", "CANADA", "BRAZIL", "FRANCE"
        ));

        easyWords = Arrays.asList("JAVA", "CODE", "BOOK", "TREE", "FISH", "STAR", "MOON", "GAME");
        mediumWords = Arrays.asList("PYTHON", "OBJECT", "METHOD", "STRING", "ARRAY", "CLASS");
        hardWords = Arrays.asList("ALGORITHM", "INHERITANCE", "POLYMORPHISM", "ENCAPSULATION", "RECURSION");

        lastWordByDifficulty = new HashMap<>();
    }

    /**
     * Returns a random word for the given difficulty level.
     * Guaranteed not to be the same word given out last time for
     * that difficulty (as long as the pool has more than one word).
     * @param difficulty 1 = Easy, 2 = Medium, 3 = Hard
     */
    public String getRandomWord(int difficulty) {
        List<String> pool;
        switch (difficulty) {
            case 1:
                pool = easyWords;
                break;
            case 2:
                pool = mediumWords;
                break;
            case 3:
                pool = hardWords;
                break;
            default:
                pool = mediumWords;
        }

        String lastWord = lastWordByDifficulty.get(difficulty);
        String chosen;
        do {
            chosen = pool.get(random.nextInt(pool.size()));
        } while (chosen.equals(lastWord) && pool.size() > 1);

        lastWordByDifficulty.put(difficulty, chosen);
        return chosen;
    }

    /**
     * Scrambles the letters of a word until the result
     * is different from the original (avoids "no-op" scrambles).
     */
    public String scrambleWord(String word) {
        List<Character> letters = new ArrayList<>();
        for (char c : word.toCharArray()) {
            letters.add(c);
        }

        String scrambled;
        int attempts = 0;
        do {
            Collections.shuffle(letters, random);
            StringBuilder sb = new StringBuilder();
            for (char c : letters) {
                sb.append(c);
            }
            scrambled = sb.toString();
            attempts++;
        } while (scrambled.equals(word) && attempts < 10 && word.length() > 1);

        return scrambled;
    }

    /**
     * Returns a hint by revealing one letter of the word.
     * Already-revealed positions are marked with underscores except the hint index.
     *
     * @param word       the original word
     * @param revealIndex which letter position to reveal (0-based)
     */
    public String getHint(String word, int revealIndex) {
        StringBuilder hint = new StringBuilder();
        for (int i = 0; i < word.length(); i++) {
            if (i == revealIndex) {
                hint.append(word.charAt(i));
            } else {
                hint.append('_');
            }
            if (i != word.length() - 1) {
                hint.append(' ');
            }
        }
        return hint.toString();
    }

    public Map<String, List<String>> getCategories() {
        return categories;
    }
}
