package Part5;/* A constructor can also take parameters to initialize an object more quickly!
Like with normal constructor methods, the name of the constructor has the same name as the class,
but with additional parameters! */

public class P23_Parameterized_Constructors {
    static class Computer {
        String model;
        String brand;
        int serialNumber;
        double version;

        //To assign the instance variables to parameters, we'll use the .this keyword inside our constructor method:
        // Constructor (with parameters)
        Computer(String model, String brand, int serialNumber) {
            this.model = model;
            this.brand = brand;
            this.serialNumber = serialNumber;
            // Keeping the default version to 0.0
            version = 0.0;

            //When a constructor or method has parameters with the same name as its instance variables,
            // .this helps distinguish them, and assigns the parameters values to their corresponding instance variables.
        }



    }

    static class Product {
        // Attributs
        String name;
        double price;

        // Constructor
        Product(String name, double price){
            this.name = name;
            this.price = price;
        }

    }

    static class Order {
        String orderName;
        String drinkName;
        double price;
        Boolean isHot;
        char size;
        Boolean toGo;

        public Order(String orderName, String drinkName, double price, Boolean isHot, char size, Boolean toGo) {
            this.orderName = orderName;
            this.drinkName = drinkName;
            this.price = price;
            this.isHot = isHot;
            this.size = size;
            this.toGo = toGo;
        }
    }
    public static void main(String[] args) {
        // object syntax: Object variable = new object;
        Computer p1 = new Computer("Pro", "Apple", 5584838);
        Computer p2 = new Computer("Air", "Apple", 5584839);

        Product fit1 = new Product("T-shirt", 44.99);
        Product fit2 = new Product("Jeans", 69.99);

        System.out.println(fit1.name + " " + fit1.price);
        System.out.println(fit2.name + " " + fit2.price);

        System.out.println("//----------------------------------------------------------");

        System.out.println("Good Coffee, Great Coffee - Orders ready: ");
        // Order object:
        Order order1 = new Order("Elliot", "Iced Matcha latte", 6.99, false,'L', false);
        Order order2 = new Order("Kate", "Espresso", 4.99, true,'M', true);
        Order order3 = new Order("Allison", "Iced Mocha Latte", 7.99, true,'L', false);

        // print statements:
        System.out.println("Order for " + order1.orderName + ": " + order1.drinkName + " size: " +
                order1.size + " iced? " + order1.isHot);

        System.out.println("Order for " + order2.orderName + ": " + order2.drinkName + " size: " +
                order2.size + " iced? " + order2.isHot);

        System.out.println("Order for " + order3.orderName + ": " + order3.drinkName + " size: " +
                order3.size + " iced? " + order3.isHot);
    }
}
