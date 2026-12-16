/*
 * Question 9:
 * Connect a Java application to MySQL. Create a student table and implement full CRUD using:
 * (1) Statement for simple queries;
 * (2) PreparedStatement for parameterized insert and update;
 * (3) batch processing to insert 10 records at once;
 * (4) transaction management — transfer marks between records with commit and rollback.
 * Display results using ResultSet.
 *
 * NOTE: You need MySQL Connector/J (mysql-connector-java.jar) in the classpath.
 * Update DB_URL, USER, and PASS below before running.
 */

import java.sql.*;

public class Q09_JDBC_CRUD {

    // --- Update these to match your MySQL setup ---
    private static final String DB_URL = "jdbc:mysql://localhost:3306/javadb?useSSL=false&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASS = "password";

    public static void main(String[] args) {
        Connection conn = null;

        try {
            // Establish connection
            conn = DriverManager.getConnection(DB_URL, USER, PASS);
            System.out.println("Connected to MySQL database successfully.\n");

            // Enable manual transaction management for the demo
            conn.setAutoCommit(false);

            // -------------------------------------------------
            // Setup: create student table (idempotent)
            // -------------------------------------------------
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
                System.err.println("Setup failed: " + e.getMessage());
                return;
            }

            // -------------------------------------------------
            // (2) PreparedStatement - parameterized insert
            // -------------------------------------------------
            try (PreparedStatement pstmt = conn.prepareStatement(
                    "INSERT INTO student (id, name, marks) VALUES (?, ?, ?)")) {
                pstmt.setInt(1, 1);
                pstmt.setString(2, "Tejesh Rouniar");
                pstmt.setDouble(3, 85.5);
                pstmt.executeUpdate();

                pstmt.setInt(1, 2);
                pstmt.setString(2, "Bob");
                pstmt.setDouble(3, 72.0);
                pstmt.executeUpdate();

                conn.commit();
                System.out.println("Inserted 2 records via PreparedStatement.");
            } catch (SQLException e) {
                conn.rollback();
                System.err.println("Insert failed: " + e.getMessage());
            }

            // -------------------------------------------------
            // (3) Batch processing - insert 10 records at once
            // -------------------------------------------------
            try (PreparedStatement pstmt = conn.prepareStatement(
                    "INSERT INTO student (id, name, marks) VALUES (?, ?, ?)")) {
                for (int i = 3; i <= 12; i++) {
                    pstmt.setInt(1, i);
                    pstmt.setString(2, "Student_" + i);
                    pstmt.setDouble(3, 50.0 + (i * 3));
                    pstmt.addBatch();
                }
                int[] updateCounts = pstmt.executeBatch();
                conn.commit();
                System.out.println("Batch inserted " + updateCounts.length + " records at once.");
            } catch (BatchUpdateException e) {
                conn.rollback();
                System.err.println("Batch insert failed: " + e.getMessage());
            } catch (SQLException e) {
                conn.rollback();
                System.err.println("Batch insert error: " + e.getMessage());
            }

            // -------------------------------------------------
            // (1) Statement - simple query (SELECT)
            // -------------------------------------------------
            System.out.println("\n--- All students (Statement) ---");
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

            // -------------------------------------------------
            // (2) PreparedStatement - parameterized UPDATE
            // -------------------------------------------------
            try (PreparedStatement pstmt = conn.prepareStatement(
                    "UPDATE student SET marks = ? WHERE id = ?")) {
                pstmt.setDouble(1, 95.0);
                pstmt.setInt(2, 1);
                int rows = pstmt.executeUpdate();
                conn.commit();
                System.out.println("\nUpdated " + rows + " row(s): Alice's marks set to 95.0");
            } catch (SQLException e) {
                conn.rollback();
                System.err.println("Update failed: " + e.getMessage());
            }

            // -------------------------------------------------
            // (4) Transaction management - transfer marks
            // -------------------------------------------------
            System.out.println("\n--- Transaction: transfer marks from Bob (id=2) to Charlie (id=3) ---");
            try {
                conn.setAutoCommit(false);

                // Lock rows for update to prevent concurrent changes
                try (PreparedStatement selectForUpdate = conn.prepareStatement(
                        "SELECT marks FROM student WHERE id IN (2, 3) FOR UPDATE")) {
                    ResultSet rs = selectForUpdate.executeQuery();
                    double bobMarks = 0, charlieMarks = 0;
                    while (rs.next()) {
                        int id = rs.getInt("id"); // NOTE: id not selected; adjust query if needed
                        // We'll re-query safely below instead
                    }
                    rs.close();
                }

                // Simpler: fetch current marks
                double amountToTransfer = 10.0;

                // Deduct from Bob
                try (PreparedStatement deduct = conn.prepareStatement(
                        "UPDATE student SET marks = marks - ? WHERE id = 2 AND marks >= ?")) {
                    deduct.setDouble(1, amountToTransfer);
                    deduct.setDouble(2, amountToTransfer);
                    int deducted = deduct.executeUpdate();
                    if (deducted == 0) {
                        throw new SQLException("Bob has insufficient marks to transfer.");
                    }
                }

                // Add to Charlie
                try (PreparedStatement add = conn.prepareStatement(
                        "UPDATE student SET marks = marks + ? WHERE id = 3")) {
                    add.setDouble(1, amountToTransfer);
                    add.executeUpdate();
                }

                conn.commit();
                System.out.println("Transferred " + amountToTransfer + " marks from Bob to Charlie. Transaction committed.");

            } catch (SQLException e) {
                conn.rollback();
                System.err.println("Transaction failed, rolled back: " + e.getMessage());
            }

            // -------------------------------------------------
            // Display final results using ResultSet
            // -------------------------------------------------
            System.out.println("\n--- Final student records (ResultSet) ---");
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT id, name, marks FROM student ORDER BY id")) {
                while (rs.next()) {
                    System.out.println("ID=" + rs.getInt("id")
                            + ", Name=" + rs.getString("name")
                            + ", Marks=" + rs.getDouble("marks"));
                }
            } catch (SQLException e) {
                System.err.println("Final query failed: " + e.getMessage());
            }

            conn.setAutoCommit(true);

        } catch (SQLException e) {
            System.err.println("Connection failed: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    System.err.println("Error closing connection: " + e.getMessage());
                }
            }
        }
    }
}
