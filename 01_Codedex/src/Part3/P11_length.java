package Part3;

// length; the number of elements within - length can return the lenth of th array
public class P11_length {
    public static void main(String[] args) {
        /* String[] a24Films = {"Heretic", "I saw the TV Glow", "Talk to Me", "Lady Bird", "Past Lives", "Midsommar", "Aftersun", "Green Room", "Uncut Gems", "Everything Everywhere All at Once"};

        System.out.println(a24Films.length); //The output would be 10

        /*by using arrays name followed by .lenght it can access the number of elements
        in the array and use that value in expressions or loops throughout the code.*/

        /*//Here's an example with for loop
        for (int i = 0; i < a24Films.length; i++) {
            // Access the arraylist for a24Films
            System.out.println(a24Films[i]);

            /*arrays to access data using the i iterator.
            Using index i, we can use the length of the array to reach all
            elements inside it, from index 0 to array.length
             */



        int[] keys = {2348, 2345823, 654, 30458, 5049, 589458, 3248238, 2374, 4234, 87756, 45654, 4654, 4566, 465465, 908, 798, 678, 67856785, 100, 234852, 23485, 456654, 543, 324534, 45678, 354, 345423, 23423, 5685, 98567, 23465, 6987, 456, 456, 798};

        /*You must find the 🔑 golden key, number 100.

        Iterate through the keys array, and if you find the golden key in the array,
        print “You found the golden key!”. Otherwise, end the program.  */


        for (int a = 0; a < keys.length; a++) {
            // the iterator a starts from 0 and moves throught the keys arraylist
            if (keys[a] == 100) { // the if statement searches for index a as 100
                System.out.println("You found the golden key");
            }


        }
    }
}
