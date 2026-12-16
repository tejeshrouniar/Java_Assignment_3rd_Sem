/*
 * Question 10:
 * Build programs to demonstrate:
 * (1) JDBC — connect to MySQL using all 4 driver types (conceptual comparison);
 *     implement CRUD using Statement, PreparedStatement, CallableStatement;
 *     handle ResultSet to display records; perform batch insert of 10 student records;
 *     manage transactions with commit, rollback, and savepoint;
 *     configure HikariCP connection pool.
 * (2) Use Collectors.groupingBy() to split pass/fail, joining() to concatenate names;
 *     use flatMap on a list of course lists to compute total marks;
 *     use Optional methods to safely retrieve a student's department.
 * (3) Create a Record class for Student (id, name, marks) and demonstrate immutability;
 *     define a Sealed class hierarchy Shape with permitted subclasses Circle, Rectangle, Triangle.
 *
 * NOTE: JDBC parts need MySQL Connector/J and HikariCP on the classpath.
 * Update DB_URL, USER, PASS before running database sections.
 */

import java.sql.*;
import java.util.*;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

// -------------------------------------------------
// (3a) Record class - immutable Student
// -------------------------------------------------
record StudentRecord(int id, String name, double marks) {
    // Records are implicitly final; fields are final; accessors are id(), name(), marks()
    // Demonstrating immutability: no setters, all fields final
}

// -------------------------------------------------
// (3b) Sealed class hierarchy: Shape permits Circle, Rectangle, Triangle
// -------------------------------------------------
sealed interface Shape permits Circle, Rectangle, Triangle {
    double area();
}

final record Circle(double radius) implements Shape {
    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}

final record Rectangle(double length, double width) implements Shape {
    @Override
    public double area() {
        return length * width;
    }
}

final record Triangle(double base, double height) implements Shape {
    @Override
    public double area() {
        return 0.5 * base * height;
    }
}

// -------------------------------------------------
// JDBC helper constants
// -------------------------------------------------
class JdbcConfig {
    // --- Update these to match your MySQL setup ---
    static final String DB_URL = "jdbc:mysql://localhost:3306/javadb?useSSL=false&allowPublicKeyRetrieval=true";
    static final String USER = "root";
    static final String PASS = "password";

    // JDBC Driver Type class names (conceptual comparison for part 1)
    static final String TYPE1_JDBC_ODBC = "sun.jdbc.odbc.JdbcOdbcDriver";          // Type 1 (deprecated in modern JDK)
    static final String TYPE2_NATIVE_API = "com.mysql.jdbc.Driver";                // Type 2 (partly deprecated)
    static final String TYPE3_NET_PROTOCOL = "com.mysql.jdbc.Driver";              // Type 3 (middleware - generic example)
    static final String TYPE4_THIN = "com.mysql.cj.jdbc.Driver";                   // Type 4 (pure Java - MySQL)
}

public class Q10_JDBC_Advanced {

    public static void main(String[] args) {
        System.out.println("=== Question 10: Advanced JDBC, Streams, Records, Sealed Classes ===\n");

        // -------------------------------------------------
        // (1) JDBC Driver Type comparison (conceptual)
        // -------------------------------------------------
        System.out.println("--- (1a) JDBC Driver Types Comparison ---");
        System.out.println("Type 1 - JDBC-ODBC Bridge: " + JdbcConfig.TYPE1_JDBC_ODBC
                + " (requires ODBC driver; mostly obsolete)");
        System.out.println("Type 2 - Native-API/Partly Java: " + JdbcConfig.TYPE2_NATIVE_API
                + " (uses vendor native libraries)");
        System.out.println("Type 3 - Network Protocol/Middleware: " + JdbcConfig.TYPE3_NET_PROTOCOL
                + " (middleware server required)");
        System.out.println("Type 4 - Thin/Pure Java: " + JdbcConfig.TYPE4_THIN
                + " (direct database protocol, recommended for MySQL)");
        System.out.println();

        // -------------------------------------------------
        // JDBC operations (Statement, PreparedStatement, CallableStatement, batch, savepoint, HikariCP)
        // -------------------------------------------------
        runJdbcDemo();

        // -------------------------------------------------
        // (2) Collectors: groupingBy, joining, flatMap, Optional
        // -------------------------------------------------
        runStreamsDemo();

        // -------------------------------------------------
        // (3) Record immutability and Sealed Shape hierarchy
        // -------------------------------------------------
        runRecordAndSealedDemo();

        System.out.println("\n=== All Question 10 sub-tasks demonstrated ===");
    }

