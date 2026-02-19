package Abtraction;

interface BasicAnimal {
    void eat();
    void sleep();
}

class Monkey {

    void jump() {
        System.out.println("Monkey is jumping");
    }

    void bite() {
        System.out.println("Monkey is biting");
    }
}
class Human extends Monkey implements BasicAnimal {

    void speak() {
        System.out.println("Human is speaking");
    }

    @Override
    public void eat() {
        System.out.println("Human is eating");
    }

    @Override
    public void sleep() {
        System.out.println("Human is sleeping");
    }
}

public class InterfaceMonkey {

	public static void main(String[] args) {
		 Human h = new Human();

	        h.jump();     // from Monkey
	        h.bite();     // from Monkey
	        h.speak();    // from Human
	        h.eat();      // from BasicAnimal
	        h.sleep();    // from BasicAnimal
		
	}

}
