package Part1;

import java.util.Scanner;

public class P04_Scanner_HowTo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // The scanner collects user information - its know as an object
        // sets up the scanner so it can read input from the user

        System.out.println("Enter your name: "); // This is kinda a function request
        String name = scanner.nextLine(); // String is the variable so we can write letters for answer - input

        System.out.println("your name is: " + name); // the input will then output the name the user wrote

        // adding the specified text to the variable will ensure making it make sense


        // Try to make a money exchange when it comes to club penguin
        // 1 club penguin coin = 0.0045$

        //first add a scanner and make it possible for user to input value

        System.out.println("Enter Club Penguin coins here: ");

        //after that make a variable for the scanner
        double coins = scanner.nextDouble();

        //make a variable for money value
        double coinValue = 0.0045;

        //Make a calculater for money conversion
        double moneyResult = coins * coinValue;

        //make a result for the money exchange
        System.out.println("You have: " + moneyResult + "$ in your account!" );

        //now you have a club penguin money converter!

    }
}