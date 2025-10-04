package bank;

import java.util.Scanner;

public class BankApp {
    private static final Scanner sc = new Scanner(System.in);
    private static final BankService bankService = new BankService(); // single shared instance

    public static void main(String[] args) {
        System.out.println("Welcome to Bank Management System ");

        while (true) {
            System.out.println("\n====== MAIN MENU =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Transfer Money");
            System.out.println("5. Show All Accounts");
            System.out.println("6. Show Transaction History");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1 -> createAccount();
                    case 2 -> deposit();
                    case 3 -> withdraw();
                    case 4 -> transfer();
                    case 5 -> bankService.showAllAccounts();
                    case 6 -> bankService.showTransactions();
                    case 7 -> {
                        System.out.println("Thank you for using Java Bank. Goodbye!");
                        System.exit(0);
                    }
                    default -> System.out.println("X Invalid choice, try again.");
                }
            } catch (Exception e) {
                System.out.println("X Error: " + e.getMessage());
            }
        }
    }

    private static void createAccount() {
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Enter account type (Savings/Current): ");
        String type = sc.nextLine();
        System.out.print("Enter initial balance: ");
        double balance = Double.parseDouble(sc.nextLine());

        var acc = bankService.createAccount(name, type, balance);
        System.out.println("Account created successfully! Account No: " + acc.getAccountNumber());
    }

    private static void deposit() {
        System.out.print("Enter account number: ");
        String accNo = sc.nextLine();
        System.out.print("Enter amount: ");
        double amt = Double.parseDouble(sc.nextLine());
        bankService.deposit(accNo, amt);
        System.out.println("Deposit successful!");
    }

    private static void withdraw() {
        System.out.print("Enter account number: ");
        String accNo = sc.nextLine();
        System.out.print("Enter amount: ");
        double amt = Double.parseDouble(sc.nextLine());
        bankService.withdraw(accNo, amt);
        System.out.println("Withdrawal successful!");
    }

    private static void transfer() {
        System.out.print("Enter sender account number: ");
        String from = sc.nextLine();
        System.out.print("Enter receiver account number: ");
        String to = sc.nextLine();
        System.out.print("Enter amount: ");
        double amt = Double.parseDouble(sc.nextLine());
        bankService.transfer(from, to, amt);
        System.out.println("Transfer successful!");
    }
}
