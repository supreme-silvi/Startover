package Part5;// Java can use the Random class to generate random numbers from the java.util package to try and guess your number!

import java.util.Random;
import java.util.Scanner;

public class P25_Random {
    public static void main(String[] args) {


        Random random = new Random();

        int guess = random.nextInt(11);
        System.out.println("The comuter guesses: " + guess); // 0-10

        // random can now be used in our program
        // to generate new integers from 0 to any number minus 1. In the example above,
        // we're using 11 as the number that is exclusive from the range.

        int coin = random.nextInt(2); // 0-1
        int dicey = random.nextInt(6); // 0-5
        int lottery = random.nextInt(60); // 0-59

        Scanner scanner = new Scanner(System.in);
        Random randomNumb = new Random();

        System.out.println("Think of a number between 1 and 10: ");
        int userNumber = scanner.nextInt();

        int computerGuess = random.nextInt(10) + 1;

        System.out.println("💻 The computer guesses: " + computerGuess);

        if (computerGuess == userNumber) {
            System.out.println("✅ The computer guessed right!");
        } else {
            System.out.println("❌ The computer guessed wrong!");
        }

    }
}
