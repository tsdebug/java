// Create a class “Person” with fields “name” and “age” and a method “display()” that prints the name and age of the person. Create a subclass “Employee” that extends “Person” and adds a field “salary” and a method “display()” that prints the name, age, and salary of the employee. Create an object of the “Person” class and call the “display()” method. Create an object of the 'Employee' class and call the “display()” method.

import java.util.Scanner;
class Person {
    String name;
    int age;
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Employee extends Person {
    double salary;

    Employee(String name, int age, double salary) {
        super(name, age);
        this.salary = salary;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Salary: $" + salary);
    }
}

public class MainOR {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Person Details:");
        System.out.print("Name: ");
        String personName = sc.nextLine();

        System.out.print("Age: ");
        int personAge = sc.nextInt();
        sc.nextLine(); 

        Person p1 = new Person(personName, personAge);
        System.out.println("\nPerson Details:");
        p1.display();

        System.out.println(); 

        System.out.println("Enter Employee Details:");
        System.out.print("Name: ");
        String employeeName = sc.nextLine();

        System.out.print("Age: ");
        int employeeAge = sc.nextInt();

        System.out.print("Salary: ");
        double salary = sc.nextDouble();

        Employee e1 = new Employee(employeeName, employeeAge, salary);
        System.out.println("\nEmployee Details:");
        e1.display();
    }
}