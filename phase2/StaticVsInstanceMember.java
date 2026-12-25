// package phase2;

class BankAccount{
    private static String bankName = "State Bank"; // Shared by ALL accounts
    private static int totalAccounts = 0;          // Shared counter
    private String accountHolder;
    private double balance;
    // Static block (runs ONCE when class loads)
    BankAccount(String accountHolder,double balance){
        this.accountHolder = accountHolder;
        this.balance = balance;
    }
    BankAccount(BankAccount acc){
        this.accountHolder = acc.accountHolder;
        this.balance = acc.balance;
    }
    static {
        System.out.println("BankAccount class loaded.");
    }
    // initilizer block called every time when new object is created
    {
        totalAccounts++;
    }
    public void deposit(double amount){
        balance += amount;
    }
    public void displayBalance(){
        System.out.println("Your balance is "+balance);
    }
    // Static method: belongs to the class, called via BankAccount.showBankStats()
    public static void showBankStats() {
        System.out.println(bankName + " | Total Accounts: " + totalAccounts);
        // System.out.println(balance); // Compilation Error! Can't access instance field
    }
    public static int getTotalAccount(){
        return totalAccounts;
    }
}
// instance member belongs to each indevidual object of that class
// static member belongs to class itself not to any object one shared copy for each instance of class
//Static variables: Counters or shared configuration (e.g., bankName or totalAccounts).

// Static methods: Utility/helper methods that don't need an object's instance fields. They cannot directly access non-static fields or use this.

// Static blocks: Run once when the class is first loaded into memory, useful for initializing static data. 
/*

*/
public class StaticVsInstanceMember {
    public static void main(String[] args) {
        BankAccount person1 = new BankAccount("Hit", 2000);
        // BankAccount person2 = person1; shallow copy
        BankAccount person2 = new BankAccount(person1);
        person1.deposit(1000);
        person1.displayBalance();
        person2.displayBalance();
        System.out.println(BankAccount.getTotalAccount());
    }
}
