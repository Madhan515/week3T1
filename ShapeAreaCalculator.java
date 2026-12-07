package Taskw3;


import java.util.Scanner;

class Shape {

    void area() {
        System.out.println("Calculating Shape Area...");
    }
}
class Circle extends Shape {

    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    void area() {
        double result = 3.14 * radius * radius;
        System.out.println("Circle Area: " + result);
    }
}
class Rectangle extends Shape {

    double length, width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    void area() {
        double result = length * width;
        System.out.println("Rectangle Area: " + result);
    }
}


class Triangle extends Shape {

    double base, height;

    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    void area() {
        double result = 0.5 * base * height;
        System.out.println("Triangle Area: " + result);
    }
}
public class ShapeAreaCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Shape shape;

        System.out.println("1. Circle");
        System.out.println("2. Rectangle");
        System.out.println("3. Triangle");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                System.out.print("Enter Radius: ");
                double radius = sc.nextDouble();

                shape = new Circle(radius);
                shape.area();
                break;

            case 2:
                System.out.print("Enter Length: ");
                double length = sc.nextDouble();

                System.out.print("Enter Width: ");
                double width = sc.nextDouble();

                shape = new Rectangle(length, width);
                shape.area();
                break;

            case 3:
                System.out.print("Enter Base: ");
                double base = sc.nextDouble();

                System.out.print("Enter Height: ");
                double height = sc.nextDouble();

                shape = new Triangle(base, height);
                shape.area();
                break;

            default:
                System.out.println("Invalid Choice!");
        }

        sc.close();
    }
}
