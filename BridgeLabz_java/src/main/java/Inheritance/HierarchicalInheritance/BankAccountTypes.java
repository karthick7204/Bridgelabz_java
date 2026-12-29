package main.java.Inheritance.HierarchicalInheritance;
/*
 * Author: Karthick Raja
 * Date: December 29, 2026
 * Program: BankAccountTypes
 *
 * Explanation:
 * Demonstrates hierarchical inheritance where SavingsAccount, CheckingAccount,
 * and FixedDepositAccount all extend BankAccount.
 */

class BankAccount {
    // Shared attributes inherited by all account types
    protected final String accountNumber;
    protected final double balance;

    // Initializes account number and starting balance
    BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Default display method overridden by each account subclass
    public void displayAccountType() {
        System.out.println("Generic Account -> " + accountNumber + " | Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {
    // Unique interest rate attribute for savings accounts
    private final double interestRate;

    // Chains to BankAccount constructor and sets interest rate
    SavingsAccount(String accountNumber, double balance, double interestRate) {
        super(accountNumber, balance);
        this.interestRate = interestRate;
    }

    // Prints savings account details
    @Override
    public void displayAccountType() {
        System.out.println("SavingsAccount -> " + accountNumber + " | Balance: " + balance
                + " | Rate: " + interestRate + "%");
    }
}

class CheckingAccount extends BankAccount {
    // Unique daily withdrawal limit for checking accounts
    private final double withdrawalLimit;

    // Chains to BankAccount constructor and sets withdrawal limit
    CheckingAccount(String accountNumber, double balance, double withdrawalLimit) {
        super(accountNumber, balance);
        this.withdrawalLimit = withdrawalLimit;
    }

    // Prints checking account details
    @Override
    public void displayAccountType() {
        System.out.println("CheckingAccount -> " + accountNumber + " | Balance: " + balance
                + " | Daily Limit: " + withdrawalLimit);
    }
}

class FixedDepositAccount extends BankAccount {
    // Unique lock-in tenure for fixed deposit accounts
    private final int tenureMonths;

    // Chains to BankAccount constructor and sets tenure in months
    FixedDepositAccount(String accountNumber, double balance, int tenureMonths) {
        super(accountNumber, balance);
        this.tenureMonths = tenureMonths;
    }

    // Prints fixed deposit account details
    @Override
    public void displayAccountType() {
        System.out.println("FixedDepositAccount -> " + accountNumber + " | Balance: " + balance
                + " | Tenure: " + tenureMonths + " months");
    }
}

public class BankAccountTypes {
    public static void main(String[] args) {
        // Group all sibling subclasses inside a BankAccount[] array
        BankAccount[] accounts = {
                new SavingsAccount("SAV-1", 15000.0, 4.5),
                new CheckingAccount("CHK-1", 8000.0, 25000.0),
                new FixedDepositAccount("FD-1", 50000.0, 12)
        };

        // Guard each item with instanceof before invoking displayAccountType()
        for (Object acc : accounts) {
            if (acc instanceof BankAccount) {
                ((BankAccount) acc).displayAccountType();
            }
        }
    }
}
