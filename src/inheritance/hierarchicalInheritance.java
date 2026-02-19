package inheritance;

class Animal1{
	public void animalMethod() {
		System.out.println("Animal1 properties");
	}
}

class Lion extends Animal1{
	public void lionMethod() {
		System.out.println("Lion properties");
	}
}

class Tiger extends Animal1{
	public void tigerMethod() {
		System.out.println("Tiger properties");
	}
}
public class hierarchicalInheritance {

	public static void main(String[] args) {
		Tiger ob=new Tiger();
		ob.tigerMethod();
		ob.animalMethod();
		
		Lion ob1=new Lion();
		ob1.lionMethod();
		ob1.animalMethod();
		

	}

}
