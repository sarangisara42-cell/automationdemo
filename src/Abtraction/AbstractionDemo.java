package Abtraction;
//Abstract class
abstract class Car {

 // Abstract methods (no body)
 abstract void start();
 abstract void speed();

 // Concrete method
 void fuelType() {
     System.out.println("Fuel type: Petrol/Diesel");
 }
}
//child1 kIA
class Kia extends Car {

    @Override
    void start() {
        System.out.println("Kia car starts with button");
    }

    @Override
    void speed() {
        System.out.println("Kia speed is 180 km/h");
    }
}

//child2 Honda
class Honda extends Car {

    @Override
    void start() {
        System.out.println("Honda car starts with key");
    }

    @Override
    void speed() {
        System.out.println("Honda speed is 200 km/h");
    }
}

//child 3 BMW
class BMW extends Car {

    @Override
    void start() {
        System.out.println("BMW car starts with voice command");
    }

    @Override
    void speed() {
        System.out.println("BMW speed is 250 km/h");
    }
}
public class AbstractionDemo {

    public static void main(String[] args) {

        Car c1 = new Kia();
        c1.start();
        c1.speed();
        c1.fuelType();

        System.out.println();

        Car c2 = new Honda();
        c2.start();
        c2.speed();
        c2.fuelType();

        System.out.println();

        Car c3 = new BMW();
        c3.start();
        c3.speed();
        c3.fuelType();
    }
}