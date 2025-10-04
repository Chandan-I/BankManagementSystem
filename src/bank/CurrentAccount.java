package bank;

public class CurrentAccount extends Account {
    private static final double OVERDRAFT_LIMIT = 5000.0;

    public CurrentAccount(String name, double balance) {
        super(name, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0)
            throw new IllegalArgumentException("X Withdrawal amount must be positive.");
        if (amount > balance + OVERDRAFT_LIMIT)
            throw new IllegalArgumentException("X Overdraft limit exceeded.");
        balance -= amount;
    }

    @Override
    public String getAccountType() {
        return "Current";
    }
}
