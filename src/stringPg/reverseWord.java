package stringPg;

import java.util.Scanner;

public class reverseWord {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);

		        System.out.println("Enter a sentence:");
		        String input = sc.nextLine();

		        // Split sentence into words
		        String[] words = input.split(" ");

		        // Print words in reverse order
		        for (int i = words.length - 1; i >= 0; i--) {
		            System.out.print(words[i] + " ");
		        }
		    }
		}
