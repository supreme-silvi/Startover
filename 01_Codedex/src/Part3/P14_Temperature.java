package Part3;

public class P14_Temperature {
    // This is a block of code

    /*int temperature = 32; // a data variable for temperature
    if (temperature <= 32) { //if statement to indicate that if temperature is less or equal to 32
        System.out.println("It's freezing!"); // if under or is 32 the system would print text
    } else { // else statement to return if the temperature is above 33
        System.out.println("It's not that bad out here!"); // text to display

   Remember the static methods we learned in arrays, such as .sort() and .equals?
   Those are written by other developers. This time, we are making our own!*/


    //This is method we have created:

        /* public static void isFreezing(int temp) { //isFreezing is a method we created
            if (temp <= 32) { // the method involves the if statement for temperature
                System.out.println("It's freezing!");  // same as the block code above
            } else {
                System.out.println("It's not that bad out here!");
            }
        }

    // the method we have created being used in the main method
        public static void main(String[] args) { // It calls for the method we made
            isFreezing(32);  // Output: It's freezing!
            isFreezing(50);  // Output: It's not that bad out here!
            isFreezing(-10); // Output: It's freezing!
        }*/

        public static boolean isEven(int a) { // isEven is a method we have created
                return a % 2 == 0; // It returns
            }
            public static void main(String[] args) { // the main method using out method we created
                System.out.println("The result is: " + isEven(8));
                System.out.println("The result is: " + isEven(10));
                System.out.println("The result is: " + isEven(7));
            }
}
// To use the method we have created; it often has to be in a package to involve the created methods to the main method