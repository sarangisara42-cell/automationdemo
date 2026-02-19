package polymorphism;
//Parent class
class Parentdemo {

    public void job() {
        System.out.println("Engineer");
    }

    public void phone() {
        System.out.println("Parent phone");
    }
}

// Child class
class Child1 extends Parentdemo {

    @Override
    public void job() {
        System.out.println("Doctor");
        super.job();
    }
}

// Main class
public class MethodRiding {

	public static void main(String[] args) {
		Parentdemo p = new Child1(); // Upcasting
        p.job();     // Overridden method
        p.phone();   // Parent method
    }
}