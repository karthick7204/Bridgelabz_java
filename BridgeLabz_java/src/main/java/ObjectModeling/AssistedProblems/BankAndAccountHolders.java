package main.java.ObjectModeling.AssistedProblems;

import java.util.ArrayList;
import java.util.List;

class Bank{
    private final String bankName;
    // Association: Bank tracks affiliated customers and opened accounts
    private final List<Customer> customerList;
    private final List<Account> accountsList;

    Bank(String bankName){
        this.bankName = bankName;
        this.customerList = new ArrayList<>();
        this.accountsList = new ArrayList<>();
    }
    public String getBankName() {
        return bankName;
    }
    public Account openAccount(Object customerObj, String accountNumber, int initialDeposit) {
        if (!(customerObj instanceof Customer)) {
            System.out.println("Cannot open account: target is not a valid Customer.");
            return null;
        }

        Customer customer = (Customer) customerObj;
        Account account = new Account(accountNumber,initialDeposit,this,customer);
        if (!customerList.contains(customer)) {
            customerList.add(customer);
        }
        accountsList.add(account);
        customer.linkAccount(account);

        return account;
    }

    public void displayBankSummary() {
        System.out.println("Bank: " + bankName
                + " | Customers: " + customerList.size()
                + " | Accounts: " + accountsList.size());
    }

}


class Account{
    private String accountNumber;
    private int balance;
    Bank bank;
    Customer customer;

    Account(String accountNumber, int initialDeposit, Bank bank, Customer customer){
         this.accountNumber = accountNumber;
         this.balance = initialDeposit;
         this.bank = bank;
         this.customer = customer;
    }
    public String getAccountNumber() {
        return accountNumber;
    }

    public Bank getBank() {
        return bank;
    }

    public Customer getOwner() {
        return customer;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive.");
        }
        this.balance += amount;
    }
}


class Customer {
    String customerId;
    String Name;

    public List<Account> accountList;

    Customer(String customerId, String Name) {
        this.customerId = customerId;
        this.Name = Name;
        this.accountList = new ArrayList<>();
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return Name;
    }

    public void linkAccount(Object obj) {
        if (!(obj instanceof Account)) {
            System.out.println("Skipped: object is not a valid Account instance.");
            return;
        }
        Account account = (Account) obj;
        if (!accountList.contains(account)) {
            accountList.add(account);
        }
    }

    public void viewBalance() {
        System.out.println("Customer: " + Name + " (" + customerId + ")");
        if (accountList.isEmpty()) {
            System.out.println("  No accounts linked.");
            return;
        }

        for (Object item : accountList) {
            if (item instanceof Account) {
                Account account = (Account) item;
                System.out.println("  - Bank: " + account.getBank().getBankName()
                        + " | Account #: " + account.getAccountNumber()
                        + " | Balance: " + account.getBalance());
            }
        }
    }
}


public class BankAndAccountHolders {
    public static void main(String[] args){
        Bank sbi = new Bank("State Bank of India");
        Bank hdfc = new Bank("HDFC Bank");

        Customer karthick = new Customer("cus-1", "Karthick Raja");
        Customer kishore = new Customer("cus-2", "Kishore");

        // Open multiple accounts for Karthick across banks, plus one for Kishore
        Account karthickSbi = sbi.openAccount(karthick, "SBI-1001", 15000);
        Account karthickHdfc = hdfc.openAccount(karthick, "HDFC-9001", 25000);

        sbi.openAccount(kishore, "SBI-1002", 8000);

        // Guard check with a non-Customer object
        sbi.openAccount("Invalid Customer", "SBI-9999", 500);

        // Deposit into one account and inspect balances from the Customer side
        if (karthickSbi instanceof Account) {
            karthickSbi.deposit(5000);
        }

        if (karthickHdfc instanceof Account) {
            karthickHdfc.deposit(2500);
        }

        karthick.viewBalance();
        kishore.viewBalance();

        sbi.displayBankSummary();
        hdfc.displayBankSummary();
    }
}
