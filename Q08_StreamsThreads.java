/*
 * Question 8:
 * Write programs to:
 * (1) use Lambda expressions and Stream API to filter, sort, and group student objects
 *     using groupingBy and partitioningBy;
 * (2) demonstrate Optional to handle null safely;
 * (3) simulate producer-consumer using Thread class and Runnable interface;
 * (4) use synchronized block to prevent race conditions on a shared bank account balance.
 */

import java.util.*;
import java.util.Optional;
import java.util.stream.Collectors;

// Student class for stream operations
class Student {
    String name;
    int age;
    double marks;
    String grade;

    public Student(String name, int age, double marks, String grade) {
        this.name = name;
        this.age = age;
        this.marks = marks;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getMarks() {
        return marks;
    }

    public String getGrade() {
        return grade;
    }

    @Override
    public String toString() {
        return name + " (age=" + age + ", marks=" + marks + ", grade=" + grade + ")";
    }
}

// Shared bank account for producer-consumer + synchronization demo
class SharedBankAccount {
    private double balance = 1000.0;

    // Deposit with synchronized block to prevent race conditions
    public void deposit(double amount) {
        synchronized (this) {
            double current = balance;
            try {
                Thread.sleep(5); // simulate work to expose race condition without sync
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            balance = current + amount;
            System.out.println(Thread.currentThread().getName() + " deposited " + amount
                    + ". Balance: " + balance);
        }
    }

    // Withdraw with synchronized block
    public void withdraw(double amount) {
        synchronized (this) {
            if (balance >= amount) {
                double current = balance;
                try {
                    Thread.sleep(5);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                balance = current - amount;
                System.out.println(Thread.currentThread().getName() + " withdrew " + amount
                        + ". Balance: " + balance);
            } else {
                System.out.println(Thread.currentThread().getName() + " tried to withdraw " + amount
                        + ". Insufficient balance: " + balance);
            }
        }
    }

    public double getBalance() {
        return balance;
    }
}

// Producer thread using Runnable
class Producer implements Runnable {
    private SharedBankAccount account;

    public Producer(SharedBankAccount account) {
        this.account = account;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            account.deposit(100.0);
        }
    }
}

// Consumer thread using Thread class (extending Thread)
class Consumer extends Thread {
    private SharedBankAccount account;

    public Consumer(SharedBankAccount account) {
        this.account = account;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            account.withdraw(50.0);
        }
    }
}

public class Q08_StreamsThreads {

    public static void main(String[] args) {
        System.out.println("=== Question 8: Streams, Optional, Threads, Synchronization ===\n");

        // ---------------------------------------------------------
        // (1) Lambda expressions + Stream API
        // ---------------------------------------------------------
        List<Student> students = Arrays.asList(
                new Student("Tejesh Rouniar", 20, 85.5, "A"),
                new Student("Bob", 19, 45.0, "D"),
                new Student("Charlie", 21, 60.0, "C"),
                new Student("Diana", 20, 92.0, "A"),
                new Student("Ethan", 19, 30.0, "F"),
                new Student("Fiona", 22, 77.5, "B")
        );

        System.out.println("--- All Students ---");
        students.forEach(System.out::println);

        // Filter: students with marks >= 60
        System.out.println("\n--- Filter: marks >= 60 ---");
        students.stream()
                .filter(s -> s.marks >= 60)
                .forEach(System.out::println);

        // Sort: by marks descending
        System.out.println("\n--- Sort: marks descending ---");
        students.stream()
                .sorted(Comparator.comparingDouble(Student::getMarks).reversed())
                .forEach(System.out::println);

        // groupingBy: group students by grade
        System.out.println("\n--- groupingBy: group by grade ---");
        Map<String, List<Student>> byGrade = students.stream()
                .collect(Collectors.groupingBy(Student::getGrade));
        byGrade.forEach((grade, list) -> {
            System.out.println("Grade " + grade + ": " + list);
        });

        // partitioningBy: split into pass (marks >= 50) and fail
        System.out.println("\n--- partitioningBy: pass/fail (marks >= 50) ---");
        Map<Boolean, List<Student>> passFail = students.stream()
                .collect(Collectors.partitioningBy(s -> s.marks >= 50));
        passFail.forEach((isPass, list) -> {
            System.out.println((isPass ? "PASS" : "FAIL") + ": " + list);
        });
        System.out.println();

        // ---------------------------------------------------------
        // (2) Optional: handle null safely
        // ---------------------------------------------------------
        System.out.println("--- Optional: Null-safe handling ---");
        String[] names = { "Alice", null, "Charlie", null, "Ethan" };

        for (String name : names) {
            Optional<String> optionalName = Optional.ofNullable(name);
            String display = optionalName.orElse("Unknown Student");
            System.out.println("Name: " + display);
        }
        System.out.println();

        // ---------------------------------------------------------
        // (3) Producer-Consumer: Runnable + Thread
        // ---------------------------------------------------------
        System.out.println("--- Producer-Consumer (Runnable + Thread) ---");
        SharedBankAccount account = new SharedBankAccount();

        Thread producerThread = new Thread(new Producer(account), "Producer");
        Thread consumerThread = new Consumer(account); // Thread subclass

        producerThread.start();
        consumerThread.start();

        try {
            producerThread.join();
            consumerThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Final balance after producer-consumer: " + account.getBalance());
        System.out.println();

        // ---------------------------------------------------------
        // (4) Synchronized block already demonstrated in SharedBankAccount
        // ---------------------------------------------------------
        System.out.println("--- Synchronized block (race condition prevention) ---");
        System.out.println("deposit() and withdraw() use synchronized (this) blocks.");
        System.out.println("This ensures only one thread accesses balance at a time.");
        System.out.println("Final consistent balance: " + account.getBalance());

        System.out.println("\n=== All Question 8 sub-tasks demonstrated ===");
    }
}
