package Part2;

public class P08_Break {
    public static void main(String[] args) {
        // infinite loops can be potential in programming.
        // Using break terminates a loop

        /*int num = 3;
        while (num < 5) { // this is also by using a while loop
            System.out.println("Hello Darkness my old friend");
            // This will create an infinite loop and write -- Allowed output limit reached --
            // because the number is 3 which is ALWAYS less than 5, it would run the program theriotically forever
        }*/

        for (int i = 1; i <= 5; i++) {
            System.out.println("i = " + i);
            if (i == 3) {
                break; //exit the loop
            }
        }

        System.out.println("loop ended");

        /* Create a loop that counts from 1 to 10. When the loop reaches a number divisible
        by 2 and 3, print "Break at NUM" and exit the loop, with NUM being the number
        that is divisible by 2 and 3.
        To check if a number is divisible by another number, you can use the modulo operator %.

        If a % b is equal to 0, then a is divisible by b. */

        for (int i = 1; i <= 10; i++) { // first place the known variables in a for loop
            if (i % 2 == 0 && i % 3 == 0) { // by creating an if statement you would be able to read the solution
                System.out.println("Break at " + i); // is gonna give u the result of 6
                break;
            }


        }

        /*Create a program using numbers 1 through 52 so we account for all 52 cards
        in a standard deck. Card 32 is from another deck! Break the program
        if the deck reaches 32, and print “An incorrect card was found in item 32.” */

        for (int i = 1; i <= 52; i++){ //declare the values to the variables
            if (i == 32) { // we declare that 32 is a break point for the loop
                System.out.println("An incorrect card was found in item 32.");
                break;
            } else {
                System.out.println("Card: " + i); //displays the cards in order
            }
        }








    }
}