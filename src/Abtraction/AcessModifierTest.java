package Abtraction;
class Demo {

    public int a = 10;          // public
    private int b = 20;         // private
    protected int c = 30;       // protected
    int d = 40;                 // default

    void display() {
        System.out.println("Private b = " + b);
    }
}

public class AcessModifierTest {

	public static void main(String[] args) {
		 Demo obj = new Demo();

	        System.out.println("Public a = " + obj.a);
	      //  System.out.println(obj.b); // ❌ private – not accessible
	        System.out.println("Protected c = " + obj.c);
	        System.out.println("Default d = " + obj.d);

	        obj.display(); // access private via method
	}

}
