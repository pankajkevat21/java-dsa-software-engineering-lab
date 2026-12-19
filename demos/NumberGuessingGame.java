package demos;

import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Random random = new Random();
        int number = random.nextInt(10); // Generates a value from 0 to 9
        Scanner scan = new Scanner(System.in);
        int wrongGuesses = 0;
        int num;

        do {
            System.out.println("Guess a number from 0 to 9:");
            num = scan.nextInt();

            if (num != number) {
                wrongGuesses++;
                System.out.println("Wrong guess. Try again.");
            }
        } while (num != number);

        System.out.println("Correct! You guessed the number.");
        System.out.println("Number of wrong guesses: " + wrongGuesses);

        if (wrongGuesses == 0) {
            System.out.println("You guessed it on your first try!");
        }
        scan.close();
    }
}
