package methods;

public class methodsSum {
	 
	 public static void main(String[] args) {
		 methodsSum ob=new methodsSum();
    ob.add();
       ob.sub(50,30);
       int m=ob.mul();
        System.out.println("Mul="+m);
        double d=ob.div(50,2.0);
        System.out.println("Div="+d);
        
    }
	 // method without return type and without parameters
 public void add() {
	 int a=10,b=20;
	 int sum=a+b;
	 System.out.println("Add= "+sum);
		        
	}
//methods without return type and with parameters
 public void sub(int a,int b) {
	int c=a-b; 
	System.out.println("Sub="+c);
 }
 //Methods with return type and without parameters
 public int mul() {
	 int a=10,b=20,c;
	 c=a*b;
	 return c;
 }
 //Methods with return type and with parameters
 public double div(double a, double b) {
	 double c=a/b;
	 return c;
 }
 
}
