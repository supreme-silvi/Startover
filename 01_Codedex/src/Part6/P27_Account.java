/* Access modifiers control who can access what method, variable, or class.

Here's a quick breakdown:

public: Methods/variables/classes accessible by any class
private: Methods/variables/classes accessible only inside the same class
protected: Methods/variables/classes visible only to classes in the same package
No modifier: Methods/variables only accessible in the same package
The general standard for a simple Java program has public classes with private variables and public methods.

 */
package Part6;

// We first create a public class Account where we add private variables.
public class P27_Account {

    // --- Private fields ---
    private String residentName;  // Player's name
    private String islandName;    // Island name
    private int bellsBalance;     // Stored in Bells — AC's currency

    //We then set private variables inside our public constructor so we can access them in our Main class.
    // --- Constructor ---
    public P27_Account(String residentName, String islandName, int bellsBalance) {
        this.residentName = residentName;
        this.islandName = islandName;
        this.bellsBalance = bellsBalance;
    }

    //Then, we can create public methods to use in our Main class to use whenever we need to!
    // --- Public methods ---
    public void depositBells(int amount) {
        if (amount > 0) {
            bellsBalance += amount;
            System.out.println(residentName + " deposited " + amount + " Bells!");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }
}
