package main.java.StaticFinalKeywordsAndInstanceOperator.Level1;


class BankAccount{
    static String bankName = "sbi bank";
    static int totalAccounts;

    final int accountNumber;

    String accountHolderName;

    BankAccount(int accountNumber,String accountHolderName){
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        totalAccounts++;
    }

    public static void getTotalStudents(){
        System.out.println("total accounts: "+totalAccounts);
    }
    void displayAccountDetails(){
        System.out.println("Bank: " + bankName
                + " | Account Holder: " + accountHolderName
                + " | Account Number: " + accountNumber);
    }

}
public class BankAccountSystem {

    public static void printIfBankAccount(Object obj){
        if(obj instanceof BankAccount){
            BankAccount account = (BankAccount) obj;
            account.displayAccountDetails();
        }else{
            System.out.println("Provided object is not an instance of BankAccount.");        }
    }
    public static void main(String[] args){
          BankAccount account1 = new BankAccount(78888,"karthick");
          printIfBankAccount(account1);
          BankAccount account2 = new BankAccount(66666,"rajesh");
          printIfBankAccount(account2);

          printIfBankAccount("not an account");


          BankAccount.getTotalStudents();
    }
}
