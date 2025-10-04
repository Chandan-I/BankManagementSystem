package bank;

import java.util.*;

public class BankService {
    private final Map<String, Account> accounts = new HashMap<>();
    private final List<Transaction> transactions = new ArrayList<>();

    // === Account Creation ===
    public Account createAccount(String name, String type, double initialBalance) {
        if (initialBalance < 0)
            throw new IllegalArgumentException("X Initial balance cannot be negative.");

        Account acc;
        if (type.equalsIgnoreCase("savings")) {
            acc = new SavingsAccount(name, initialBalance);
        } else if (type.equalsIgnoreCase("current")) {
            acc = new CurrentAccount(name, initialBalance);
        } else {
            throw new IllegalArgumentException("X Invalid account type.");
        }

        accounts.put(acc.getAccountNumber(), acc);
        return acc;
    }

    // === Fetch Account ===
    public Account getAccount(String accNo) {
        return accounts.get(accNo);
    }

    // === Deposit ===
    public void deposit(String accNo, double amount) {
        Account acc = getAccount(accNo);
        if (acc == null) throw new IllegalArgumentException("X Account not found for deposit.");
        if (amount <= 0) throw new IllegalArgumentException("X Deposit amount must be greater than zero.");

        acc.deposit(amount);
        transactions.add(new Transaction("Deposit", amount, null, accNo));
    }

    // === Withdraw ===
    public void withdraw(String accNo, double amount) {
        Account acc = getAccount(accNo);
        if (acc == null) throw new IllegalArgumentException("X Account not found for withdrawal.");
        if (amount <= 0) throw new IllegalArgumentException("X Withdrawal amount must be greater than zero.");

        double beforeBalance = acc.getBalance();
        acc.withdraw(amount);

        // Ensure balance has changed correctly
        if (acc.getBalance() >= beforeBalance)
            throw new IllegalStateException("X Withdrawal failed unexpectedly.");

        transactions.add(new Transaction("Withdraw", amount, accNo, null));
    }

    // === Transfer ===
    public void transfer(String from, String to, double amount) {
        Account sender = getAccount(from);
        Account receiver = getAccount(to);

        if (sender == null && receiver == null)
            throw new IllegalArgumentException("X Both sender and receiver accounts not found.");
        if (sender == null)
            throw new IllegalArgumentException("X Sender account not found.");
        if (receiver == null)
            throw new IllegalArgumentException("X Receiver account not found.");
        if (amount <= 0)
            throw new IllegalArgumentException("X Transfer amount must be greater than zero.");
        if (sender.getBalance() < amount)
            throw new IllegalArgumentException("X Insufficient balance for transfer.");

        try {
            sender.withdraw(amount);
            receiver.deposit(amount);
            transactions.add(new Transaction("Transfer", amount, from, to));
        } catch (Exception e) {
            throw new IllegalStateException("X Transfer failed: " + e.getMessage());
        }
    }

    // === Display Accounts ===
    public void showAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts available.");
            return;
        }
        System.out.println("\n===== All Accounts =====");
        accounts.values().forEach(System.out::println);
    }

    // === Display Transaction History ===
    public void showTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("⚠️ No transactions yet.");
            return;
        }

        System.out.println("\n=== 💳 Transaction History ===");
        for (int i = 0; i < transactions.size(); i++) {
            System.out.println((i + 1) + ". " + transactions.get(i));
        }

        // === Account-wise summary ===
        System.out.println("\n=== 🏦 Account Summary ===");
        for (Account acc : accounts.values()) {
            double incoming = 0;
            double outgoing = 0;

            for (Transaction t : transactions) {
                if (t.getToAccount() != null && t.getToAccount().equals(acc.getAccountNumber())) {
                    incoming += t.getAmount(); // deposits + transfer received
                }
                if (t.getFromAccount() != null && t.getFromAccount().equals(acc.getAccountNumber())) {
                    outgoing += t.getAmount(); // withdrawals + transfer sent
                }
            }

            System.out.println(String.format(
                    "Account %s (%s): Initial Balance: ₹%.2f | Total Incoming: ₹%.2f | Total Outgoing: ₹%.2f | Current Balance: ₹%.2f",
                    acc.getAccountNumber(), acc.getAccountHolderName(), acc.getBalance() - incoming + outgoing, incoming, outgoing, acc.getBalance()
            ));
        }
    }

}
