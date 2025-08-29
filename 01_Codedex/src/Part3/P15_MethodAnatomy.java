package Part3;

public class P15_MethodAnatomy {
    /* Keywords:
public; access modifier - determines who can use the method
static; allows you to call a method without the need of an object
return; tells the program what to output when it computes/compiles

int addNumbers(int a, int b)
int; is the return type - means when the method performs the addition, it will return the sum type in int
addNumbers; is the name of the function - it is used later to call the method that we created and use it in the main method
int a, int b; two numbers the method will add
(); parameters go inside the parentheses after the method name
35 // int a = 10, int b = 25 - creates the values on the ints to their own variables
 */
    /*public static int addNumbers(int a, int b) { //simple method that adds two int variables

        int sum = a + b;   // Add the two numbers
        return sum;        // Send back the result
    }
    public static int subNumbers(int a, int b) {} // a and b are int parameters
    public static boolean areEqual (double a, double b) {} // a and b are double parameters
    public static int[] weather(int a, int b, int c) {} // a, b, and c are int parameters

    /* Create a public static method called isEqual222 that has three int parameters, and returns a boolean value.
    This method will add all three values, and check if the number is 222.

    If the number is 222, return true! Otherwise, return false.

    Once you are ready to test it, press the Run button! The method has been called for you.
     */

    // We start by creating out simple method; the int variables can have any input in value
    public static boolean  isEqual222 (int a, int b, int c){

        // we create our expression; it calculates and creates a sum
        int sum = a + b + c;

        // since it's a boolean type; this is also our way of return value
        if (sum == 222) { // our if statement saying, if our sum is equal to 222:
            return true; // return it as true
        } else { // else statement for when the sum isn't 222
            return false; // returns sum as false
        }
    }


    public static void main(String[] args) { // our main method

            // We can now create any value input that is gonna call for our simple method
            System.out.println("The first method is " + isEqual222(47, 85, 90));
            System.out.println("The second method is " + isEqual222(90, 10, 47));
            System.out.println("The third method is " + isEqual222(30, 80, 82));

            // Any statement would go through the boolean type and check if the sum is true or false

            System.out.println("This is your input on the method that. It's sum is: " + isEqual222(88,55,66));
    }       //Any time you have to call for the simple method in the display, you have to include the methods variable

}

