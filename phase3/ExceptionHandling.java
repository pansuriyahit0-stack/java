
// Everything that can thrown in java extends Throwable
// Exception : Conditions program can chack and recover from it

// Two types of exception
// 1.checked exception(Chacked at compile time): Java forces you to handle them with try-catch or declare them with throws e.g., IOException, SQLException, CloneNotSupportedException 
// 2.Unchecked exception(Occure at run time): Subclass of runtime exception. they represent the programming bugs e.g., NullPointerException, ArithmeticException, ArrayIndexOutOfBoundsException

// The 5 Keywords of Exception Handling
// try: Wraps risky code that might throw an exception.

// catch: Handles a specific exception if it occurs.

// finally: Always runs (whether an exception occurred or not)—usually for cleanup.

// throw: Manually throws an exception yourself inside a method.

// throws: Declares in the method signature that the method might pass a checked exception to its caller.

// try-with-resources: Automatically closes resources like Scanner or file streams without needing a manual finally block:
// try (java.util.Scanner sc = new java.util.Scanner(System.in)) {
//     int n = sc.nextInt();
//     System.out.println("You entered: " + n);
// }


// Creating custom exception

import java.util.InputMismatchException;

class InsufficientBalanceException extends Exception{
    public InsufficientBalanceException(String message){
        super(message);
    }
}



class BankAccount{
    private double balance;
    BankAccount(double balance){
        this.balance = balance;
    }
    public void withdraw(double amount) throws InsufficientBalanceException{
        if(amount>balance) {
            throw new InsufficientBalanceException("Requested ₹" + amount + ", available ₹" + balance);
        }
        balance-=amount;
        System.out.println("Withdeawn "+amount+" .Remaining "+balance+".");
    }
    public String toString(){
        return "BankAccount current balance: "+balance;
    }
}

public class ExceptionHandling {
    public static void main(String[] arg){
        double balance = 5000;
        BankAccount account = new BankAccount(balance);
        try(java.util.Scanner sc = new java.util.Scanner(System.in)){
            double amount;
            amount = sc.nextDouble();
            account.withdraw(amount);
        }
        //Catches multiple unrelated exceptions in one catch block using |, avoiding duplicate handling code.
        //Don't: Put a parent and child exception together (e.g., ArithmeticException | Exception causes a compile error), and don't try to reassign e inside the block (e = ...; is illegal because e is implicitly final).    
        catch(InsufficientBalanceException | InputMismatchException e){
            System.out.println("This is executed: ");
            System.out.println(e);
        }
        finally{
            System.out.println(account);
        }
    }    
}
