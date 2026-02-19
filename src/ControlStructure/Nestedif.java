package ControlStructure;

public class Nestedif {

	public static void main(String[] args) {
		int age=20;
		int weight =55;
		if(age>=18) {
			if(weight>=50) {
			System.out.println("Eligible for blood donation");
		}else {
			System.out.println("Not Eligible:weight must be atleast 50kg");
		}
	} else {
		System.out.println("Not eligible:Age must be 18 or above");
		}

}

}
