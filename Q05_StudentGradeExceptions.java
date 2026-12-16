/*
 * Question 5:
 * Write a program simulating a student grade system.
 * Create a custom exception InvalidMarksException thrown when marks are out of range (0-100).
 * Demonstrate try-catch-finally, multi-catch blocks, throw and throws.
 * Handle both checked (IOException) and unchecked (ArithmeticException,
 * ArrayIndexOutOfBoundsException) exceptions in separate scenarios.
 */

import java.io.IOException;

// Custom exception (unchecked, extends RuntimeException)
class InvalidMarksException extends RuntimeException {
    public InvalidMarksException(String message) {
        super(message);
    }
}

class StudentGradeSystem {
    private String studentName;
    private double[] marks;

    public StudentGradeSystem(String studentName, double[] marks) {
        this.studentName = studentName;
        this.marks = marks;
    }

    // Method that uses 'throws' to declare a checked exception
    public void loadMarksFromFile(String fileName) throws IOException {
        // Simulate reading marks from a file
        if (fileName == null || fileName.isEmpty()) {
            throw new IOException("File name cannot be empty.");
        }
        System.out.println("Loading marks from file: " + fileName);
    }

    // Method that validates marks and uses 'throw'
    public void validateMarks() {
        for (double mark : marks) {
            if (mark < 0 || mark > 100) {
                throw new InvalidMarksException(
                        "Invalid mark " + mark + " for student " + studentName
                                + ". Marks must be in range 0-100.");
            }
        }
        System.out.println("All marks for " + studentName + " are valid.");
    }

    // Method demonstrating ArithmeticException (unchecked)
    public double calculateAverage() {
        if (marks.length == 0) {
            throw new ArithmeticException("Cannot calculate average of empty marks array.");
        }
        double sum = 0;
        for (double mark : marks) {
            sum += mark;
        }
        return sum / marks.length;
    }

    // Method demonstrating ArrayIndexOutOfBoundsException (unchecked)
    public double getMarkAt(int index) {
        return marks[index]; // may throw ArrayIndexOutOfBoundsException
    }

    public String getStudentName() {
        return studentName;
    }
}

public class Q05_StudentGradeExceptions {

    // Scenario 1: try-catch-finally with custom exception InvalidMarksException
    public static void scenarioCustomException() {
        System.out.println("=== Scenario 1: InvalidMarksException (try-catch-finally) ===");
        double[] marks = { 85.5, 92.0, -5.0, 78.0 }; // contains invalid mark
        StudentGradeSystem system = new StudentGradeSystem("Tejesh Rouniar", marks);

        try {
            system.validateMarks();
        } catch (InvalidMarksException e) {
            System.out.println("Caught InvalidMarksException: " + e.getMessage());
        } finally {
            System.out.println("Finally block: cleanup always runs for " + system.getStudentName());
        }
        System.out.println();
    }

    // Scenario 2: Multi-catch block handling IOException and ArithmeticException
    public static void scenarioMultiCatch() {
        System.out.println("=== Scenario 2: Multi-catch (IOException | ArithmeticException) ===");
        StudentGradeSystem system = new StudentGradeSystem("Tejesh Rouniar", new double[] { 90, 80 });

        try {
            system.loadMarksFromFile(""); // triggers IOException
            system.calculateAverage();
        } catch (IOException | ArithmeticException e) {
            // Multi-catch: handles both checked IOException and unchecked ArithmeticException
            System.out.println("Multi-catch caught: " + e.getClass().getSimpleName()
                    + " -> " + e.getMessage());
        } finally {
            System.out.println("Finally block: multi-catch scenario complete.");
        }
        System.out.println();
    }

    // Scenario 3: ArrayIndexOutOfBoundsException (unchecked) separate scenario
    public static void scenarioArrayIndexOutOfBounds() {
        System.out.println("=== Scenario 3: ArrayIndexOutOfBoundsException ===");
        StudentGradeSystem system = new StudentGradeSystem("Tejesh Rouniar", new double[] { 70, 85, 90 });

        try {
            System.out.println("Mark at index 5: " + system.getMarkAt(5));
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught ArrayIndexOutOfBoundsException: " + e.getMessage());
        } finally {
            System.out.println("Finally block: array access scenario complete.");
        }
        System.out.println();
    }

    // Scenario 4: Valid path - no exception
    public static void scenarioValidPath() {
        System.out.println("=== Scenario 4: Valid marks (no exception) ===");
        StudentGradeSystem system = new StudentGradeSystem("Tejesh Rouniar", new double[] { 88.0, 92.0, 79.0 });

        try {
            system.validateMarks();
            double avg = system.calculateAverage();
            System.out.println("Average marks: " + avg);
        } catch (Exception e) {
            System.out.println("Unexpected exception: " + e.getMessage());
        } finally {
            System.out.println("Finally block: valid path complete.");
        }
    }

    public static void main(String[] args) {
        scenarioCustomException();
        scenarioMultiCatch();
        scenarioArrayIndexOutOfBounds();
        scenarioValidPath();

        System.out.println("=== All exception scenarios demonstrated ===");
    }
}
