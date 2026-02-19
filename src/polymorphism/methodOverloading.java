package polymorphism;

public class methodOverloading {
	public void add() {
		int a=10,b=20,c;
		c=a+b;
		System.out.println(c);
	}
	public void add(int a,int b) {
		int c=a+b;
		System.out.println(c);
		}
	public void add(double a, int b)
	{
		double c=a+b;
		System.out.println(c);
	}
	public static void main(String[] args) {
		methodOverloading ob=new methodOverloading();
		ob.add();
		ob.add(10,20);
		ob.add(2.5,15);
	}
}
	  
