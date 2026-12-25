// In java there are four pillars
// 1.Encapsulation
// 2.Abstraction
// 3.Inheritance
// 4.Polymorphism

// 1.Encapsulation
// Encapsulation is the process of wrapping data and code together as a single unit.
// In encapsulation, the variables of a class will be hidden from other classes, and can be accessed only through the methods of their current class.
// Therefore, it is also known as data hiding.
// Example of Encapsulation
class BankAccount {
    private String accountHolder;
    private double balance;

    BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public void setBalance(double balance) {
        if(balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Balance cannot be negative.");
        }
    }
    public double getBalance() {
        return balance;
    }
    public void deposit(double amount) {
        balance += amount;
    }

    public void displayBalance() {
        System.out.println("Your balance is " + balance);
    }
    public String getAccountHolder(){
        return accountHolder;
    }
}

// 2.inheritance
// Inheritance is a mechanism wherein a new class is derived from an existing class.
// to derive a new class from an existing class, the new class (derived class) inherits the properties and behaviors of the existing class (base class).
// extends keyword is used to inherit the properties and behaviors of the base class into the derived class.

class SavingsAccount extends BankAccount {
    private double interestRate;

    SavingsAccount(String accountHolder, double balance, double interestRate) {
        super(accountHolder, balance); // Call the constructor of the base class
        this.interestRate = interestRate;
    }

    public void applyInterest() {
        double interest = getBalance() * interestRate / 100;
        deposit(interest);// Use the deposit method from the base class to add interest
    }
}
// use of super keyword to access the members of the base class from the derived class.

// Type of inheritance in java
// 1.Single Inheritance: A class inherits from one superclass.
// 2.Multiple Inheritance: A class inherits from multiple superclasses (not supported in java).
// 3.Multilevel Inheritance: A class inherits from a superclass, which in turn inherits from another superclass.
// 4.Hierarchical Inheritance: Multiple classes inherit from a single superclass.
// 5.Hybrid Inheritance: A combination of two or more types of inheritance (not supported in java).

// issue with multiple inheritance and hybrid inheritance in java is that if two superclasses have a method with the same signature, then the derived class will not know which method to call. This is known as Diamond Problem.

