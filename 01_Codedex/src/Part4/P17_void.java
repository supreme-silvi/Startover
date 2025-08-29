package Part4;/*public static void isFreezing(int temp) {
        if (temp <= 32) {
            System.out.println("It's freezing!");
        } else {
            System.out.println("It's not that bad out here!");
        }
}
The void keyword is present, and you'll notice we do not have a return type.
void lets us define our function to complete a task without having to return a value
Void functions performs actions without a returning value.

return function we change the return type to match the output type.
*/

public class P17_void {
    // Method that returns a boolean value
    public static boolean isValidNumber(String phoneNum) {
        // a created a simple method that returns the num length
        return phoneNum.length() == 10;
        // when method is used the length returns the value
    }

    /*public static void main(String[] args) {
        String phone = "1234567890";
        // a string type line with the value

        if (isValidNumber(phone)) {
            // if statemet to call the simple method and use the string type
            System.out.println(phone + " is a valid number!");
            // if the phone has 10 numbers it is a valid number
        } else {
            System.out.println(phone + " is not valid.");
            // else statement, if the number isn't 10 numbers
        }
    }*/

    /*Create a public static void method called returnBin() that takes in a String array.
    This will be a function that outputs a print statement of all the elements
    in the array in the following format:

    Items to Return
    —--------------
    1. Clothes
    2. Shoes
    3. Laptop

    You'll use string concatenation and a for loop for this exercise. The method is called for you.

    Good luck! 👏 */

    //public = visable, static = belong to the class, void = define function without a return
    public static void returnBin(String[] items){
        // a method we created for returnBin with an array of strings (items)

        System.out.println("Items to Return"); // title that's displayed
        System.out.println("---------------"); // line created to display

        for(int i = 0; i < items.length; i++) {
            // a for loop iterates (checks through) using the loop variable i as an index
            System.out.println((i + 1) + ". " + items[i]);
            // i + 1; prints the index starting from 1
            // items[i]; is the array elements starting from indexing at 1
        }

    }


    public static void main(String[] args) { // our main method
        String[] myItems = {"Apple Watch", "Size 9 Shoes", "Wallet", "Suitcase", "Laptop"};
        // an array of string (myItems) including the elements
        returnBin(myItems);
        //The returnBin method is called, passing myItems as its argument. This triggers the printing of the list of items.
    }


}
