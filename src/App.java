import java.util.Random;
import java.util.Scanner;

public class App {
  public static void main(String[] args) throws Exception {

    // Objects Setup
    try (Scanner scanner = new Scanner(System.in)) {

      Random random = new Random();
  
      // Variable Setup
      int targetNumber = random.nextInt(100) + 1; // From 0 (Included) to 100 (Included)
      int numberOfTries = 0;
      int userGuess;
      boolean hasGuessedCorrectly = false;
  
      // Start
      System.out.println("Welcome to the Number Guessing Game!");
      System.out.println("I have picked a number between 1 and 100. Try to guess it!");
  
      while (!hasGuessedCorrectly) {
  
        // Getting user's guess
        System.out.println("====================");
        System.out.print("Your guess:\n >> ");
        userGuess = scanner.nextInt();
        numberOfTries++;
        System.out.println("====================");
  
        if (userGuess > 100 || userGuess < 0) {
          System.out.println("That is out of bounds! (0 - 100)");
        } else if (userGuess < targetNumber) {
          System.out.println("Higher!");
        } else if (userGuess > targetNumber) {
          System.out.println("Lower!");
        } else {
          hasGuessedCorrectly = true;
          System.out.println("");
          System.out.println("====================");
          System.out.println("Spot on!");
          System.out.println("Here are the stats:");
          System.out.println("====================");
          System.out.println("Target Number: " + targetNumber);
          System.out.println("Number of Tries: " + numberOfTries);
          System.out.println("====================");
          System.out.println("");
        }
      }
    }
  }
}
