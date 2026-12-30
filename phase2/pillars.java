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
    
    // Hear this two members are private and can be accessed only through the methods of this class. This is data hiding.
    // We can make it protected so derived class can access it but other classes can't access it. This is also data hiding.
    BankAccount(String accountHolder) {
        this.accountHolder = accountHolder;
    }
    BankAccount(String accountHolder, double balance) {
        this(accountHolder); // Constructor chaining to initialize accountHolder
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
    public void applyInterest() {
        balance = balance * 2 / 100;
    }
}

// 2.inheritance
// Inheritance is a mechanism wherein a new class is derived from an existing class.
// to derive a new class from an existing class, the new class (derived class) inherits the properties and behaviors of the existing class (base class).
// extends keyword is used to inherit the properties and behaviors of the base class into the derived class.
// private members of the base class are not inherited by the derived class. They can be accessed only through the public or protected methods of the base class.
// static members of the base class are not inherited by the derived class. They can be accessed only through the class name of the base class.

class SavingsAccount extends BankAccount {
    private double interestRate;

    SavingsAccount(String accountHolder, double balance, double interestRate) {
        super(accountHolder, balance); // Call the constructor of the base class
        this.interestRate = interestRate;
    }
    @Override // This annotation indicates that the method is overriding a method from the superclass.
    public void applyInterest() {
        double interest = getBalance() * interestRate / 100;
        deposit(interest);// Use the deposit method from the base class to add interest
    }
}

// use of super keyword to access the members of the base class from the derived class.


// ---------------------------- Type of inheritance in java ----------------------------

// 1.Single Inheritance: A class inherits from one superclass.
// 2.Multiple Inheritance: A class inherits from multiple superclasses (not supported in java).
// 3.Multilevel Inheritance: A class inherits from a superclass, which in turn inherits from another superclass.
// 4.Hierarchical Inheritance: Multiple classes inherit from a single superclass.
// 5.Hybrid Inheritance: A combination of two or more types of inheritance (not supported in java).

// issue with multiple inheritance and hybrid inheritance in java is that if two superclasses have a method with the same signature, then the derived class will not know which method to call. This is known as Diamond Problem.

// ---------------------------------- Polymorphism -------------------------------------

// 3.Polymorphism
// Polymorphism is the ability of an object to take on many forms.
// In java, polymorphism is mainly divided into two types:
// 1. Compile-time polymorphism (Static polymorphism): Method overloading is an example of compile-time polymorphism. It occurs when multiple methods in the same class have the same name but different parameters (different type or number of parameters).
// 

// 2. Runtime polymorphism (Dynamic polymorphism): Method overriding is an example of runtime polymorphism. It occurs when a subclass provides a specific implementation of a method that is already defined in its superclass. The method to be called is determined at runtime based on the object type.

// use of runtime polymorphism is that it allows us to write more flexible and reusable code. We can define a method in the superclass and override it in the subclass to provide specific behavior for different types of objects. This allows us to write code that can work with different types of objects without knowing their exact type at compile time.

// object of superclass can refer to the object of subclass. This is known as upcasting. Upcasting allows us to treat objects of different subclasses as objects of the superclass, enabling polymorphic behavior.

// for example in above example we can create an object of BankAccount class and assign it to an object of SavingsAccount class. This allows us to call the methods of BankAccount class on the SavingsAccount object, enabling polymorphic behavior.       

// syntex BankAccount account = new SavingsAccount("John Doe", 1000, 5); // Upcasting
// Downcasting is not possible in java.

// 4.Abstraction 
// Abstraction is the process of hiding the implementation details and showing only the functionality to the user


// --------------------------- Abstract Class vs Interface ---------------------------


// In java, abstraction is achieved using abstract classes and interfaces.
// abstract class: abstract class is a class that cannot be instantiated and may contain abstract methods (methods without a body) that must be implemented by subclasses. An interface is a reference type in java that can contain only abstract methods, default methods, static methods, and constant variables. A class can implement multiple interfaces, allowing for multiple inheritance of behavior.

// ------- Concrete Class and Concrete Method -------

// concrete class: A concrete class is a class that can be instantiated and may contain both abstract and non-abstract methods. A concrete class provides implementations for all the abstract methods inherited from its abstract superclass or interfaces.

// concrete method: A method that has a body and provides an implementation for the behavior defined by the method signature


// --------------------------- Interface vs Abstract Class ---------------------------


// interface: A blueprint for a class that can contain only abstract methods, default methods, static methods, and constant variables.

// concrete method in interface: A default method in an interface is a concrete method that provides a default implementation for the behavior defined by the method signature. It allows interfaces to have methods with implementations, enabling code reuse and backward compatibility.
// example of concrete method in interface
// interface Drawable {
//     void draw(); // abstract method
//     default void print() { // concrete method
//         System.out.println("Drawing...");
//     }
// }

// all the members of interface are public by default. We can not make them private or protected. But we can make them private in java 9 and above. 
// java 9 or above version provide facility to write inside interface's private, static and default methods. Private methods are used to share code between default and static methods in the interface. Static methods are used to provide utility methods that can be called without creating an instance of the interface. Default methods are used to provide a default implementation for the behavior defined by the method signature, allowing interfaces to have methods with implementations, enabling code reuse and backward compatibility.

//for example
// interface Logger {
//     default void logInfo(String message) {
//         log("INFO", message);
//     }

//     default void logError(String message) {
//         log("ERROR", message);
//     }

//     // Private helper method: ONLY visible inside Logger
//     private void log(String level, String message) {
//         System.out.println("[" + level + "] " + message);
//     }

//     // Private static helper method: can be called by static methods too
//     static void showVersion() {
//         printHeader();
//         System.out.println("Logger v1.0");
//     }

//     private static void printHeader() {
//         System.out.println("--- System Logger ---");
//     }
// }

// Runtime polymorphism is also be possible in case of class inharited from interfact 
// For example: Interfacename obj = new Classname(); // Upcasting

public class pillars {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("John Doe", 1000);
        account.deposit(500);
        account.displayBalance(); // Output: Your balance is 1500.0

        SavingsAccount savingsAccount = new SavingsAccount("Jane Doe", 2000, 5);
        savingsAccount.applyInterest();
        savingsAccount.displayBalance(); // Output: Your balance is 2100.0

        // Upcasting example
        BankAccount upcastedAccount = new SavingsAccount("Alice", 3000, 3);
        upcastedAccount.deposit(500);
        upcastedAccount.displayBalance(); // Output: Your balance is 3500.0
        upcastedAccount.applyInterest(); 
        // Hear upcastedAccount.applyInterest() call method of sevingsAccount class because applyInterest() is overridden in SavingsAccount class. 

        // If we not override applyInterest() method in SavingsAccount class then upcastedAccount.applyInterest() call method of BankAccount class because upcastedAccount is reference of BankAccount class.

        // If apply Interest() method not define in BankAccount class then upcastedAccount.applyInterest() will give compilation error because applyInterest() method is not defined in BankAccount class. even though it is defined in SavingsAccount class because upcastedAccount is reference of BankAccount class. 

        // write code for add two number


    }
}