//ILLIYA YUSUF ILLIYA
//CIS/CSC/24/074
//TASK 2.6

/**
 * A simple class to demonstrate swapping two integers in Java.
 */

public class Swap {
    public static void main(String[] args) {
        int a = 30;
        int b = 49;

        System.out.println("Before: a = " + a + ", b = " + b);

        int temp = a;   // save a
        a = b;          // a ← b
        b = temp;       // b ← old a

        System.out.println("After:  a = " + a + ", b = " + b);
    }
}