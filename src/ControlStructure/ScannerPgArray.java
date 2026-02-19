package ControlStructure;

import java.util.Scanner;

public class ScannerPgArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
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

	}

}
