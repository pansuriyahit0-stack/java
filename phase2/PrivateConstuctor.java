/**
 * ============================================================================
 * JAVA REFERENCE NOTE: `final` Object References & `private` Constructors
 * ============================================================================
 * Quick summary:
 * 1. `final` on an object reference locks the POINTER (memory address),
 *    NOT the object's internal data on the heap.
 * 2. `private` constructor blocks `new ClassName()` from OUTSIDE the class,
 *    but a `static` method INSIDE the SAME class CAN still call it via `new`.
 */

// ----------------------------------------------------------------------------
// 1. `final` OBJECT REFERENCE (Mutable object with locked reference)
// ----------------------------------------------------------------------------
class MutableBankAccount {
    String accountHolder;
    double balance;

    MutableBankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    void deposit(double amount) {
        this.balance += amount;
    }
}

// ----------------------------------------------------------------------------
// 2. TRUE IMMUTABILITY (Even internal fields cannot be changed)
//    - Class is `final` (cannot be subclassed)
//    - All fields are `private final` (assigned once, no setters)
// ----------------------------------------------------------------------------
final class ImmutableBankAccount {
    private final String accountHolder;
    private final double balance;

    ImmutableBankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public String getAccountHolder() { return accountHolder; }
    public double getBalance() { return balance; }
}

// ----------------------------------------------------------------------------
// 3. `private` CONSTRUCTOR — Use Case 
//    - Only ONE instance can exist in the entire application.
//    - `static` method inside the SAME class calls the `private` constructor.
// ----------------------------------------------------------------------------
class DatabaseConnection {
    // Single shared instance held inside the class
    private static final DatabaseConnection INSTANCE = new DatabaseConnection();

    // Private constructor: blocks `new DatabaseConnection()` from outside
    private DatabaseConnection() {
        System.out.println("Database connected!");
    }

    // Public static accessor returns the same single object every time
    public static DatabaseConnection getInstance() {
        return INSTANCE;
    }
}

// ----------------------------------------------------------------------------
// 4. `private` CONSTRUCTOR — Use Case B: Utility / Helper Class
//    - Class only contains `static` methods/constants (like java.lang.Math).
//    - Private constructor stops anyone from creating useless instances.
// ----------------------------------------------------------------------------
final class MathUtils {
    private MathUtils() {
        // Prevent instantiation
    }

    public static int add(int a, int b) {
        return a + b;
    }
}

// ----------------------------------------------------------------------------
// 5. `private` CONSTRUCTOR — Use Case C: Static Factory Method
//    - Static method in the SAME class CAN call the non-static private
//      constructor using `new` (for validation & readable creation).
// ----------------------------------------------------------------------------
class ControlledBankAccount {
    private final String accountHolder;
    private final double balance;

    // Private (non-static) constructor
    private ControlledBankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    // Static factory method inside the SAME class -> ALLOWED to call `new`
    public static ControlledBankAccount createWithInitialDeposit(String name, double amount) {
        if (amount < 500) {
            throw new IllegalArgumentException("Minimum deposit is ₹500");
        }
        return new ControlledBankAccount(name, amount);
    }

    @Override
    public String toString() {
        return accountHolder + " : ₹" + balance;
    }
}

// ----------------------------------------------------------------------------
// MAIN: Runnable Demo
// ----------------------------------------------------------------------------
public class PrivateConstuctor {
    public static void main(String[] args) {

        // --- Test 1: `final` object reference ---
        final MutableBankAccount acc = new MutableBankAccount("Hit", 5000);

        // ALLOWED: Modifying fields or calling mutating methods inside the object
        acc.balance = 8000;
        acc.accountHolder = "Hit Patel";
        acc.deposit(500);
        System.out.println(acc.accountHolder + ": ₹" + acc.balance); // Hit Patel: ₹8500.0

        // NOT ALLOWED (compile errors):
        // acc = new MutableBankAccount("Aarav", 2000); // Cannot reassign a final reference
        // acc = null;                                  // Cannot point a final reference to null

        // --- Test 2: Singleton (`private` constructor + `static` getter) ---
        // DatabaseConnection db = new DatabaseConnection(); // Compile Error!
        DatabaseConnection db1 = DatabaseConnection.getInstance();
        DatabaseConnection db2 = DatabaseConnection.getInstance();
        System.out.println("Same singleton instance? " + (db1 == db2)); // true

        // --- Test 3: Utility class (`private` constructor) ---
        // MathUtils mu = new MathUtils(); // Compile Error!
        System.out.println("MathUtils.add: " + MathUtils.add(10, 20)); // 30

        // --- Test 4: Static Factory Method (`static` calling `private` constructor) ---
        // ControlledBankAccount c = new ControlledBankAccount("Hit", 1000); // Compile Error!
        ControlledBankAccount safeAcc = ControlledBankAccount.createWithInitialDeposit("Hit", 1000);
        System.out.println("Factory created: " + safeAcc); // Hit : ₹1000.0
    }
}