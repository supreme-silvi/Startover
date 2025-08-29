package Part3;/* What we've learned:
How to declare and initialize arrays in any data type: int[] arrayName = {}
Accessing an array's elements using its index, starting at 0
The .length array property
What static methods are like .sort() and .equals()
How to use methods to check equality with sorted arrays */


import java.util.Arrays;

public class P13_Clue {

    // password.txt
    /* ASDFDFA
    34958234985234820934
    6243082304920394
    ASDFAFMMMMMMMMM99999999
    12212112
    23094230482 */
    /* Create a string array
    with the six strings in the text file (even if there are numbers!)

    Sort the array using the .sort().

    Add only the first three elements to a completely new string array
    called sortedPasswords, and use them to form a secret passphrase
    by concatenating them together by iterating through the new array!

    Concatenate the elements into a single string called a passphrase,
    and print out the result. (This will be your email password!) */
    public static void main(String[] args) {
        // To make it readable for the compiler; the numbers can become text by adding "" to make it possible to code
        String[] password = {"ASDFDFA", "34958234985234820934", "6243082304920394", "ASDFAFMMMMMMMMM99999999", "12212112", "23094230482"};

        Arrays.sort(password); // sorts the array to beginning with numbers


        // This is the codedex way - not clear what happens
        String[] sortedPasswords = new String[3]; // new string starts from count 1, 2, 3.

        for (int i = 0; i < 3; i++) { // Using a for loop to check if the passwords are sorted
            sortedPasswords[i] = password[i];
            System.out.println(sortedPasswords[i]); // prints out the new sort of passwords with a limit to 3
        }
        // This would only sort the arrayList to read the concatenated try method 1

        // Method 1: Concatenate the first three sorted passwords; Method 1 specifically concatenates only the first three sorted passwords.
        String passphrase = sortedPasswords[0] + sortedPasswords[1] + sortedPasswords[2];
        //We create a string type to the variable passphrase with each index from sorted password
        // between index 0-2 to get the 3 elements we want displayed
        System.out.println("Your password is: "+ passphrase);
        // this only gives you the 3 elements combines


        // Method 2: Concatenate the first three sorted passwords; Method 2 concatenates all elements in the array, regardless of the number.
        String combinedElements = ""; // This is an empty arraylist

        for (int i = 0; i < sortedPasswords.length; i++) {
            // this takes the arraylist sortedPassword that has elements of 3 to create a list, up to index 3
            combinedElements = combinedElements + sortedPasswords[i];
            //This takes the empty array combinedElements and adds the 3 elements of the 3 sortedPassword
            System.out.println("Your password is: " + combinedElements);
            //This would print each index but also the combined string arraylist
        }
    }
}



