import java.util.Objects;
// package phase2;
// Core Object class methods
/*
1. toString(): Returns a string representation of the object. By default, it returns the class name followed by the object's hash code. Override this method to provide meaningful information about the object.
2. equals(Object obj): Compares the current object with another object for equality. By default, it checks for reference equality (i.e., whether both references point to the same object). Override this method to define custom equality logic based on object state.
3. hashCode(): Returns an integer hash code for the object. This is used in hashing data structures like HashMap and HashSet. When you override equals(), you should also override hashCode() to maintain the general contract for the hashCode method, which states that equal objects must have equal hash codes. 
4. getClass(): Returns the runtime class of the object. This can be useful for reflection and type checking.
5. clone(): Creates and returns a copy of the object. The class must implement the Cloneable interface, and you should override this method to customize the cloning behavior.

*/

// Most Important clone method:

// ----------------------- Simple assignment vs .clone() --------------------------

// Simple assignment className newObj = oldObj; // Both references point to the same object in memory. Changes made through one reference will affect the other.

// Using clone() className newObj = (className) oldObj.clone(); // Creates a new object in memory with the same state as the original. Changes made to one object do not affect the other. but Arrays are ate same memory location so if we change array in one object it will reflect in other object as well. So we need to implement deep copy for that.

// How to use clone() method in our own class?
// 1. Implement the Cloneable interface in your class.
// 2. Override the clone() method from the Object class. Inside this method, call super.clone() to create a shallow copy of the object. If your class contains mutable objects (like arrays or collections), you may need to perform a deep copy by creating new instances of those mutable objects and copying their contents.


interface Cloneable {
    // Marker interface to indicate that a class supports cloning

}

class BankAccount implements Cloneable {
    private String accountHolder;
    private double balance;

    BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "BankAccount{" +
                "accountHolder='" + accountHolder + '\'' +
                ", balance=" + balance +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        BankAccount that = (BankAccount) obj;
        return Double.compare(that.balance, balance) == 0 &&
                accountHolder.equals(that.accountHolder);
    }


    @Override
    public int hashCode() {
        return Objects.hash(accountHolder, balance);
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone(); // Default shallow copy
    }
}


public class ObjectClassMethods {
    public static void main(String[] args) {
        // Create two BankAccount objects
        BankAccount account1 = new BankAccount("Alice", 1000);
        BankAccount account2 = new BankAccount("Bob", 2000);

        // Demonstrate toString()
        System.out.println(account1.toString()); // Default toString() output
        System.out.println(account2.toString());
        System.out.println(account1);// same as toString();

        // Demonstrate equals()
        System.out.println("Are accounts equal? " + account1.equals(account2));

        // Demonstrate hashCode()
        System.out.println("Hash code of account1: " + account1.hashCode());
        System.out.println("Hash code of account2: " + account2.hashCode());

        // Demonstrate getClass()
        System.out.println("Class of account1: " + account1.getClass().getName());
        System.out.println("Class of account2: " + account2.getClass().getName());

        // Demonstrate clone() - Note: This requires implementing Cloneable and overriding clone() in BankAccount
        try {
            BankAccount clonedAccount = (BankAccount) account1.clone();
            System.out.println("Cloned Account: " + clonedAccount.toString());
        } catch (CloneNotSupportedException e) {
            System.out.println("Cloning not supported for BankAccount.");
        }
    }   
}