package Abtraction;

public class AcessModifier {
	private int a=10;
	int b=20;
	protected int c=30;
	public int d=40;
	
	private void privateMethod() {
		System.out.println("private method");
	}
void defaultMethod() {
	System.out.println("Default method");
}
protected void protectedMethod() {
	System.out.println("Protected method");
}
private void publicMethod() {
	System.out.println("public method");
}
public void display() {
	System.out.println(a);
	System.out.println(b);
	System.out.println(c);
	System.out.println(d);
}
public static void main(String[] args) {
	AcessModifier obj=new AcessModifier();

	obj.privateMethod();
	obj.defaultMethod();
	obj.protectedMethod();
	obj.publicMethod();
}
}

