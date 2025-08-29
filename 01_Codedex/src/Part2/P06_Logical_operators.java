package Part2;

public class P06_Logical_operators { // combine and evaluates two conditions
    public static void main(String[] args) {
        // && = and, || = or, ! = not
        //Driving program: are they safe or not
        // Write a program for the speedlimit, driving speed and schoolzone

       /* int speedLimit = 30; // value of speed limit
        int drivingSpeed = 25; // value of driving speed
        boolean schoolZone = false; // value of school zone

        if (drivingSpeed < speedLimit && schoolZone){
            System.out.println("You're a safe driver");
            // this shows we are under the speedlimit and in school zone: safe
        } else if (drivingSpeed > speedLimit || schoolZone) {
            System.out.println("Slow down maniac!");
            // shows that we are above speed limit or in a school zone
        } else {
            System.out.println("Careful driving");
            // if we are in neither
        } */

        /* One thing to remember if the variables have a different value.
        It would change the output depending on the driving speed and schoolzone
         */

        // create a machine that gives an ingredient list
        // write a boolean variable for isLatte, isIced and withMatcha

        boolean isLatte = true;
        boolean isIced = false;
        boolean withMatcha = true;

        // create the integer variables itemsOrdered and vanillaPumps
        int itemsOrdered = 1;
        int vanillaPumps = 3;

        /* First, create an if/else statement that follows the order below:

        If a customer orders an iced latte, print “espresso, milk, ice, syrup.”
        Otherwise, If a customer orders a latte with matcha, print “matcha, oat milk, ice, vanilla.”
        Otherwise, If a customer orders a latte, print “espresso, steamed milk.”
        Otherwise, print “Select a drink to get started!” */

        if (isLatte && isIced){
            System.out.println("espresso, milk, ice, syrup");
        } else if(isLatte && withMatcha){
            System.out.println("matcha, oat milk, ice, vanilla");
        } else if (isLatte){
            System.out.println("espresso, steamed milk");
        } else {
            System.out.println("Select a drink to get started");
        }

        if (itemsOrdered > 1) {
            System.out.println("Provide a cup holder");
        }

        if (vanillaPumps >= 3){
            System.out.println("charge 1$ extra");
        }

        /* So throughtout the learning you can change the values to get different results
        if you change some from the boolean, changing it from false to true and vice versa,
        it would make the program print out a different an order.

        The if statements for items and pumps could also change by a new value making
        it print some orders or chrages.
         */

    }
}