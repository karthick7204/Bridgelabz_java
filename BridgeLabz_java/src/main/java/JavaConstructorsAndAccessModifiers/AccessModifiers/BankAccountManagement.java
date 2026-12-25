package main.java.JavaConstructorsAndAccessModifiers.AccessModifiers;
/*
 * Author: Karthick Raja
 * Date: December 25, 2026
 * Program: BankAccountManagement
 *
 * Explanation:
 * Defines a BankAccount class demonstrating public (accountNumber), protected
 * (accountHolder), and private (balance) access modifiers with public methods
 * to access and modify the balance, plus a SavingsAccount subclass showing
 * direct access to accountNumber and accountHolder.
 */

class BankAccount {
    // Public member accessible from anywhere
    public String accountNumber;

    // Protected member accessible within this package and subclasses
    protected String accountHolder;

    // Private member accessible only within the BankAccount class
    private double balance;

    // Parameterized constructor initializing all account attributes
    public BankAccount(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        setBalance(balance);
    }

    // Public getter to read the private balance field
    public double getBalance() {
        return balance;
    }

    // Public setter to modify the private balance field with non-negative validation
    public void setBalance(double balance) {
        if (balance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative.");
        }
        this.balance = balance;
    }

    // Displays account details
    public void displayAccountDetails() {
        System.out.println("Account Number: " + accountNumber
                + " | Holder: " + accountHolder
                + " | Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {
    double interestRate;

    // Chains to superclass BankAccount constructor and sets interest rate
    public SavingsAccount(String accountNumber, String accountHolder, double balance, double interestRate) {
        super(accountNumber, accountHolder, balance);
        this.interestRate = interestRate;
    }

    // Demonstrates direct access to public 'accountNumber' and protected 'accountHolder'
    // Private 'balance' must be accessed via the public getBalance() method
    public void displaySavingsDetails() {
        System.out.println("Savings Account -> Number (public): " + accountNumber
                + " | Holder (protected): " + accountHolder
                + " | Balance (via getter): " + getBalance()
                + " | Interest Rate: " + interestRate + "%");
    }
}

public class BankAccountManagement {
    public static void main(String[] args) {
        // Test BankAccount class and private balance access via getter/setter
        BankAccount account1 = new BankAccount("ACC1001", "Karthick", 5000.0);
        account1.displayAccountDetails();

        // Modify private balance using the public setter
        account1.setBalance(7500.0);
        System.out.println("Updated Balance (via getter): " + account1.getBalance());

        // Test SavingsAccount subclass accessing public accountNumber and protected accountHolder directly
        SavingsAccount savings1 = new SavingsAccount("SAV2001", "Karthick Raja", 12000.0, 4.5);
        savings1.displaySavingsDetails();
    }
}
