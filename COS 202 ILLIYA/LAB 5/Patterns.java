//ILLIYA YUSUF ILLIYA
//CIS/CSC/24/074
//TASK 5.5

/*
 * Patterns.java
 * 
 * This program prints different patterns.
 */

public class Patterns {
    public static void main(String[] args) {
        int n = 4;

        System.out.println("Inverted triangle:");
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= row; col++) System.out.print("*");
            System.out.println();
        }

        System.out.println("\nRight triangle:");
        for (int row = n; row >= 1; row--) {
            for (int col = 1; col <= row; col++) System.out.print("*");
            System.out.println();
        }

        System.out.println("\nNumber pyramid:");
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= row; col++) System.out.print(col);
            System.out.println();
        }
    }
}