import java.util.*;
import java.io.*;

public class wordle {
    static final int MAX_ATTEMPTS = 6;
    static Set<String> dictionary = new HashSet<>();
    static Set<String> usedWords = new HashSet<>();
    static Scanner scanner = new Scanner(System.in);
    static Random random = new Random();

    public static void main(String[] args) {
        loadDictionary("words.txt");

        if (dictionary.isEmpty()) {
            System.out.println("Dictionary is empty. Please check words.txt");
            return;
        }

        String targetWord = getRandomWord();
        System.out.println("=== Wordle ===");
        System.out.println("Guess the 5-letter word");

        for (int attempt = 1; attempt <= MAX_ATTEMPTS; attempt++) {
            System.out.print("Attempt " + attempt + ": ");
            String guess = scanner.nextLine().trim().toLowerCase();

            while (!isValidGuess(guess)) {
                System.out.print("Invalid >:( Try again: ");
                guess = scanner.nextLine().trim().toLowerCase();
            }

            if (guess.equals(targetWord)) {
                System.out.println("GG You're right :) The word was: " + targetWord);
                return;
            }

            String feedback = genFeedback(guess, targetWord);
            System.out.println("Feedback: " + feedback);
        }

        System.out.println("Out of attempts :( The word was: " + targetWord);
    }

    static void loadDictionary(String fileName) {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                dictionary.add(line.trim().toLowerCase());
            }
        } catch (IOException e) {
            System.err.println("Error loading dictionary: " + e.getMessage());
        }
    }

    static boolean isValidGuess(String guess) {
        return guess.length() == 5 && dictionary.contains(guess);
    }

    static String getRandomWord() {
        List<String> list = new ArrayList<>(dictionary);
        String word;
        do word = list.get(random.nextInt(list.size()));
        while (usedWords.contains(word) || word.length() != 5);
        usedWords.add(word);
        return word;
    }

    static String genFeedback(String guess, String target) {
        StringBuilder feedback = new StringBuilder("_____");
        boolean[] targetUsed = new boolean[5];

        for (int i = 0; i < 5; i++) {
            if (guess.charAt(i) == target.charAt(i)) {
                feedback.setCharAt(i, 'G');
                targetUsed[i] = true;
            }
        }

        for (int i = 0; i < 5; i++) {
            if (feedback.charAt(i) == 'G') continue;

            for (int j = 0; j < 5; j++) {
                if (!targetUsed[j] && guess.charAt(i) == target.charAt(j)) {
                    feedback.setCharAt(i, 'Y');
                    targetUsed[j] = true;
                    break;
                }
            }
        }

        return feedback.toString();
    }
}