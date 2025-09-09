import java.util.Random;
import java.util.Scanner;

public class NumberGuessGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int rounds = 0;
        int score = 0;
        String playAgain;

        System.out.println("🎮 Welcome to the Number Guessing Game!");

        do {
            rounds++;
            int numberToGuess = rand.nextInt(100) + 1; // Random number between 1 and 100
            int attempts = 0;
            int maxAttempts = 7; // Limit attempts
            boolean guessedCorrectly = false;

            System.out.println("\nRound " + rounds + ": Guess the number between 1 and 100");
            
            while (attempts < maxAttempts) {
                System.out.print("Enter your guess: ");
                int guess = sc.nextInt();
                attempts++;

                if (guess == numberToGuess) {
                    System.out.println("✅ Correct! You guessed the number in " + attempts + " attempts.");
                    guessedCorrectly = true;
                    score += (maxAttempts - attempts + 1); // More points for fewer attempts
                    break;
                } else if (guess < numberToGuess) {
                    System.out.println("Too low! Try again.");
                } else {
                    System.out.println("Too high! Try again.");
                }
            }

            if (!guessedCorrectly) {
                System.out.println("❌ You've used all attempts. The correct number was " + numberToGuess);
            }

            System.out.print("\nDo you want to play another round? (yes/no): ");
            playAgain = sc.next();

        } while (playAgain.equalsIgnoreCase("yes"));

        System.out.println("\n🏆 Game Over! You played " + rounds + " round(s).");
        System.out.println("Your final score is: " + score);

        sc.close();
    }
}