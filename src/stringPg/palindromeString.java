package stringPg;
import java.util.Scanner;
public class palindromeString {

	public static void main(String[] args) {
		   Scanner sc = new Scanner(System.in);
	        System.out.print("Enter a string: ");
	        String str = sc.next();

	        String reverse = "";

	        // Reverse the string
	        for (int i = str.length() - 1; i >= 0; i--) {
	            reverse = reverse + str.charAt(i);
	        }

	        System.out.println("Reverse String: " + reverse);

	        // Check palindrome
	        if (str.equals(reverse)) {
	            System.out.println("Palindrome String");
	        } else {
	            System.out.println("Not a Palindrome String");
	        }
	    }
	}
		
	