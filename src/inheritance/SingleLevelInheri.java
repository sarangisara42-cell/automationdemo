package inheritance;

class parent{
	int age;
	
	public void parentMethod() {
		System.out.println("Parent properties");
	}
}
class Child extends parent{
	public void childMethod() {
		System.out.println("child properties");
	}
}
public class SingleLevelInheri {

	public static void main(String[] args) {
	Child ob=new Child();	
	ob.childMethod();
	ob.parentMethod();

	}

}
