package polymorphism;
class Vehicle1 {

    void drive() {
        System.out.println("Driving a vehicle");
    }
}

class Car extends Vehicle1 {

    // Overriding the drive method
    void drive() {
        System.out.println("Repairing a car");
    }
}

public class Vehicle {
    public static void main(String[] args) {

        Vehicle1 v = new Vehicle1();
        v.drive();

        Car c = new Car();
        c.drive();
    }}