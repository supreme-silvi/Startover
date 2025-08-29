package Part1;

public class P02_Data_Types_HowTo {
    public static void main(String[] args) {
        // int is mainly used for whole numbers - Place boxes in each rooms
        // Rooms: Living room, bedroom and bathroom - Boxes: 6, 8, and 12

        // place the values in different variables
        int livingRoom = 12;
        int bedroom = 19;
        int bathroom = 20;

        //display how many boxes are in each room
        System.out.println(livingRoom);
        System.out.println(bedroom);
        System.out.println(bathroom);

        //since its without quotation marks, it will display the boxes amount

        // Data types explained:

        //integer - only used for whole numbers
        int thomas = 1;
        int silvia = 1;

        //double - only used for decimal numbers
        double pi = 3.14;
        double vision = 3.75;

        //boolean - only used for true or false statements
        boolean thomasHasHair = true;
        boolean thomasIsSingle = false;

        //char - only used to get a single letter
        char theFirstLetter = 'a';
        char thomasFirstLetter = 't';


        //String - a reference type - it stores reference to a memory address in the data
        String artist = "Sabrina Carpenter";
        String playlist = "If I was a DJ this would be my set";

        //Create an identification for Thomas
        String name = "Thomas";
        String city = "Aarhus";
        char gender = 'M';
        int age = 25;
        boolean organDonor = false;

        System.out.println("***************");
        System.out.println("Name: " + name);
        System.out.println("City: " + city);
        System.out.println(gender);
        System.out.println(age);
        System.out.println(organDonor);
        System.out.println("****************");




    }
}
