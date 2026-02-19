package Constructor;

import java.util.Scanner;

public class Vowels{
	 String str;
	    int count = 0;

	    // Constructor
	    Vowels(String s) {
	        str = s.toLowerCase();

	        for (int i = 0; i < str.length(); i++) {
	            char ch = str.charAt(i);

	            if (ch == 'a' || ch == 'e' || ch == 'i'
	                    || ch == 'o' || ch == 'u') {
	                count++;
	            }
	        }
	    }

	    // Display method
	    void display() {
	        System.out.println("Total vowels: " + count);
	    }

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter a string: ");
	        String input = sc.nextLine();

	        // Object creation (constructor called)
	        Vowels vc = new Vowels(input);
	        vc.display();
	    }
	}
