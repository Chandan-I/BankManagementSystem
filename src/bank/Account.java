package bank;

import java.util.Random;

public abstract class Account {
    private final String accountNumber;
    private String accountHolderName;
    protected double balance;

    public Account(String accountHolderName, double initialBalance) {
        if (accountHolderName == null || accountHolderName.isBlank())
            throw new IllegalArgumentException("X Account holder name cannot be empty.");
        if (initialBalance < 0)
            throw new IllegalArgumentException("X Initial balance cannot be negative.");

        this.accountNumber = String.format("%010d", new Random().nextInt(1_000_000_000));
        this.accountHolderName = accountHolderName.trim();
        this.balance = initialBalance;
    }


    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0)
            throw new IllegalArgumentException("X Deposit amount must be positive.");
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0)
            throw new IllegalArgumentException("X Withdrawal amount must be positive.");
        if (amount > balance)
            throw new IllegalArgumentException("X Insufficient balance.");
        balance -= amount;
    }

    public abstract String getAccountType();

    @Override
    public String toString() {
        return String.format("[%s] %s (%s) - Balance: ₹%.2f",
                accountNumber, accountHolderName, getAccountType(), balance);
    }
}
