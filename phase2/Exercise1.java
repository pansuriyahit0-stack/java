// package phase2;

class BankAccount{
    private String accountHolder;
    private double balance;
    BankAccount(String accountHolder,double balance){
        this.accountHolder = accountHolder;
        this.balance = balance;
    }
    BankAccount(BankAccount acc){
        this.accountHolder = acc.accountHolder;
        this.balance = acc.balance;
    }
    public void deposit(double amount){
        balance += amount;
    }
    public void displayBalance(){
        System.out.println("Your balance is "+balance);
    }
}

public class Exercise1 {
    public static void main(String[] args) {
        BankAccount person1 = new BankAccount("Hit", 2000);
        // BankAccount person2 = person1; shallow copy
        BankAccount person2 = new BankAccount(person1);
        person1.deposit(1000);
        person1.displayBalance();
        person2.displayBalance();
    }
    
}
