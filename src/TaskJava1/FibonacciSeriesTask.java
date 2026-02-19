package TaskJava1;
import java.util.Scanner;

public class FibonacciSeriesTask {

	public static void main(String[] args) {
		// Fibonacci series
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter number of terms:");
		int n =sc.nextInt();
		
		int a=0,b=1;
		
		System.out.print("Fibonacci series:");
		for(int i=1;i<=n;i++) {
			System.out.print(a + "");
			int c = a + b;
a=b;
b=c;
		}
		
		sc.close();

	}

}
