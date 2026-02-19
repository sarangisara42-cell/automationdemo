package basicpkg;

public class TaskSwap {

	public static void main(String[] args) {
		int a=30;
		int b=20;
		int c;
		c=a;
		a=b;
		b=c;
		System.out.println("a="+a);
		System.out.println("b="+b);
		
		a=a+b;//50
		b=a-b;//30
		a=a-b;//20
		System.out.println("a="+a);
		System.out.println("b="+b);
	}

}
