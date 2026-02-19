package objectClass;

public class Car {
	   String model;
	    String color;
	    String brand;
	    //methods to display car details
	    public void carDetails() {
	    	System.out.println(model);
	    	System.out.println(color);
	    	System.out.println(brand);
	     }
public static void main(String[] args) {
	//object 1
	Car ob1=new Car();
	ob1.model="Swift";
	ob1.color="Red";
	ob1.brand="Maruti";
	ob1.carDetails();
	//object 2
	Car ob2=new Car();
	ob2.model="Creta";
	ob2.color="White";
	ob2.brand="Hyundai";
	ob2.carDetails();
	//object 3
	Car ob3=new Car();
	ob3.model="City";
	ob3.color="Black";
	ob3.brand="Honda";
	ob3.carDetails();
	
}
}

		