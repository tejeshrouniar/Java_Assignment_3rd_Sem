# Java Assignment Repository

**Made by:** Tejesh Rouniar  
**Course:** BCA 3rd Semester  
**Roll Number:** 26  
**Under the guidance of:** Asst. Prof. Amar Sinha  

This repository contains complete Java programs for all 10 assignment questions.
Each question is implemented in its own `.java` file with:
- All required classes, interfaces, and methods
- Inline comments explaining key concepts
- A `main()` method (or driver class) demonstrating the required behaviour

## File Mapping

| File | Question | Topics Covered |
|------|----------|----------------|
| `Q01_PatternsRecursionPrimes.java` | 1 | Nested loops, recursion, prime range, string reversal |
| `Q02_BankAccount.java` | 2 | Class, constructors (default/parameterized/copy), methods, objects |
| `Q03_VehicleHierarchy.java` | 3 | Multilevel inheritance, overriding, super, dynamic dispatch, final |
| `Q04_ShapeInterface.java` | 4 | Interfaces, abstract classes, multiple implementation |
| `Q05_StudentGradeExceptions.java` | 5 | Custom exceptions, try-catch-finally, multi-catch, throw/throws |
| `Q06_StringOperations.java` | 6 | String/StringBuffer/StringBuilder, palindrome, word count, frequency |
| `Q07_InventoryManagement.java` | 7 | ArrayList, Comparator, HashMap, HashSet, PriorityQueue, Iterator |
| `Q08_StreamsThreads.java` | 8 | Lambda, Stream API, Optional, Thread, Runnable, synchronization |
| `Q09_JDBC_CRUD.java` | 9 | JDBC MySQL, Statement, PreparedStatement, batch, transactions |
| `Q10_JDBC_Advanced.java` | 10 | JDBC drivers, CallableStatement, HikariCP, Streams collectors, records, sealed classes |

## How to Compile and Run

Each file is self-contained. Open a terminal in this folder and run:

```bash
# Compile any question
javac Q01_PatternsRecursionPrimes.java

# Run it
java Q01_PatternsRecursionPrimes
```

Repeat for each file (replace `Q01...` with the desired question file).

## JDBC Requirements (Questions 9 & 10)

Questions 9 and 10 connect to a MySQL database. Before running them:

1. Install MySQL and create a database (e.g., `javadb`).
2. Add the MySQL Connector/J JAR to your classpath:
   ```bash
   javac -cp ".;mysql-connector-java-x.x.xx.jar" Q09_JDBC_CRUD.java
   java -cp ".;mysql-connector-java-x.x.xx.jar" Q09_JDBC_CRUD
   ```
3. Update the `DB_URL`, `USER`, and `PASS` constants at the top of each JDBC file to match your MySQL credentials.
4. For Question 10, also add HikariCP and its dependencies to the classpath if you want to run the connection-pool demo.

> **Note:** The JDBC code includes `try-with-resources` and comments showing where to plug in your real database URL/credentials. If no database is available, the SQL sections will throw connection errors — this is expected. The logic and structure are complete and ready to run once credentials are configured.

## Evaluation Tools

As per the assignment sheet, each unit is evaluated through:
- Lab Tasks
- Viva
- Practical Record
