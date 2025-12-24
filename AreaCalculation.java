import java.util.Scanner;

// Class to calculate the area using constructor overloading
class Shape {
    double area;

    // Constructor for Square
    Shape(double side) {
        area = side * side;
        System.out.println("Area of Square: " + area);
    }

    // Constructor for Rectangle
    Shape(double length, double width) {
        area = length * width;
        System.out.println("Area of Rectangle: " + area);
    }

    // Constructor for Triangle
    Shape(double base, double height, boolean isTriangle) {
        area = 0.5 * base * height;
        System.out.println("Area of Triangle: " + area);
    }

    // Constructor for Circle
    Shape(float radius) {
        area = Math.PI * radius * radius;
        System.out.println("Area of Circle: " + area);
    }
}

public class AreaCalculation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Square
        System.out.print("Enter side of Square: ");
        double side = sc.nextDouble();
        new Shape(side);

        // Rectangle
        System.out.print("Enter length of Rectangle: ");
        double length = sc.nextDouble();
        System.out.print("Enter width of Rectangle: ");
        double width = sc.nextDouble();
        new Shape(length, width);

        // Triangle
        System.out.print("Enter base of Triangle: ");
        double base = sc.nextDouble();
        System.out.print("Enter height of Triangle: ");
        double height = sc.nextDouble();
        new Shape(base, height, true);

        // Circle
        System.out.print("Enter radius of Circle: ");
        float radius = sc.nextFloat();
        new Shape(radius);

        sc.close();
    }
}
