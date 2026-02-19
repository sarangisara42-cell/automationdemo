package singleArray;
import java.util.Scanner;
public class sumAverageArray {

	public static void main(String[] args) {
		  Scanner sc = new Scanner(System.in);

	        System.out.print("Enter array size: ");
	        int size = sc.nextInt();

	        int[] num = new int[size];
	        int sum = 0;

	        System.out.println("Enter " + size + " numbers:");

	        for (int i = 0; i < size; i++) {
	            num[i] = sc.nextInt();
	            sum = sum + num[i];
	        }

	        double average = (double) sum / size;

	        System.out.println("Sum = " + sum);
	        System.out.println("Average = " + average);

	        sc.close();
	    }
	}