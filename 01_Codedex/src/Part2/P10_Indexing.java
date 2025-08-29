package Part2;

public class P10_Indexing {
    public static void main(String[] args) {
        //Indexing; Chosing the position of the index from the arraylist
        /* String[] continents = {"Asia", "Africa", "North America", "South America", "Australia", "Europe", "Antarctica"};
        // Total Length: 7; array intinialized can't change but the elements themselves can

        //Accessing; [] and the name of array is how to access the array
        //To access a specific index position; the brackets and index is used
        System.out.println(continents[2]);
        System.out.println(continents[3]);
        System.out.println(continents[4]);
        System.out.println(continents[9]); // There's no index 9!
        // index position always start from 0 */


        //Updating; means to reassign the value of specified index in the elements
        String[] champions = {"Jinx", "Vi", "Caitlyn", "Ekko", "Jayce", "Viktor", "Heimerdinger"};
        //The og arraylist without powder

        champions[0] = "Powder"; // Changing index 0; from Jinx to Powder instead

        System.out.println(champions[0]); // Displays updated index 0 to Powder

        //An empty array; add a new element to an array - possible by assigning a value to an index that doesn't exist yet
        int[] emptyArray = new int[5]; // Creates an empty string array with 5 elements

        emptyArray[0] = 100; // Changes index 0 with an element; 100
        emptyArray[1] = 200; // changes index 1 with an element; 200

        System.out.println(emptyArray[0]); // 100
        System.out.println(emptyArray[1]); // 200

        /*Create a string array called sodaDrinks and add all of your
        favorite carbonated drinks ranked, starting with your favorite one at index 0.
        Attempt to access the third, fourth, and seventh index of your array.*/

        String [] sodaDrinks = {"Cola", "Kondi", "Sprite", "Dr Pepper", "7up", "Fanta"};
        // The are 6 in total

        System.out.println(sodaDrinks[3]);
        System.out.println(sodaDrinks[4]);

        sodaDrinks = new String[7]; // You have to have an extra element, since it starts from index 0
        // This would it make it possible to change the index 6 because we have created an array with 7 index

        sodaDrinks [6] = "Hindbærbrus"; // This won't be possible if its a 7
        System.out.println(sodaDrinks[6]);



    }
}
