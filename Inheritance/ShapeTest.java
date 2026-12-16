import java.util.ArrayList;

abstract class Shape {
    String name;

    // Constructor
    Shape(String name) {
        this.name = name;
    }

    // Abstract method
    abstract double area();
}

class Circle extends Shape {
    double radius;

    Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }

    double area() {
        return 3.14 * radius * radius;
    }
}

class Rectangle extends Shape {
    double length, width;

    Rectangle(double length, double width) {
        super("Rectangle");
        this.length = length;
        this.width = width;
    }

    double area() {
        return length * width;
    }
}

class Triangle extends Shape {
    double base, height;

    Triangle(double base, double height) {
        super("Triangle");
        this.base = base;
        this.height = height;
    }

    double area() {
        return 0.5 * base * height;
    }
}

public class ShapeTest {
    public static void main(String[] args) {

        // Store different shapes in one collection
        ArrayList<Shape> shapes = new ArrayList<>();

        shapes.add(new Circle(5));
        shapes.add(new Rectangle(10, 5));
        shapes.add(new Triangle(8, 6));

        double largestArea = 0;
        Shape largestShape = null;

        System.out.println("Shape Areas");

        // Calculate and display each shape's area
        for (Shape s : shapes) {

            System.out.println(s.name + " Area: " + s.area());

            if (s.area() > largestArea) {
                largestArea = s.area();
                largestShape = s;
            }
        }

        // Display largest area
        System.out.println("\nShape with Largest Area");

        System.out.println("Shape: " + largestShape.name);
        System.out.println("Largest Area: " + largestArea);
    }
}