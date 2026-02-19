package TaskJava1;
import java.util.Scanner;
public class factorialNumTask2 {

	public static void main(String[] args) {
		// Factorial number
		
	
		        Scanner sc = new Scanner(System.in);

		        System.out.print("Enter a number: ");
		        int num = sc.nextInt();

		        long fact = 1;

		        for (int i = 1; i <= num; i++) {
		            fact = fact * i;
		        }

		        System.out.println("Factorial of " + num + " is: " + fact);
		    }
		}
	


