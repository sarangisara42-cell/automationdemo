package Abtraction;
interface Bike{
	void acceleration();
	void speed();
}
interface Models{
	void design();
}
//implements multiple interface
class Pulsar implements Bike,Models{
	@Override
	public void acceleration() {
		System.out.println("pulsaracceleration is smooth");
	}
	@Override
	public void speed() {
		System.out.println("pulsar maximum speed is 140");
	}
	@Override

	public void design() {
		System.out.println("pulsar has a sporty design");
	}
	
}
public class InterfaceDemo {

	public static void main(String[] args) {
	
	    Pulsar p = new Pulsar();
        p.acceleration();
        p.speed();
        p.design();
	}

}
