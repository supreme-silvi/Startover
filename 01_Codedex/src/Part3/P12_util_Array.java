package Part3;/* java.util.Arrays utility class; a toolbox that transforms arrays
and makes it easier to accomplish certain task using tools static method
Known as ready-made tools (methods)  */

import java.util.Arrays;

// .sort() - takes its array and sorts its elements; smallest or largest number or alphabetically
public class P12_util_Array {
    public static void main(String[] args) {

        int[] numbers = {4, 2, 7, 1};
        Arrays.sort(numbers); // [1, 2, 4, 7]

        String[] names = {"Cait", "Memo", "Andy"};
        Arrays.sort(names); // ["Andy", "Cait", "Memo"];


        // .equals() - method that allows to check if two elements contain the
        // same elements; returns in boolean to true or false
        int[] a = {1, 2, 3};
        int[] b = {1, 2, 3};
        int[] c = {3, 2, 1};

        System.out.println(Arrays.equals(a, b));  // Output: true
        System.out.println(Arrays.equals(a, c));  // Output: false

        int[] playlistA = {
                3094234, 12323, 90990, 373737, 128732, 4388934, 2343947, 6548234, 234823, 4568,
                2345234, 234234, 678768, 6456, 787, 46456, 678567, 354345, 23423, 645745, 23423,
                2435423, 786768, 678786
        };

        int[] playlistB = {
                234823, 678786, 354345, 3094234, 6456, 678567, 23423, 786768,
                46456, 128732, 6548234, 234234, 4568, 4388934, 23423, 12323,
                2343947, 2435423, 645745, 678768, 2345234, 90990, 373737, 787
        };

        /* To find out if these two playlists are the same, we can use the .sort()
        method on both arrays and the .equals() method to see if both sorted arrays are the same.
        Print "This is the same playlist!" if they are the same. Otherwise, print
        "No match was found." (These playlists should match!). */

        Arrays.sort(playlistA);
        Arrays.sort(playlistB);

        // This is a way to check if both of the playlist are the same
        if (Arrays.equals(playlistA, playlistB)) {
            System.out.println("This playlist is the same!");
        } else {
            System.out.println("No match was found");
        }

        // You could also say this:
        /* boolean isTheSame = Arrays.equals(playlistA, playlistB);
        if (isTheSame) {
            System.out.println("This is the same playlist!");
        } else {
            System.out.println("No match found.");
        } */


    }
}
