// File: SavingsAccount.java
package bank;

public class SavingsAccount extends Account {
    private static final double INTEREST_RATE = 0.03; // 3% interest

    public SavingsAccount(String name, double balance) {
        super(name, balance);
    }

    public void addInterest() {
        balance += balance * INTEREST_RATE;
    }

    @Override
    public String getAccountType() {
        return "Savings";
    }
}
