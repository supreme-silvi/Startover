package Part1;

public class P03_Operators_HowTo {
    public static void main(String[] args) {
        int result = 0;

        result = 8 + 2;     // result is now 10
        result = 8 - 2;     // result is now 6
        result = 8 * 2;     // result is now 16
        result = 8 / 2;     // result is now 4
        result = 8 % 2;     // result is now 0


        System.out.println(result); // 0 - it will always and display the last math problem from the list

        // there is a sale on swords with: 30% from the original price: 400 - see how much you save
        double originalPrice = 400.0;
        double discount = 30.0;

        //Find the new price:
        double finalPrice = originalPrice - (originalPrice * (discount/100));

        System.out.println(finalPrice);

        // First you find the data type to the variable name and include the value
        // After you find out how to calculate

        /* Recap on what you've learned
        Creating variables - type variable = value
        Data types: int, double, boolean, char, and string
        using operators (+, -, *, /, %) to write and solve math expressions
        Adding user input to a java program using the scanner util




         */


    }
}
