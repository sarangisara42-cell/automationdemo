package Abtraction;
 import java.util.Scanner;
interface Bank{
	void accountDetails();
	void deposit();
	void withdraw();
}
class SBI implements Bank{
int accNo;
String name;
double balance = 0;

Scanner sc = new Scanner(System.in);

// Account details
public void accountDetails() {
    System.out.print("Enter Account Number: ");
    accNo = sc.nextInt();

    System.out.print("Enter Account Holder Name: ");
    name = sc.next();

    System.out.println("Account Created Successfully");
    System.out.println("----------------------------");
}

// Deposit method
public void deposit() {
    System.out.print("Enter Deposit Amount: ");
    double amount = sc.nextDouble();

    balance = balance + amount;
    System.out.println("Deposited Amount : " + amount);
    System.out.println("Current Balance  : " + balance);
    System.out.println("----------------------------");
}

// Withdraw method
public void withdraw() {
    System.out.print("Enter Withdraw Amount: ");
    double amount = sc.nextDouble();

    if (amount <= balance) {
        balance = balance - amount;
        System.out.println("Withdrawn Amount : " + amount);
    } else {
        System.out.println("Insufficient Balance");
    }

    System.out.println("Current Balance : " + balance);
    System.out.println("----------------------------");
}
}
public class bankPgMain {

	public static void main(String[] args) {
		SBI sbi = new SBI();

        sbi.accountDetails();
        sbi.deposit();
        sbi.withdraw();
        sbi.withdraw();
    }
}
	
		  
		       