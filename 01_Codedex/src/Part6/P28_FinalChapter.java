/* Here's a recap of what we learned in this chapter!

The java.util utility class that includes Scanner helps us add more functionality to our code
Random can generate random whole numbers using Random rand = new Random()
The Math class provides a collection of static methods for performing common mathematical operations
Access modifiers like private and public help keep code safe when accessing methods and variables
Now it's time to bring it all together one last time!

 */
package Part6;

import java.util.Random;
import java.util.Scanner;

public class P28_FinalChapter {

    // $1USD = .44 Rupees (The Legend of Zelda)
    // $1USD = 54.87 Gil (Final Fantasy)
    // $1USD = 2.23 Golden Coins (Super Mario)

    /*Create a program where the user inputs an amount in USD, and it will convert that amount
    for all three in-game currencies.

    Here's the catch: we need to account for the inflation/deflation of each coin!
    Each coin lives in its own universe, so they each may be affected by inflation or deflation.

    Use the Random class to calculate both a -3% deflation and a 5% inflation rate on each coin.

    You'll want to use this formula with min being -0.03 and max being 0.05 */

    public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);
    Random random = new Random();

    double usdToRupees = 0.44;
    double usdToGil = 54.87;
    double usdToCoins = 2.23;

    double min = -0.03;
    double max = 0.05;

        System.out.println("What's your $USD balance?");
        System.out.print(">> ");
    double usdAmount = scanner.nextDouble();

    double inflationRupees = min + (max - min) * random.nextDouble();
    double inflationGil = min + (max - min) * random.nextDouble();
    double inflationCoins = min + (max - min) * random.nextDouble();

    double adjustedRupees = usdAmount * usdToRupees * (1 + inflationRupees);
    double adjustedGil = usdAmount * usdToGil * (1 + inflationGil);
    double adjustedCoins = usdAmount * usdToCoins * (1 + inflationCoins);

        System.out.println("Your rates today are:");
        System.out.println("- - - - - - - - - - - - -");
        System.out.println("Rupees: " + adjustedRupees + " (Rate change: " + inflationRupees + ")");
        System.out.println("Gil: " + adjustedGil + " (Rate change: " + inflationGil + ")");
        System.out.println("Golden Coins: " + adjustedCoins + " (Rate change: " + inflationCoins + ")");
}
}
