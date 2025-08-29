package Part4;/* In this chapter, we learned:

What methods are (all methods are functions but not all functions are methods)
How to create methods and why we use them
The anatomy of a method
What static and void mean
How to return values from a method
How to perform method overloading
How to call a function */

public class P19_earthMoon {
   /* Create a public static void method in the Hello World class called earthMoonWeight().
   This method will take in three parameters:

    String name(your name)
    int weight(on earth)
    String unit (either kg or lbs)
    Inside this method, you will calculate your weight on Earth's moon.
    Keep in mind that the calculated weight on the moon will be a double. The formula for this is:


    Note: The formula actually won't take into account the system of measurement (lbs or kg)
    because the ratio for weight is the same.

    This method should print out a message like this:

    Hi Max! Your weight on Earth is 30lbs and your weight on the moon would be about 4.533lbs.

    In the main method, call earthMoonWeight() using any weight value you like.

    Press run when you're done!*/
    public static double earthMoonWeight(String name, int weight, String unit){

        double moonWeight = weight * (1.62 / 9.81);
        return moonWeight;
    }

    public static void main(String[] args) {

        String name = " Silvia ";
        int earthWeight = 60;
        String unit = " lbs ";

        double moonWeight = earthMoonWeight(name, earthWeight, unit);

        System.out.println("this is gives the result only: " + earthMoonWeight("Silvia", 60, "kgs" ));


        System.out.println("Hi " + name + "! Your weight on Earth is " + earthWeight + unit +
                " and your weight on the moon would be about " + moonWeight + unit + ".");
    }



}





