package bank;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private final String type;
    private final double amount;
    private final String fromAccount;
    private final String toAccount;
    private final LocalDateTime date;

    public Transaction(String type, double amount, String fromAccount, String toAccount) {
        this.type = type;
        this.amount = amount;
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.date = LocalDateTime.now();
    }

    // === Getters ===
    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public String getFromAccount() {
        return fromAccount;
    }

    public String getToAccount() {
        return toAccount;
    }

    public LocalDateTime getDate() {
        return date;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s: ₹%.2f | From: %s | To: %s",
                date.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")),
                type, amount,
                fromAccount == null ? "N/A" : fromAccount,
                toAccount == null ? "N/A" : toAccount);
    }
}
