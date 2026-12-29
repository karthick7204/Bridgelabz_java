package main.java.EncapsulationPolymorphismAbstractInterfaces;
/*
 * Author: Karthick Raja
 * Date: December 29, 2026
 * Program: BankingSystem
 *
 * Explanation:
 * Demonstrates BankAccount abstraction with concrete deposit/withdraw guards,
 * Loanable interface support, and polymorphic interest calculation.
 */

import java.util.ArrayList;
import java.util.List;

// Interface contract for loan eligibility and applications
interface Loanable {
    void applyForLoan(double amount);   // Submits a loan request
    double calculateLoanEligibility();  // Computes max eligible loan amount
}

abstract class BankAccount implements Loanable {
    private final String accountNumber; // Immutable account number
    private String holderName;          // Account holder name
    private double balance;             // Encapsulated current balance

    // Constructor clamps initial balance to non-negative
    BankAccount(String accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = Math.max(0, balance);
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    // Concrete deposit method with positive-amount guard
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit must be positive.");
        }
        balance += amount;
    }

    // Concrete withdrawal method preventing overdrafts
    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    // Subclass-specific interest computation
    public abstract double calculateInterest();
}

class SavingsAccount extends BankAccount {
    private static final double ANNUAL_RATE = 0.04; // 4% annual interest rate

    SavingsAccount(String accNo, String holder, double balance) {
        super(accNo, holder, balance);
    }

    @Override
    public double calculateInterest() {
        return getBalance() * ANNUAL_RATE;
    }

    @Override
    public double calculateLoanEligibility() {
        return getBalance() * 5.0; // 5x balance eligibility
    }

    @Override
    public void applyForLoan(double amount) {
        System.out.println("Savings loan request for " + amount
                + " (Max eligible: " + calculateLoanEligibility() + ")");
    }
}

class CurrentAccount extends BankAccount {
    private static final double ANNUAL_RATE = 0.01; // 1% annual interest rate

    CurrentAccount(String accNo, String holder, double balance) {
        super(accNo, holder, balance);
    }

    @Override
    public double calculateInterest() {
        return getBalance() * ANNUAL_RATE;
    }

    @Override
    public double calculateLoanEligibility() {
        return getBalance() * 8.0; // 8x balance eligibility
    }

    @Override
    public void applyForLoan(double amount) {
        System.out.println("Current OD/loan request for " + amount
                + " (Max eligible: " + calculateLoanEligibility() + ")");
    }
}

public class BankingSystem {
    public static void main(String[] args) {
        // Polymorphic account collection
        List<BankAccount> accounts = new ArrayList<>();
        accounts.add(new SavingsAccount("SB-101", "Karthick Raja", 50000.0));
        accounts.add(new CurrentAccount("CA-201", "PatchPilot Labs", 200000.0));

        // Perform transactions and polymorphic interest/loan checks
        for (BankAccount acc : accounts) {
            acc.deposit(5000.0);
            acc.withdraw(2000.0);
            System.out.println(acc.getAccountNumber()
                    + " | Holder: " + acc.getHolderName()
                    + " | Balance: " + acc.getBalance()
                    + " | Interest: " + acc.calculateInterest());
            acc.applyForLoan(150000.0);
        }
    }
}
