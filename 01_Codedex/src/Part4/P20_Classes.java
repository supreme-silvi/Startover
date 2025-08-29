package Part4;/*A class allows you to model a real-world entity inside a program,
 and is the blueprint to create objects, which are called instances of the class.

One Student class - can create a bunch of Student objects. 👩🏼‍💻👨🏻‍💻👩🏽‍💻👩‍💻🧑🏾‍💻
One Car class - can create a bunch of Car objects. 🚗🚙🚕🚓
One Flower class - can create a bunch of Flower objects. 🌷🌻🪻🌹

Syntax for class :

class Name {
   Attributes inside
}*/

public class P20_Classes {

    /* class Student { -- Syntax for class
        // all of these are known as attributes
        String firstName;
        String lastName;
        int studentId;
        double gpa;
    }

    public static void main(String[] args) {
            Student percy = new Student(); -- syntax for creating objects

            percy.firstName = "Percy";
            percy.lastName = "Jackson";
            percy.studentId = 3400032456;
            percy.gpa = 2.29;
        } */

/*Get started by creating a class called Neopet in the Main.java file above the Main class.
Create the following instance variables inside the class:

name of the type String
species of the type String
color of the type String
gender of the type char
hasScarf of the type boolean */

    static class Neopet{ // this creates a class
        String name;
        String species;
        String color;
        char gender;
        boolean hasScarf;
    }

    public static void main(String[] args) { //this calls the classes in the code
        Neopet gravatia = new Neopet(); // Neopet is the class - gravatia is the variable

        //the class and variable are initialized
        gravatia.name = "Gravatia";
        gravatia.species = "Eyrie";
        gravatia.color = "blue";
        gravatia.gender = 'F';
        gravatia.hasScarf = false;

        // Print the attributes of the Neopet 💖
        System.out.println("Name: " + gravatia.name);
        System.out.println("Species: " + gravatia.species);
        System.out.println("Color: " + gravatia.color);
        System.out.println("Gender: " + gravatia.gender);
        System.out.println("Does " + gravatia.name + " have a scarf? " + gravatia.hasScarf);
    }
}
