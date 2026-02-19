package ControlStructure;

public class FactorialForLoop {

	public static void main(String[] args) {
		// 5 Factorial using simple for loop
		//int n=5;
		//int factorial=1;
		//for (int i=1;i<=n;i++) {
  //factorial *=i;
 // }
		//System.out.println("Factorial of"  +n+ "is" + factorial);
		
		int f=1;
		for(int i=1;i<=5;i++) //i=1 2 3 4 5
		{
			f=f*i;
		}
		System.out.println("value of 5!="+f);
		
	}

}
