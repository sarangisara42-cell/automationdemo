package basicpkg;

public class Operators {

	public static void main(String[] args) {
		// Arithmetic operators
		int a=10;
		int b=20;
		System.out.println("a+b="+(a+b));
		System.out.println("a-b="+(a-b));
		System.out.println("a*b="+(a*b));
		System.out.println("a/b="+(a/b));//quotient
		System.out.println("a%b="+(a%b));//remainder
		
		// relational operators
		int v1=30,v2=25;
		System.out.println("v1>v2="+(v1>v2));
		System.out.println("v1<v2="+(v1<v2));
		System.out.println("v1>=v2="+(v1>=v2));
		System.out.println("v1<=v2="+(v1<=v2));
		System.out.println("v1!=v2="+(v1!=v2));
		System.out.println("v1==v2="+(v1==v2));
		
		//Assignment operators
		int c=a;
		System.out.println("a+=b");
		System.out.println("a-=b");
		System.out.println("a*=b");
		System.out.println("a/=b");
		
		//logical operators
		//A B A&&B  A||B !A  !B
		String userName="Abc";
				String passWord="AbC123";
				
				System.out.println(userName=="Abc"&&passWord=="Abc12");
		System.out.println(userName=="Abc"||passWord=="Abc12");
		System.out.println(!(userName=="Abc"));
		
		//unary operators
		int v3=5;
				System.out.println(++v3);
	System.out.println(v3++);
	System.out.println(v3--);
	System.out.println(--v3);
	
int c1=45,d1=25;
String s1=c1>d1?"c1 is greater":"d1 is greater";
System.out.println(s1);	
	}
}
