package methods;
import java.util.Scanner;

public class AreaUsingScanner {

    // Triangle area
    static double triangleArea(double b, double h) {
        return 0.5 * b * h;
    }

    // Circle area
    static double circleArea(double r) {
        return 3.14 * r * r;
    }

    // Square area
    static double squareArea(double a) {
        return a * a;
    }

    // Rectangle area
    static double rectangleArea(double l, double b) {
        return l * b;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Triangle
        System.out.print("Enter base of triangle: ");
        double base = sc.nextDouble();
        System.out.print("Enter height of triangle: ");
        double height = sc.nextDouble();
        System.out.println("Triangle Area = " + triangleArea(base, height));

        // Circle
        System.out.print("\nEnter radius of circle: ");
        double radius = sc.nextDouble();
        System.out.println("Circle Area = " + circleArea(radius));

        // Square
        System.out.print("\nEnter side of square: ");
        double side = sc.nextDouble();
        System.out.println("Square Area = " + squareArea(side));

        // Rectangle
        System.out.print("\nEnter length of rectangle: ");
        double length = sc.nextDouble();
        System.out.print("Enter breadth of rectangle: ");
        double breadth = sc.nextDouble();
        System.out.println("Rectangle Area = " + rectangleArea(length, breadth));

        sc.close();
    }
}


	