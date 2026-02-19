package multiDimension;
import java.util.Scanner;
public class valuesStore {

	public static void main(String[] args) {
		
		        Scanner sc = new Scanner(System.in);

		        // Declare 2x3 array
		        int[][] a = new int[2][3];

		        // Store values using nested for loop
		        System.out.println("Enter values for 2x3 array:");
		        for (int i = 0; i < 2; i++) {
		            for (int j = 0; j < 3; j++) {
		                System.out.print("Enter value [" + i + "][" + j + "]: ");
		                a[i][j] = sc.nextInt();
		            }
		        }

		        // Display values using nested for loop
		        System.out.println("\nStored 2D Array:");
		        for (int i = 0; i < 2; i++) {
		            for (int j = 0; j < 3; j++) {
		                System.out.print(a[i][j] + " ");
		            }
		            System.out.println();
		        }

		        sc.close();
		    }
		}



	


