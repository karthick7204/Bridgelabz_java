package main.java.JavaClassAndObject.level2;
class BankAccount{
    String accountHolder;
    int accountNumber;
    int balance;

    BankAccount(String accountHolder,int accountNumber,int balance){
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    void deposit(int amount){
        if(amount >0){
            balance += amount;
        }else{
            System.out.println("invalid amount");
        }
    }
    void Withdraw(int amount){
        if(balance >= amount && amount > 0){
            balance -= amount;
        }
    }
    void displayCurrentBalance(){
        System.out.println("current amount: "+balance);
    }
}
public class AtmSimulation {
    public static void main(String[] args) {
       BankAccount account1 = new BankAccount("karthick",78999,10);
       account1.deposit(2);
       account1.Withdraw(3);
       account1.displayCurrentBalance();
    }
}

