import java.util.ArrayList;
import java.util.List;

public class Account {
    private final String ownerName;
    private double balance;
    private final List<String> transactionLog;

    public Account(String ownerName, double initialBalance) {
        this.ownerName = ownerName;
        this.balance = initialBalance;
        this.transactionLog = new ArrayList<>();
        log(String.format("Account opened for %s with balance %.2f", ownerName, initialBalance));
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive.");
        }
        balance += amount;
        log(String.format("Deposited %.2f | New balance: %.2f", amount, balance));
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }
        if (amount > balance) {
            throw new IllegalStateException("Insufficient funds. Current balance: " + String.format("%.2f", balance));
        }
        balance -= amount;
        log(String.format("Withdrew %.2f | New balance: %.2f", amount, balance));
    }

    public double getBalance() {
        return balance;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public List<String> getTransactionLog() {
        return transactionLog;
    }

    private void log(String entry) {
        transactionLog.add(entry);
    }

    public void printStatement() {
        System.out.println("\n=== Statement for " + ownerName + " ===");
        for (String entry : transactionLog) {
            System.out.println("  " + entry);
        }
        System.out.printf("Current balance: %.2f%n", balance);
    }
}
