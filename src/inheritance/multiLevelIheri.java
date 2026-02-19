package inheritance;
class Animal{
	public void animalMethod() {
	System.out.println("Animal properties");
}
}
	class Dog extends Animal{
		public void dogMethod() {
			System.out.println("Dog properties");
		}
	}

	class Pup extends Dog{
		public void pupMethod() {
			System.out.println("puppy properties");
		}
	}

public class multiLevelIheri {

	public static void main(String[] args) {
	Pup ob=new Pup();
	ob.pupMethod();
	ob.dogMethod();
	ob.animalMethod();
	

	}

}
