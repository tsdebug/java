// Program to calculate and print the volume and surface area of a cylinder using Constructor Overloading
import java.util.Scanner;

class Cylinder {
    double radius, height;

    // Constructor 1: when radius and height are given
    Cylinder(double r, double h) {
        radius = r;
        height = h;
    }

    // Constructor 2: when only radius is given (assume height = radius for example)
    Cylinder(double r) {
        radius = r;
        height = r; // assuming height same as radius
    }

    double volume() {
        return Math.PI * radius * radius * height;
    }

    double surfaceArea() {
        return 2 * Math.PI * radius * (height + radius);
    }

    void display() {
        System.out.println("Radius: " + radius);
        System.out.println("Height: " + height);
        System.out.println("Volume: " + volume());
        System.out.println("Surface Area: " + surfaceArea());
        System.out.println("---------------------------");
    }
}

public class CylinderCalculation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Using first constructor
        System.out.print("Enter radius: ");
        double r = sc.nextDouble();
        System.out.print("Enter height: ");
        double h = sc.nextDouble();
        Cylinder c1 = new Cylinder(r, h);
        c1.display();

        // Using second constructor
        System.out.print("Enter radius (height will be same as radius): ");
        double r2 = sc.nextDouble();
        Cylinder c2 = new Cylinder(r2);
        c2.display();

        sc.close();
    }
}