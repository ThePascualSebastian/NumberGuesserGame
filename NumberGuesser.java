import java.util.Scanner;
import java.util.Random;
import java.util.InputMismatchException;

public class NumberGuesser {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        Random rand = new Random();

        final int MAX_ATTEMPTS = 6;
        final int UPPER_BOUND = 100;

        boolean playAgain = true;
        int int_random; 
        int userInput;
        int userAttempts;
        String userSelection;

        System.out.println("Welcome to The Number Guessing Game!");
        System.out.println("I the 'bot' will generate a number from 0 - " + UPPER_BOUND);
        System.out.println("You will have " + MAX_ATTEMPTS + " attempts to try and guess the number. Good Luck!!!");


        while (playAgain) {
            int_random = rand.nextInt(UPPER_BOUND);
            userInput = -1;
            userAttempts = 0;
            while (userAttempts != MAX_ATTEMPTS) {
                System.out.println("\nCurrent attempts: " + userAttempts);
                System.out.print("Enter your guess: ");
                while (true) {
                    try {
                        userInput = scnr.nextInt();
                        System.out.println();
                        break; // Break out of the loop if a valid number is entered
                    } catch (InputMismatchException e) {
                        System.out.println("Invalid input. Please enter a number.");
                        scnr.nextLine(); // Clear the input buffer
                    }
                }
                userAttempts++;
                if (userInput == int_random) {
                    System.out.println("\nCONGRATULATIONS! You guessed the number!");
                    System.out.println("The mystery number was " + int_random + "!");
                    if (userAttempts == 1) {
                        System.out.println("It took you " + userAttempts + " attempt!");
                    }
                    else {
                        System.out.println("It took you " + userAttempts + " attempts!");
                    }
                    break;
                }
                else if (userInput > int_random) {
                    System.out.println("The mystery number is lower than your guess");
                }
                else if (userInput < int_random) {
                    System.out.println("The mystery number is higher than your guess");
                }
            }
            if (userAttempts == MAX_ATTEMPTS && userInput != int_random) {
                System.out.println("\nSorry but you lost (LMAO) the mystery number was " + int_random);
                System.out.println("Better luck next time BOZO!!!");
            }
            System.out.println("\nWould you like to play again? y/n");
            while (true) {
                userSelection = scnr.next();
                if (userSelection.equalsIgnoreCase("n")) {
                    System.out.println("\nThank you for playing!");
                    System.exit(0);
                }
                else if (userSelection.equalsIgnoreCase("y")) {
                    break;
                }
                else {
                    System.out.println("Please enter 'y' or 'n'.");
                }
            }
            System.out.println("\nWelcome back bozo! - Credit: Gabino Morales");
        }
        scnr.close();
    }
}