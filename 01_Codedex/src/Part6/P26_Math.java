/* This is another revisit to the basics, but this time,
we'll be using the Math class to use mathematical operations in our programs at lightning speed. ⚡️

To use the math class, you do not need an import statement,
since it is already a part of the java.lang package, which also includes String! */

package Part6;

public class P26_Math {
    /* public static void main(String[] args) {

        double result = Math.sqrt(25);
        int maxNum = Math.max(8, 15);
        int minNum = Math.min(8, 15);

        System.out.println("Square root: " + result);   // 5.0
        System.out.println("Max ✈️: " + maxNum);         // 15
        System.out.println("Min 🚀: " + minNum);        // 8
    }

        Math.abs(x)	    Absolute value
        Math.pow(a, b)	Raises a to the power of b
        Math.round(x)	Rounds to the nearest whole number
        Math.random()	Returns a double between 0.0 (inclusive) and 1.0 (exclusive) */
    public static int launchCalculater(double speed, double time){
        double distance = speed * time;
        int roundedDistance = (int) Math.round(distance);
        System.out.println("Rounded distance: " + roundedDistance + " meters");
        return roundedDistance;
    }

    public static void main(String[] args) {
        // Example values for speed and time
        launchCalculater(2500.5, 7.5);

    }
}
