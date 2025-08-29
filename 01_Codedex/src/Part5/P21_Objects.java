package Part5;

public class P21_Objects {

    /* An object is an "instance" of a class.
    A class is simply a template to create objects, which are individual copies of the class with actual values.


    //In the last exercise, we created a class to model students:
    static class Student {
        String firstName;
        String lastName;
        int studentId;
        double gpa;
    }

    public static void main(String[] args) {
        Student percy = new Student(); // syntax for creating objects

        percy.firstName = "Percy";
        percy.lastName = "Jackson";
        percy.studentId = 340032456;
        percy.gpa = 2.29;
    } */

    static class Neopet_object { // this creates a class
        String name;
        String species;
        String color;
        char gender;
        boolean hasScarf;
    }

    public static void main(String[] args) { //this calls the classes in the code
        //Create a new Neopet object called gravatia in the main() function.
        Neopet_object gravatia = new Neopet_object(); // Neopet is the class - gravatia is the variable

        //the class and variable are initialized - the first neopet
        gravatia.name = "Gravatia";
        gravatia.species = "Eyrie";
        gravatia.color = "blue";
        gravatia.gender = 'F';
        gravatia.hasScarf = false;


        System.out.println("Name: " + gravatia.name);
        System.out.println("Species: " + gravatia.species);
        System.out.println("Color: " + gravatia.color);
        System.out.println("Gender: " + gravatia.gender);
        System.out.println("Does " + gravatia.name + " have a scarf? " + gravatia.hasScarf);

        System.out.println("//-----------------------------------------------------------");

        Neopet_object ralph = new Neopet_object();

        ralph.name = "Ralph";
        ralph.species = "Parrot";
        ralph.color = "blue & yellow";
        ralph.gender ='M';
        ralph.hasScarf = true;

        System.out.println("Name: " + ralph.name);
        System.out.println("Species: " + ralph.species);
        System.out.println("Color: " + ralph.color);
        System.out.println("Gender: " + ralph.gender);
        System.out.println("Does " + ralph.name + " have a scarf? " + ralph.hasScarf);

    }
}
