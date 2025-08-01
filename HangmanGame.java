import java.util.Scanner;

public class HangmanGame {

    private static String[] words = {"java", "python", "javascript", "ruby", "swift"};
    private static String word;
    private static char[] wordToGuess;
    private static boolean[] guessed;
    private static int remainingGuesses = 6;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Select a random word from the list
        word = words[(int) (Math.random() * words.length)];
        wordToGuess = new char[word.length()];
        guessed = new boolean[word.length()];

        // Initialize wordToGuess with underscores
        for (int i = 0; i < wordToGuess.length; i++) {
            wordToGuess[i] = '_';
        }

        System.out.println("Welcome to Hangman!");
        System.out.println("Guess the word: ");
        printWord();

        while (remainingGuesses > 0) {
            System.out.print("Enter a letter: ");
            String input = scanner.nextLine().toLowerCase();

            if (input.length() != 1 || !Character.isLetter(input.charAt(0))) {
                System.out.println("Please enter a valid single letter.");
                continue;
            }

            char guess = input.charAt(0);
            boolean found = false;

            for (int i = 0; i < word.length(); i++) {
                if (word.charAt(i) == guess && !guessed[i]) {
                    guessed[i] = true;
                    wordToGuess[i] = guess;
                    found = true;
                }
            }

            if (!found) {
                remainingGuesses--;
                System.out.println("Incorrect guess. Remaining guesses: " + remainingGuesses);
            }

            printWord();

            if (isWordGuessed()) {
                System.out.println("Congratulations! You guessed the word.");
                break;
            }
        }

        if (remainingGuesses == 0) {
            System.out.println("You ran out of guesses. The word was: " + word);
        }

        scanner.close();
    }

    private static void printWord() {
        for (char c : wordToGuess) {
            System.out.print(c + " ");
        }
        System.out.println();
    }

    private static boolean isWordGuessed() {
        for (boolean b : guessed) {
            if (!b) {
                return false;
            }
        }
        return true;
    }
}


