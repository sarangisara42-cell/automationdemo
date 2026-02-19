package singleArray;
import java.util.Scanner;
public class basicArraypg {

	public static void main(String[] args) {
		
		 Scanner sc = new Scanner(System.in);

	        int[] arr = new int[3];

	        System.out.println("Enter 3 elements:");
	        for (int i = 0; i < arr.length; i++) {
	            arr[i] = sc.nextInt();   // storing elements
	        }

	        System.out.println("Stored elements:");
	        for (int i = 0; i < arr.length; i++) {
	            System.out.print(arr[i] + " ");
	        }

	        sc.close();
	    }
	}
