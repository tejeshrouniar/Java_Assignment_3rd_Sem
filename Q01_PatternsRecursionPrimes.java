/*
 * Question 1:
 * Write Java programs to demonstrate:
 * (1) printing patterns using nested loops,
 * (2) finding factorial using recursion,
 * (3) checking prime numbers in a range,
 * (4) reversing a string without using built-in methods in methods.
 */

public class Q01_PatternsRecursionPrimes {

    // (1) Printing patterns using nested loops
    public static void printPatterns() {
        int rows = 5;

        // Right-angled triangle pattern
        System.out.println("Pattern 1: Right-angled triangle (*)");
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        System.out.println();

        // Pyramid pattern
        System.out.println("Pattern 2: Pyramid (*)");
        for (int i = 1; i <= rows; i++) {
            // Print leading spaces
            for (int j = i; j < rows; j++) {
                System.out.print("  ");
            }
            // Print stars
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        System.out.println();

        // Number pattern using nested loops
        System.out.println("Pattern 3: Number triangle");
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    // (2) Finding factorial using recursion
    public static long factorialRecursive(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Factorial is not defined for negative numbers.");
        }
        if (n == 0 || n == 1) {
            return 1; // base case
        }
        return n * factorialRecursive(n - 1); // recursive case
    }

    // Helper to check if a number is prime
    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        if (n <= 3) {
            return true;
        }
        if (n % 2 == 0 || n % 3 == 0) {
            return false;
        }
        for (int i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }

    // (3) Checking prime numbers in a range
    public static void printPrimesInRange(int start, int end) {
        System.out.println("\nPrime numbers between " + start + " and " + end + ":");
        boolean found = false;
        for (int num = start; num <= end; num++) {
            if (isPrime(num)) {
                System.out.print(num + " ");
                found = true;
            }
        }
        if (!found) {
            System.out.println("None");
        }
        System.out.println();
    }

    // (4) Reversing a string without using built-in methods
    public static String reverseString(String str) {
        if (str == null) {
            return null;
        }
        char[] chars = str.toCharArray();
        StringBuilder reversed = new StringBuilder();
        for (int i = chars.length - 1; i >= 0; i--) {
            reversed.append(chars[i]);
        }
        return reversed.toString();
    }

    public static void main(String[] args) {
        // Demonstrate (1) patterns
        printPatterns();

        // Demonstrate (2) factorial using recursion
        System.out.println("Factorial (recursion) of 5 = " + factorialRecursive(5));
        System.out.println("Factorial (recursion) of 7 = " + factorialRecursive(7));
        System.out.println();

        // Demonstrate (3) prime numbers in range
        printPrimesInRange(10, 50);

        // Demonstrate (4) reverse string without built-in reverse()
        String original = "OpenCode";
        String reversed = reverseString(original);
        System.out.println("Original:   " + original);
        System.out.println("Reversed:   " + reversed);
    }
}
