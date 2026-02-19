package singleArray;
import java.util.Scanner;
public class numDoNotEnter {

	public static void main(String[] args) {
	//int[] num=new int[10];
	//for(int i=0;i<num.length;i++) {
		//num[i]=(i+1)*10;
		//System.out.println(num[i]);
	//}
		  Scanner sc = new Scanner(System.in);
	        int[] num = new int[10];

	        System.out.println("Enter 9 numbers:");

	        for (int i = 0; i < num.length; i++) {
	            num[i] = sc.nextInt();
	        }

	        System.out.println("Array elements are:");
	        for (int i = 0; i < num.length; i++) {
	            System.out.println(num[i]);
	        }

	        sc.close();
	    }
	
	
	}


