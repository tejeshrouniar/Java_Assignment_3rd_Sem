/*
 * Question 2:
 * Create a class BankAccount with attributes (account number, holder name, balance).
 * Implement default, parameterized, and copy constructors.
 * Add methods for deposit, withdrawal (with balance check), and display.
 * Create multiple objects and demonstrate.
 */

class BankAccount {
    private String accountNumber;
    private String holderName;
    private double balance;

    // Default constructor
    public BankAccount() {
        this.accountNumber = "UNKNOWN";
        this.holderName = "Unknown";
        this.balance = 0.0;
    }

    // Parameterized constructor
    public BankAccount(String accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    // Copy constructor
    public BankAccount(BankAccount other) {
        this.accountNumber = other.accountNumber;
        this.holderName = other.holderName;
        this.balance = other.balance;
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount + ". New balance: " + balance);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    // Withdrawal method with balance check
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance! Current balance: " + balance
                    + ". Requested: " + amount);
        } else {
            balance -= amount;
            System.out.println("Withdrawn: " + amount + ". New balance: " + balance);
        }
    }

    // Display method
    public void display() {
        System.out.println("----------------------------------------");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Holder Name    : " + holderName);
        System.out.println("Balance        : " + balance);
        System.out.println("----------------------------------------");
    }

    // Getters (optional, useful for verification)
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }
}

public class Q02_BankAccount {
    public static void main(String[] args) {
        // 1. Using default constructor
        BankAccount acc1 = new BankAccount();
        acc1.deposit(1000);
        acc1.withdraw(200);
        acc1.display();

        // 2. Using parameterized constructor
        BankAccount acc2 = new BankAccount("ACC1002", "Tejesh Rouniar", 5000.0);
        acc2.deposit(1500);
        acc2.withdraw(7000); // should fail - insufficient balance
        acc2.withdraw(3000); // should succeed
        acc2.display();

        // 3. Using copy constructor
        BankAccount acc3 = new BankAccount(acc2);
        System.out.println("\nCopied account (acc3 from acc2):");
        acc3.display();

        // Modify original to prove copy is independent
        acc2.deposit(500);
        System.out.println("\nAfter depositing 500 into acc2:");
        System.out.println("acc2 balance: " + acc2.getBalance());
        System.out.println("acc3 balance (should be unchanged): " + acc3.getBalance());
    }
}
