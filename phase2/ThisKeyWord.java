// package phase2;

class AuditLogger {
    // Helper method that accepts the current BankAccount object
    static void log(BankAccount account) {
        System.out.println("[LOG] " + account.holder + " -> Balance: ₹" + account.balance);
    }
}

class BankAccount {
    String holder;
    double balance;

    // Default-style constructor
    BankAccount(String holder) {
        // CASE 2: Constructor chaining with this(...)
        // Must be the VERY FIRST statement in the constructor
        this(holder, 0.0);
    }

    // Parameterized constructor
    BankAccount(String holder, double balance) {
        // CASE 1: Resolve naming conflict between field and parameter
        this.holder = holder;
        this.balance = balance;
    }

    // Fluent API method: deposits money and returns 'this'
    BankAccount deposit(double amount) {
        this.balance += amount;
        return this; // CASE 3a: Returning the current object for method chaining
    }

    // Helper-method call: passes 'this' as an argument
    BankAccount saveLog() {
        AuditLogger.log(this); // CASE 3b: Passing the current object to a helper method
        return this;           // Allows chaining to continue
    }
}

public class ThisKeyWord {
    public static void main(String[] args) {
        // Calls BankAccount(String) -> chains to BankAccount(String, double)
        BankAccount acc = new BankAccount("Aarav");

        // Fluent chaining enabled by returning 'this'
        acc.deposit(1000)
           .deposit(500)
           .saveLog();  // method chaining (the style used in fluent APIs).
    }
}