package ControlStructure;

import java.util.Scanner;

public class ScannerReverseNum {

	public static void main(String[] args) {
		// reverse num
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter limit:");
		int n=sc.nextInt();
		int i=1;
		while(i<=n) {
			System.out.println(i);
			i++;
		
		}
		System.out.print("Enter number to reverse:");
		int num=sc.nextInt();
		int rem,rev=0;
		while(num>0) {
			rem=num%10;
			rev=rev * 10+rem;
			num =num /10;
			
		}
System.out.println("Reversed number=" + rev);
	}

}
