// package phase3;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

// ============================================================================
// 1. CUSTOM CHECKED EXCEPTIONS
//    - Extending Exception makes it a CHECKED exception (compiler forces
//      callers to handle it with try-catch or declare it with throws).
// ============================================================================

class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message); // Stores message inside Throwable
    }
}

// Used for EXCEPTION CHAINING: accepts both a high-level message and the
// original low-level root error (`Throwable cause`).
class TransactionFailedException extends Exception {
    public TransactionFailedException(String message, Throwable cause) {
        super(message, cause); // Preserves the original error!
    }
}

// ============================================================================
// 2. SUPPRESSED EXCEPTIONS (try-with-resources + AutoCloseable)
//    - If an error occurs inside try(...) AND another occurs inside close(),
//      Java keeps the PRIMARY error and attaches the close() error as
//      a SUPPRESSED exception (accessible via e.getSuppressed()).
// ============================================================================

class AuditSession implements AutoCloseable {
    public void logTransfer(double amount) throws Exception {
        throw new Exception("Primary Error: Transfer failed for ₹" + amount);
    }

    @Override
    public void close() throws Exception {
        throw new Exception("Suppressed Error: Failed to flush audit log to disk");
    }
}

// ============================================================================
// 3. EXCEPTION HANDLING WITH METHOD OVERRIDING
//    - Parent's `throws` clause is a PROMISE to callers.
//    - Child can throw: SAME, NARROWER (subclass), or NOTHING.
//    - Child CANNOT throw a BROADER or NEW checked exception.
//    - Unchecked exceptions (RuntimeException) have NO such restriction.
// ============================================================================

class BaseBankAccount {
    protected double balance;

    public BaseBankAccount(double balance) {
        this.balance = balance;
    }

    // Parent promises: worst checked error is IOException
    public void printStatement() throws IOException {
        System.out.println("Printing standard bank statement...");
    }

    // Parent promises: NO checked exceptions at all
    public void checkStatus() {
        System.out.println("Account status: ACTIVE");
    }

    // Core withdraw method with NESTED try-catch & RETHROWING
    public void withdraw(double amount) throws InsufficientBalanceException {
        try {
            if (amount > balance) {
                throw new InsufficientBalanceException(
                    "Requested ₹" + amount + ", available ₹" + balance
                );
            }
            balance -= amount;
            System.out.println("Withdrawn ₹" + amount + ". Remaining: ₹" + balance);

            // NESTED try-catch: SMS failure should NOT cancel a valid withdrawal
            try {
                throw new RuntimeException("SMS gateway temporarily down");
            } catch (RuntimeException smsError) {
                System.out.println("[WARN] Money withdrawn, but SMS failed: " + smsError.getMessage());
            }
        } catch (InsufficientBalanceException e) {
            // Log locally, then RETHROW so the caller still knows withdrawal failed
            System.out.println("[AUDIT LOG] Withdrawal failed locally.");
            throw e;
        }
    }

    // EXCEPTION CHAINING: wraps low-level IOException inside TransactionFailedException
    public void saveReceipt(double amount) throws TransactionFailedException {
        try {
            // Simulating a low-level network/disk error
            throw new IOException("Receipt storage server unreachable");
        } catch (IOException e) {
            // Pass `e` as `cause` so e.getCause() keeps the root reason
            throw new TransactionFailedException(
                "Could not save receipt for ₹" + amount, e
            );
        }
    }

    @Override
    public String toString() {
        return "Current Balance: ₹" + balance;
    }
}

class SavingsAccount extends BaseBankAccount {
    public SavingsAccount(double balance) {
        super(balance);
    }

    // VALID: FileNotFoundException is a subclass (narrower) of IOException
    @Override
    public void printStatement() throws FileNotFoundException {
        System.out.println("Printing savings account statement...");
    }

    // VALID: Parent had no `throws`, child can still throw an UNCHECKED exception
    @Override
    public void checkStatus() throws IllegalStateException {
        System.out.println("Savings account status: ACTIVE (unchecked exception allowed)");
    }

    // INVALID (would cause compile error):
    // @Override
    // public void printStatement() throws Exception {}  // Broader than IOException!
    // @Override
    // public void checkStatus() throws IOException {}   // New checked exception!
}

// ============================================================================
// 4. MAIN CLASS: Demonstrates all 6 concepts together
// ============================================================================

public class ExceptionByGemini {
    public static void main(String[] args) {
        BaseBankAccount account = new SavingsAccount(5000);

        // --- A. Overriding Rules Demo ---
        try {
            account.printStatement();
        } catch (IOException e) {
            // Catches both IOException and its subclass FileNotFoundException
            System.out.println("Statement error: " + e.getMessage());
        }
        account.checkStatus();

        System.out.println("\n--- B. Multi-Catch + try-with-resources + Throwable Methods ---");
        System.out.print("Enter amount to withdraw (try typing text or 9000): ");
        // try-with-resources automatically closes Scanner (no manual finally close needed)
        try (Scanner sc = new Scanner(System.in)) {
            double amount = sc.nextDouble(); // Throws InputMismatchException on text
            account.withdraw(amount);        // Throws InsufficientBalanceException if > balance
        } catch (InsufficientBalanceException | InputMismatchException e) {
            // Multi-catch: unrelated exceptions sharing one handler (`e` is implicitly final)
            System.out.println("1. getMessage(): " + e.getMessage());
            System.out.println("2. toString():   " + e.toString());
            // 3. printStackTrace() is best for developer logs, not end users:
            // e.printStackTrace();
        } finally {
            // Always runs whether an exception happened or not
            System.out.println("Finally block -> " + account);
        }

        System.out.println("\n--- C. Exception Chaining Demo ---");
        try {
            account.saveReceipt(1000);
        } catch (TransactionFailedException e) {
            System.out.println("High-level Error: " + e.getMessage());
            System.out.println("Root Cause:       " + e.getCause().getMessage());
        }

        System.out.println("\n--- D. Suppressed Exceptions Demo ---");
        try (AuditSession session = new AuditSession()) {
            session.logTransfer(5000);
        } catch (Exception e) {
            System.out.println("Caught Primary: " + e.getMessage());
            for (Throwable suppressed : e.getSuppressed()) {
                System.out.println("Attached Suppressed: " + suppressed.getMessage());
            }
        }
    }
}