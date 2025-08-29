package Part1;

public class P05_if_HowTo { //Relational operators - compares values
    public static void main(String[] args) {

        //Learning about if statements - make a code that decides that you want oats
        int oats = 2; // first you have your type, variable and then your value

        // the if statement
        if (oats > 0){ // If oats is bigger than zero, you'll have oats
            System.out.println("Lets have oats!"); // this would print out true

        //if u end up not being able to make the code work it could be because
        //of the curly brackets couldn't read the code
        }

        // now we try and add an else statement to something is spicy
        // the else statement
        int spiceLevel = 1; //this variable indicates that spice level is 1
        // if the relational operator is changed to < the spice level is less than 3
        boolean isSpicy = spiceLevel < 3;
        //this variable indicates that if the spice level is if its bigger than 3:
        if (isSpicy) { // this would be because of the spicelevel is less than 3
            System.out.println("Careful it's spicy!");
        } else { // this would be because of the spicelevel is bigger than 3
            System.out.println("You no have tolerance???");
        }

        // try with temperature
        // the else if statemenet

        // the temperature is 90 and sometimes 40 make an else if its neither
        int temp = 30  ; // your temperature is to begin with 90, it can change and give new result

        if (temp < 40) { // if the temp 30 its less than 40 its cold
            System.out.println("It's below 40, might be cold");
        } else if (temp < 80) { // the temp is 50 its below 80 but greater than 40
            System.out.println("It's around 80 might be decent");
        } else { // when the temperature is above 90
            System.out.println("It's over 90 man. Remember sunscreen!");
        }










    }

}