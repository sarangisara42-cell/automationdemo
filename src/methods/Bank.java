package methods;
import java.util.Scanner;
public class Bank {

	 // Instance variables
    String name;
    double balance;
    String branch;

    // Display method
    void display() {
        System.out.println("Account Holder Name : " + name);
        System.out.println("Balance             : " + balance);
        System.out.println("Branch              : " + branch);
        System.out.println("----------------------------");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Object 1
        Bank acc1 = new Bank();
        System.out.println("Enter details for Account 1");
        System.out.print("Enter Name: ");
        acc1.name = sc.next();
        System.out.print("Enter Balance: ");
        acc1.balance = sc.nextDouble();
        System.out.print("Enter Branch: ");
        acc1.branch = sc.next();
        acc1.display();

        // Object 2
        Bank acc2 = new Bank();
        System.out.println("Enter details for Account 2");
        System.out.print("Enter Name: ");
        acc2.name = sc.next();
        System.out.print("Enter Balance: ");
        acc2.balance = sc.nextDouble();
        System.out.print("Enter Branch: ");
        acc2.branch = sc.next();
        acc2.display();

        sc.close();
    }
}