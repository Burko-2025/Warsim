package utility;

import java.util.InputMismatchException;
import java.util.Scanner;


public class Validator {
  Scanner input = new Scanner(System.in);
  int choice = 0;
  public static final String RESET = "\u001B[0m";
  public static final String BLACK = "\u001B[30m"; // not really black
  public static final String RED = "\u001B[31m";
  public static final String GREEN = "\u001B[32m";
  public static final String YELLOW = "\u001B[33m";
  public static final String BLUE = "\u001B[34m";
  public static final String PURPLE = "\u001B[35m";
  public static final String CYAN = "\u001B[36m";
  public static final String WHITE = "\u001B[37m";
  // constructor
  public Validator() {}
    
  public int validatePick(int maxVal) {

    choice = 0;

    while (true) {
      System.out.printf(BLUE + "Enter a number between 1 and %d:%n" + RESET, maxVal);
      try { // wraps code that can break
        choice = input.nextInt();

        if (choice >= 1 && choice <= maxVal) {
          System.out.println(BLUE + "You entered: " + choice + RESET);
          break; // valid input, exit loop
        } else {
          System.out.printf(RED + "Invalid number. Please enter from 1 to %d%n" + RESET, maxVal);
        }
      } // try
      catch (NumberFormatException e) { // runs only on error
        System.out.println(RED + "That’s not a valid number. Please try again." + RESET);
      } // catch
      finally { // always runs!
        // do nothing
      }
    } // while

    return choice;
  } // validatePick()

  public int validateAttackPick(int maxVal) {
    choice = 0;

    while (true) {
      System.out.printf(GREEN + "Enter a number between 1 and %d:%n", maxVal);
      try {
        choice = input.nextInt();

        if (choice >= 1 && choice <= maxVal) {
          System.out.println("You entered: " + choice + RESET);
          break; // valid input, exit loop
        } else {
          System.out.printf(RED + "Invalid number. Please enter a number from 1 to %d%n" + RESET, maxVal);
        }
      } // try
      catch (NumberFormatException e) {
        System.out.println(RED + "Please try again." + RESET);
      } // catch
    } // while

    return choice;
  
  } // validateAttackPick()
  public int validatePlayAgain() {
    boolean isValid = false;
    System.out.println(PURPLE + "\n===========================");
    System.out.println("== Play again?           ==");
    System.out.println(BLUE + "== 1) Yes                ==" + RESET);
    System.out.println(RED + "== 2) No                 ==" + RESET);
    System.out.println(PURPLE + "===========================" + RESET);
   // playAgainMenu()

    while(!isValid) {
      try {
        choice = input.nextInt();
        // Range validation
        if (choice < 1 || choice > 2) {
          throw new IllegalArgumentException(RED + "Number is out of the valid range (1-2).");
        }
        isValid = true;
      } // try
      catch (InputMismatchException e) {
        System.out.println(RED + "Error: Invalid input. Please enter an integer." + RESET);
        input.nextLine();
      } // input mismatch catch
      catch (IllegalArgumentException e) {
        System.out.println(RED + "Error: " + e.getMessage() + RESET);
      } // illegal arg catch
      finally { // finally always runs!
        if (!isValid) {
          System.out.println("Please try again with valid input." + RESET);
        }
      } // finally
    } // while()
    return choice;
  } // validatePlayAgain()
} // class