package TaskJava1;
import java.util.Scanner;

public class reverseTask4 {

	public static void main(String[] args) {
		// reverseString
		  Scanner sc = new Scanner(System.in);

	        System.out.print("Enter a string: ");
	        String str = sc.nextLine();

	        String rev = "";

	        for (int i = str.length() - 1; i >= 0; i--) {
	            rev = rev + str.charAt(i);
	        }

	        System.out.println("Reversed string: " + rev);
	    }
	}

