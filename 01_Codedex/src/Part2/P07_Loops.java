package Part2;

public class P07_Loops {
    public static void main(String[] args) {
        // while loop - loop is better suited when the number of iterations is not known beforehand and is dependent on a condition being met.
        // for loop - loop is typically used when you know in advance how many times you want to repeat a block of code.
        int num = 1; // start with a value

        while (num <= 5){ // we are gonna use a while loop, it is a continues to re-run
            System.out.println(num); // the program would print the value up to 5
            num = num + 1; // runs it by num = num, and + 1 stops it and exits loop
        }

        // other option is connect variables and strings to make a string concatenation

        //String concatenation - Show the squares of numbers, while(condition)

        int i = 1;

        while (i <= 5){
            System.out.println("The squares of " + i + " is " + (i*i));
            // The calculation would be: 1*1=1, 1*2=2*2, 1*3=3*3, and so on
            i = i + 1;
        }

        //Create a loop that displays 15 lines with following format: Lets go team
        int i1 = 0; // The value will then start from 0

        while (i1 <= 15 ){ // the value will continue counting up to 15 - known as an iterator
            System.out.println("Lets go titans"); // the text will be displayed 15 times
            i1 = i1 + 1; //
        }

        /*
        int i = iterator - do something
        while (condition){ - update the i iterator variable
         */

        /*New loop: for-loop - perfect for when you know how many times you want repeat something
        - Limiting password attempts to 3 tries
        - Counting up and down
        - Generating multiple rows in a table for a web page
        - Repeating an animation frame a fixed number of times

        for = (let i = initialValue; condition; updateIterator){

        }
        */
        int num1 = 1;

        for (int a = 0; a < 3; a++){
            // int a = 0 - declare iterator and make it start at 0
            // a < 3 - condtion statement is tested; true = code block, otherwise = exits the loop
            System.out.println("This iterator is:  " + num1);
            num1++; // increment by 1
        }

        for(int b = 0; b < 50; b++){
            System.out.println("I will be great at programming!");
            // This would only write the string text 50 times
            // by starting from 0 to 50
        }


    }
}
