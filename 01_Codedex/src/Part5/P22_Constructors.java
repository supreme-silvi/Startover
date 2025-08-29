package Part5;

/* Let's say for every Computer object we create, every version starts at 0.0
because there's been no software update yet!

Instead of manually updating the version to 0.0 for each computer,
we can use the object's constructor method to set that value.
A constructor method sets up the initial state of an object by default. */
public class P22_Constructors {
     /* static class Computer {
         // object
         String model;
         String brand;
         int serialNumber;
         double version;

         // Constructor
         Computer() {
             version = 0.0;
         }
     }
    public class Main {
        public static void main(String[] args) {
            Computer device = new Computer();
            System.out.println(device.version); // Output: 0.0
        }
    }*/

    // The Neopet class has been created for you! 💖

    static class Neopet {
        String name;
        String species;
        String color;
        char gender;
        Boolean hasScarf;

        // Add additional attributes here 💖
        double strength;
        double defense;
        double movement;

        // Add a constructor here 💖
        Neopet() {
            strength = 0.0;
            defense = 0.0;
            movement = 0.0;
        }
    }

    public static void main(String[] args) {
        Neopet gravatia = new Neopet();

        // Add print statement here 💖
        System.out.println("S: " + gravatia.strength);
        System.out.println("D: " + gravatia.defense);
        System.out.println("M: " + gravatia.movement);
        }
}
