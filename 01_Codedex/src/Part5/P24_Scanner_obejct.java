package Part5;// the Scanner, a way for our programs to read user input
import java.util.Scanner;

public class P24_Scanner_obejct  {
        /* public static void main(String[] args) {

            Scanner scanner = new Scanner(System.in);

            System.out.print("What is your height in inches?");
            int height = scanner.nextInt();

            if (height < 52) {
                System.out.println("Sorry, it's too unsafe to ride 🥲");
            }
        } */

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a sentence: ");
        String sentence = scanner.nextLine();

        String[] words = sentence.trim().split("\\s+");
        // Regex, or regular expressions, are sequences of characters that create a search pattern!
        // In our case, \\s+ matches one or more whitespace characters in a row.

        int wordCount = words.length;

        // Display the result
        System.out.println("This sentence has " + wordCount + " words!");
    }

}