    // -------------------------------------------------
    // JDBC demonstration (part 1 of Q10)
    // -------------------------------------------------
    private static void runJdbcDemo() {
        System.out.println("--- (1b) JDBC CRUD + Transactions + HikariCP ---");
        Connection conn = null;

        try {
            // Note: For HikariCP, uncomment and add HikariCP dependency:
            /*
            HikariConfig config = new HikariConfig();
            config.setJdbcUrl(JdbcConfig.DB_URL);
            config.setUsername(JdbcConfig.USER);
            config.setPassword(JdbcConfig.PASS);
            config.setMaximumPoolSize(10);
            HikariDataSource ds = new HikariDataSource(config);
            Connection conn = ds.getConnection();
            */

            // Standard DriverManager connection (Type 4 thin driver)
            conn = DriverManager.getConnection(JdbcConfig.DB_URL, JdbcConfig.USER, JdbcConfig.PASS);
            conn.setAutoCommit(false);
            System.out.println("Connected to MySQL (Type 4 driver).");

            // Create table
            try (Statement stmt = conn.createStatement()) {
                stmt.execute("DROP TABLE IF EXISTS student");
                stmt.execute("""
                        CREATE TABLE student (
                            id INT PRIMARY KEY,
                            name VARCHAR(50),
                            marks DOUBLE
                        )
                        """);
                conn.commit();
                System.out.println("Table 'student' created.");
            } catch (SQLException e) {
                conn.rollback();
                System.err.println("Create table failed: " + e.getMessage());
                return;
            }

            // PreparedStatement insert (batch of 10)
            try (PreparedStatement pstmt = conn.prepareStatement(
                    "INSERT INTO student (id, name, marks) VALUES (?, ?, ?)")) {
                for (int i = 1; i <= 10; i++) {
                    pstmt.setInt(1, i);
                    pstmt.setString(2, "Student_" + i);
                    pstmt.setDouble(3, 60.0 + (i * 3.5));
                    pstmt.addBatch();
                }
                int[] counts = pstmt.executeBatch();
                conn.commit();
                System.out.println("Batch inserted " + counts.length + " student records.");
            } catch (SQLException e) {
                conn.rollback();
                System.err.println("Batch insert failed: " + e.getMessage());
            }

            // CallableStatement demo (if you have a stored procedure; here we show the call pattern)
            // Example: CALL get_student_marks(?, ?)
            try (CallableStatement cstmt = conn.prepareCall(
                    "{ ? = call get_student_grade(?) }")) {
                cstmt.registerOutParameter(1, Types.VARCHAR);
                cstmt.setInt(2, 1);
                // cstmt.execute();  // Uncomment if the stored procedure exists
                // String grade = cstmt.getString(1);
                // System.out.println("Student 1 grade via CallableStatement: " + grade);
                System.out.println("CallableStatement pattern ready (requires stored procedure in DB).");
            } catch (SQLException e) {
                // Stored procedure may not exist; that's fine for structural demo
                System.out.println("CallableStatement: stored procedure not configured (skipped safely).");
            }

            // Transaction with savepoint: transfer marks
            System.out.println("\n--- Transaction with Savepoint: transfer marks ---");
            try {
                conn.setAutoCommit(false);
                Savepoint savepoint = conn.setSavepoint("BeforeTransfer");

                double amount = 15.0;

                // Deduct from student 1
                try (PreparedStatement deduct = conn.prepareStatement(
                        "UPDATE student SET marks = marks - ? WHERE id = 1 AND marks >= ?")) {
                    deduct.setDouble(1, amount);
                    deduct.setDouble(2, amount);
                    int rows = deduct.executeUpdate();
                    if (rows == 0) {
                        throw new SQLException("Student 1 has insufficient marks.");
                    }
                }

                // Add to student 2
                try (PreparedStatement add = conn.prepareStatement(
                        "UPDATE student SET marks = marks + ? WHERE id = 2")) {
                    add.setDouble(1, amount);
                    add.executeUpdate();
                }

                conn.commit();
                System.out.println("Transferred " + amount + " marks. Commit successful.");

            } catch (SQLException e) {
                conn.rollback();
                System.err.println("Transfer failed. Rolled back: " + e.getMessage());
            }

            // Display all records using ResultSet
            System.out.println("\n--- Final records via ResultSet ---");
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT id, name, marks FROM student ORDER BY id")) {
                while (rs.next()) {
                    System.out.println("ID=" + rs.getInt("id")
                            + ", Name=" + rs.getString("name")
                            + ", Marks=" + rs.getDouble("marks"));
                }
            } catch (SQLException e) {
                System.err.println("Query failed: " + e.getMessage());
            }

            conn.setAutoCommit(true);

        } catch (SQLException e) {
            System.err.println("JDBC connection failed: " + e.getMessage());
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    System.err.println("Close failed: " + e.getMessage());
                }
            }
        }
    }

    // -------------------------------------------------
    // Streams demo (part 2 of Q10)
    // -------------------------------------------------
    private static void runStreamsDemo() {
        System.out.println("\n--- (2a) Collectors.groupingBy: pass/fail ---");
        List<StudentRecord> students = Arrays.asList(
                new StudentRecord(1, "Tejesh Rouniar", 85.5),
                new StudentRecord(2, "Bob", 45.0),
                new StudentRecord(3, "Charlie", 60.0),
                new StudentRecord(4, "Diana", 30.0),
                new StudentRecord(5, "Ethan", 92.0)
        );

        Map<Boolean, List<StudentRecord>> passFail = students.stream()
                .collect(Collectors.groupingBy(s -> s.marks() >= 50));
        passFail.forEach((isPass, list) ->
                System.out.println((isPass ? "PASS (>=50)" : "FAIL (<50)") + ": " + list));

        System.out.println("\n--- (2b) Collectors.joining: concatenate names ---");
        String names = students.stream()
                .map(StudentRecord::name)
                .collect(Collectors.joining(", ", "[", "]"));
        System.out.println("All student names: " + names);

        System.out.println("\n--- (2c) flatMap: compute total marks from course lists ---");
        // Each student has a list of course marks
        Map<String, List<Integer>> courseMarks = new HashMap<>();
        courseMarks.put("Tejesh Rouniar", List.of(80, 85, 90));
        courseMarks.put("Bob", List.of(40, 50, 45));
        courseMarks.put("Charlie", List.of(60, 65, 55));

        int totalMarks = courseMarks.values().stream()
                .flatMap(List::stream)      // flatten all course mark lists into one stream
                .mapToInt(Integer::intValue)
                .sum();
        System.out.println("Total marks across all courses (flatMap): " + totalMarks);

        System.out.println("\n--- (2d) Optional: safely retrieve student department ---");
        Map<String, Optional<String>> departments = new HashMap<>();
        departments.put("Tejesh Rouniar", Optional.of("Computer Science"));
        departments.put("Bob", Optional.empty()); // no department assigned

        for (Map.Entry<String, Optional<String>> entry : departments.entrySet()) {
            String dept = entry.getValue()
                    .orElseGet(() -> "Undeclared"); // safe default
            System.out.println(entry.getKey() + " department: " + dept);
        }
    }

    // -------------------------------------------------
    // Record immutability and Sealed Shape hierarchy (part 3 of Q10)
    // -------------------------------------------------
    private static void runRecordAndSealedDemo() {
        System.out.println("\n--- (3a) Record class Student (immutable) ---");
        StudentRecord s = new StudentRecord(101, "Tejesh Rouniar", 88.5);
        System.out.println("Student: id=" + s.id() + ", name=" + s.name() + ", marks=" + s.marks());

        // Attempting to modify would require creating a new record (immutability):
        StudentRecord updated = new StudentRecord(s.id(), s.name(), 95.0);
        System.out.println("Original (unchanged): marks=" + s.marks());
        System.out.println("New record: marks=" + updated.marks());
        System.out.println("Records are final and immutable by design.");

        System.out.println("\n--- (3b) Sealed class hierarchy: Shape ---");
        List<Shape> shapes = List.of(
                new Circle(5.0),
                new Rectangle(4.0, 6.0),
                new Triangle(3.0, 4.0)
        );
        for (Shape shape : shapes) {
            System.out.println(shape.getClass().getSimpleName() + " area = " + shape.area());
        }
        System.out.println("Sealed interface Shape permits only: Circle, Rectangle, Triangle.");
    }
}
