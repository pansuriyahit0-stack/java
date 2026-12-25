// final keyword is used to restrict the user. The keyword can be used in many context.
// 1. final variable: Once a final variable is assigned, it cannot be changed.
// 2. final method: A final method cannot be overridden by subclasses.
// 3. final class: A final class cannot be subclassed. This is useful when creating immutable classes or when you want to prevent inheritance for security reasons.

// example 
final class FinalKeywordExample {
    // Final variable
    final int MAX_BALANCE = 100000;

    // Final method
    final void displayMaxBalance() {
        System.out.println("Maximum Balance: " + MAX_BALANCE);
    }
    // now this method cannot be overridden because it is declared as final.
    // but it can be overloaded in the same class or in a subclass.
}// now this class cannot be extended because it is declared as final.

public class FinalKeyword {
    public static void main(String[] args) {
        FinalKeywordExample example = new FinalKeywordExample();
        example.displayMaxBalance();
        // example.MAX_BALANCE = 200000; // Compilation Error! Cannot change final variable
    }
}
