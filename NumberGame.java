
import java.util.*;

public class NumberGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int maxAttempts = 5;
        int score = 0;

        while (true) {
            // ✅ Corrected method: nextInt(100) + 1 gives 1 to 100
            int number = rand.nextInt(100) + 1;
            int attempts = 0;
            boolean guessed = false;

            System.out.println("\nGuess a number between 1 to 100:");

            while (attempts < maxAttempts) {
                System.out.print("Enter your guess: ");
                int guess = sc.nextInt();
                attempts++;

                if (guess == number) {
                    System.out.println("🎉 Correct! You guessed it in " + attempts + " attempts.");
                    guessed = true;
                    score++;
                    break;
                } else if (guess > number) {
                    System.out.println("📉 Too high!");
                } else {
                    System.out.println("📈 Too low!");
                }
            }

            if (!guessed) {
                System.out.println("❌ Out of attempts! The number was: " + number);
            }

            System.out.print("Play again? (yes/no): ");
            String playAgain = sc.next();
            if (!playAgain.equalsIgnoreCase("yes")) {
                break;
            }
        }

        System.out.println("🏆 Your total score: " + score);
        sc.close();
    }
}
