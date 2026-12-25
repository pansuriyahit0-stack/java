// package phase2;

// A package is simply a folder/namespace that groups related classes together, prevents naming conflicts (so you can have two different User classes in different packages), and controls access.
/*
1. Other Uses of Packages (Besides default / Package-Private Access)
Logical Organization (Grouping Related Code):
In a real application with hundreds of classes, dumping everything into one folder becomes unmanageable. Packages let you group classes by feature or layer:

com.mybank.models → Account, Customer, Transaction

com.mybank.services → PaymentService, LoanService

com.mybank.utils → DateHelper, ValidationUtil

Encapsulation at the Module/Project Level:
Packages help you separate internal helper classes (kept package-private so outsiders can't touch them) from the public classes that other parts of your app are meant to use.

Easier Searching, Maintenance, and Reuse:
When you need to update how payments work, you know to look inside com.mybank.services instead of scanning the entire project. You can also easily share or export a specific package (like a utility library) into another project.

Controlling protected Access:
Besides default (package-private), packages also interact with protected—a protected member is accessible to every class in the same package, plus subclasses in other packages.
*/
public class package_ {
    public static void main(String[] args) {
        
    }
}
