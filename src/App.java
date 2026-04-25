import java.util.Random;
import java.util.Scanner;

public class App {
  public static void main(String[] args) throws Exception {

    // Objects Setup
    try (Scanner scanner = new Scanner(System.in)) {

      Random random = new Random();
  
      // Variable Setup
      int targetNumber; // From 0 (Included) to 100 (Included)
      int numberOfTries;
      int userGuess;
      boolean hasGuessedCorrectly;
      boolean wantToContinue = true;
      String wantToContinueInput;

      // Debugger
      String debugModeInput;
      boolean debugMode;
      
      // Quality of life
      String separator = "======================";

      // Start
      while (wantToContinue) {

      // Reseter
      targetNumber = random.nextInt(100) + 1; // From 0 (Included) to 100 (Included)
      numberOfTries = 0;
      hasGuessedCorrectly = false;
      wantToContinue = true;
      wantToContinueInput = "";
      debugModeInput = "";
      debugMode = false;

        while (!debugModeInput.equals("y") && !debugModeInput.equals("n")) {
          try {
            System.out.print("Debug Mode? (Y/N)\n>> ");
            debugModeInput = scanner.next().toLowerCase();
            debugMode = debugModeInput.equals("y");
          } catch (Exception e) {
            scanner.next(); // Clear input
            System.out.println("Invalid Input. Try again.");
          }
        }
  
        System.out.println("Welcome to the Number Guessing Game!");
        System.out.println("I have picked a number between 1 and 100. Try to guess it!");
        System.out.println((debugMode) ? ("\n(Debug) Number: " + targetNumber) : (""));

        while (!hasGuessedCorrectly) {
  
          // Getting user's guess
          System.out.println(separator);
          System.out.print("Your guess:\n>> ");
  
          try {
            userGuess = scanner.nextInt();
            numberOfTries++;
          } catch (Exception e) {
            System.out.println("Invalid Input! Please enter a whole number.");
            System.out.println((debugMode) ? ("(Debug) " + e) : (""));
            scanner.next(); // Clear
            continue;
          }
  
          System.out.println(separator);
    
          if (userGuess > 100 || userGuess < 0) {
            System.out.println("That is out of bounds!");
          } else if (userGuess < targetNumber) {
            System.out.println("Higher!");
          } else if (userGuess > targetNumber) {
            System.out.println("Lower!");
          } else {
            hasGuessedCorrectly = true;
            System.out.println("");
            System.out.println(separator);
            System.out.println("Spot on!");
            System.out.println(separator);
            System.out.println("Here are the stats:");
            System.out.println("Target Number: " + targetNumber);
            System.out.println("Number of Tries: " + numberOfTries);
            System.out.println(separator);
            System.out.println("");
          }
        }
        while (!wantToContinueInput.equals("y") && !wantToContinueInput.equals("n")) {
          try {
            System.out.print("Would you like to replay? (Y/N)\n>> ");
            wantToContinueInput = scanner.next().toLowerCase();
            wantToContinue = wantToContinueInput.equals("y");
          } catch (Exception e) {
            System.out.println("Invalid Input. Try Again.");
            System.out.println((debugMode) ? ("Debug: " + e) : (""));
            scanner.next(); // Clear
          }
        }
      }
      System.out.println(separator);
      System.out.println("Thank you for playing!");
      System.out.println(separator);
    }
  }
}
