package Part4;/*
public class HelloWorld {
	 public static void main(String[] args) {
		 // Some code here
	 }
}
Static methods are methods that belong to their class;
main method belongs to the HelloWord class

Another static method: Arrays.sort
int[] numbers = {5, 3, 8, 1};
Arrays.sort(numbers); // Uses the static method Arrays.sort()

A method overload:
public static int add(int a, int b) {...} // add(2, 2) Output: 4
public  static int add(int e, int f, int g) {...} // add(2, 4, 6) Output: 12
public static double add(double a, double b) {...} // add(2.5, 2.5) Output: 5

// This won't work!
public static double add(int a, int b) {...} // We already have an add(int a, int b) method
 */

public class P16_static {
/* We're going to practice how to correctly overload methods using a method called multiply().

The multiply() method has already been written for you in the editor, with an int return type and an int array parameter.

public static int multiply(int[] channelCodes) {}

You'll need to create the following:

a multiply() method with 3 int parameters that multiplies the 3 numbers together
a multiply() method with 2 double parameters that multiplies the 2 numbers together
Once you're done, press run to test your methods with the pre-provided values! 💫
 */

    // This method multiplies the channel codes and returns the result 📺
    public static int multiply(int[] channelCodes) {
        //creates a method that has an array int for the variable channelCodes
        int result = 1;
        // this is the starting value
        for (int i = 0; i < channelCodes.length; i++) {
            // a for loop that iterates over each element; repeat a process
            result *= channelCodes[i];
            // This multiplies the current value of result by the ith element in the array; the concept of indexing in arrays.
            // The *= operator is a shorthand form of result = result * channelCodes[i].
        }
        return result; //returns the new result in the consol
        }
        // Create first method here 💖
        public static int multiply(int a, int b, int c){
        //Method that is created with a data type int and variables a and b
            return a * b * c; // a return that creates the result of the multiplication of the three values
        }


        // Create second method here 💖
        public static double multiply(double a, double b){
        //Method that is created with a data type double and variables a and b
            return a * b; // a return that creates the result of the multiplication of two decimal values

        }

        public static void main(String[] args) {
            System.out.println("The result is " + multiply(new int[] { 1, 2, 3, 4, 5 }));
            // a method that calls for an array type method
            System.out.println("The result is " + multiply(13, 8, 7));
            // a method that calls for an int type method
            System.out.println("The result is " + multiply(7, 9, 6));

            System.out.println("The result is " + multiply(233.9, 0.09));
            // a method that calls for a double type method
            System.out.println("The result is " + multiply(0.1, 0.1));
        }
    }