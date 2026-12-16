/*
 * Question 6:
 * Write programs to demonstrate:
 * (1) String operations — palindrome check, word count, character frequency;
 * (2) compare String, StringBuffer, and StringBuilder performance.
 */

public class Q06_StringOperations {

    // (1a) Palindrome check (case-insensitive, ignores spaces)
    public static boolean isPalindrome(String str) {
        if (str == null) {
            return false;
        }
        String cleaned = str.replaceAll("\\s+", "").toLowerCase();
        int left = 0;
        int right = cleaned.length() - 1;
        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    // (1b) Word count
    public static int wordCount(String str) {
        if (str == null || str.trim().isEmpty()) {
            return 0;
        }
        String trimmed = str.trim();
        // Split on one or more whitespace characters
        String[] words = trimmed.split("\\s+");
        return words.length;
    }

    // (1c) Character frequency
    public static void characterFrequency(String str) {
        if (str == null) {
            System.out.println("String is null.");
            return;
        }
        System.out.println("Character frequency for: \"" + str + "\"");
        int[] freq = new int[256]; // ASCII range
        for (int i = 0; i < str.length(); i++) {
            freq[str.charAt(i)]++;
        }
        boolean found = false;
        for (int i = 0; i < 256; i++) {
            if (freq[i] > 0) {
                System.out.println("'" + (char) i + "' : " + freq[i]);
                found = true;
            }
        }
        if (!found) {
            System.out.println("(empty string)");
        }
    }

    // (2a) String concatenation performance (immutable - creates new objects each time)
    public static long testStringPerformance(int iterations) {
        long start = System.nanoTime();
        String result = "";
        for (int i = 0; i < iterations; i++) {
            result = result + i; // String is immutable -> new object each iteration
        }
        long end = System.nanoTime();
        return end - start;
    }

    // (2b) StringBuilder performance (mutable, not thread-safe)
    public static long testStringBuilderPerformance(int iterations) {
        long start = System.nanoTime();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < iterations; i++) {
            sb.append(i);
        }
        sb.toString();
        long end = System.nanoTime();
        return end - start;
    }

    // (2c) StringBuffer performance (mutable, thread-safe/synchronized)
    public static long testStringBufferPerformance(int iterations) {
        long start = System.nanoTime();
        StringBuffer sbf = new StringBuffer();
        for (int i = 0; i < iterations; i++) {
            sbf.append(i);
        }
        sbf.toString();
        long end = System.nanoTime();
        return end - start;
    }

    public static void main(String[] args) {
        System.out.println("=== String Operations Demo ===\n");

        // Palindrome checks
        String[] testStrings = { "madam", "racecar", "A man a plan a canal Panama", "hello", "Java" };
        System.out.println("--- Palindrome Check ---");
        for (String s : testStrings) {
            System.out.println("\"" + s + "\" -> " + (isPalindrome(s) ? "Palindrome" : "Not palindrome"));
        }
        System.out.println();

        // Word count
        System.out.println("--- Word Count ---");
        String sentence = "OpenCode   helps   with   Java   assignments";
        System.out.println("Sentence: \"" + sentence + "\"");
        System.out.println("Word count: " + wordCount(sentence));
        System.out.println();

        // Character frequency
        System.out.println("--- Character Frequency ---");
        characterFrequency("aabbccddee");
        System.out.println();

        // Performance comparison
        System.out.println("=== String vs StringBuilder vs StringBuilder Performance ===");
        int iterations = 50000;

        long stringTime = testStringPerformance(iterations);
        long stringBuilderTime = testStringBuilderPerformance(iterations);
        long stringBufferTime = testStringBufferPerformance(iterations);

        System.out.println("Iterations: " + iterations);
        System.out.printf("String          : %,d ns%n", stringTime);
        System.out.printf("StringBuilder   : %,d ns%n", stringBuilderTime);
        System.out.printf("StringBuffer    : %,d ns%n", stringBufferTime);

        System.out.println();
        System.out.println("Conclusion:");
        System.out.println("- String  : Immutable. Creates a new object on every concat -> slowest.");
        System.out.println("- StringBuilder: Mutable, not synchronized -> fastest for single-threaded use.");
        System.out.println("- StringBuffer: Mutable, synchronized (thread-safe) -> slightly slower than StringBuilder.");
    }
}
