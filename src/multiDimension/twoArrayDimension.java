package multiDimension;
import java.util.Scanner;


public class twoArrayDimension {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        // Declare 2x2 array
	        int[][] arr = new int[2][2];

	        // Input values
	        System.out.println("Enter 4 elements for 2x2 array:");
	        for (int i = 0; i < 2; i++) {
	            for (int j = 0; j < 2; j++) {
	                System.out.print("Element [" + i + "][" + j + "]: ");
	                arr[i][j] = sc.nextInt();
	            }
	        }
	        System.out.println("\n2x2 Matrix:");
	        for (int i = 0; i < 2; i++) {
	            for (int j = 0; j < 2; j++) {
	                System.out.print(arr[i][j] + " ");
	            }
	            System.out.println();
	        }

	        sc.close();
	    }
	}
