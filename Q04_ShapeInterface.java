/*
 * Question 4:
 * Create an interface Shape with abstract methods area() and perimeter().
 * Implement it in classes Circle, Rectangle, and Triangle.
 * Create an abstract class Polygon with a concrete method describe().
 * Demonstrate multiple interface implementation and compare behaviour
 * with abstract classes through a driver class.
 */

// Interface with abstract methods
interface Shape {
    double area();

    double perimeter();
}

// Abstract class with a concrete method
abstract class Polygon {
    protected int sides;

    public Polygon(int sides) {
        this.sides = sides;
    }

    // Concrete method in abstract class
    public void describe() {
        System.out.println("This is a polygon with " + sides + " side(s).");
    }

    // Abstract method (optional, to show abstract class can have abstract methods too)
    public abstract void printType();
}

// Circle implements Shape and extends Polygon to demonstrate both
class Circle extends Polygon implements Shape {
    private double radius;

    public Circle(double radius) {
        super(0); // circle conceptually has 0 straight sides
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public void printType() {
        System.out.println("Shape type: Circle");
    }
}

// Rectangle implements Shape and extends Polygon
class Rectangle extends Polygon implements Shape {
    private double length;
    private double width;

    public Rectangle(double length, double width) {
        super(4);
        this.length = length;
        this.width = width;
    }

    @Override
    public double area() {
        return length * width;
    }

    @Override
    public double perimeter() {
        return 2 * (length + width);
    }

    @Override
    public void printType() {
        System.out.println("Shape type: Rectangle");
    }
}

// Triangle implements Shape and extends Polygon
class Triangle extends Polygon implements Shape {
    private double sideA;
    private double sideB;
    private double sideC;

    public Triangle(double sideA, double sideB, double sideC) {
        super(3);
        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = sideC;
    }

    @Override
    public double area() {
        // Heron's formula
        double s = (sideA + sideB + sideC) / 2;
        return Math.sqrt(s * (s - sideA) * (s - sideB) * (s - sideC));
    }

    @Override
    public double perimeter() {
        return sideA + sideB + sideC;
    }

    @Override
    public void printType() {
        System.out.println("Shape type: Triangle");
    }
}

public class Q04_ShapeInterface {
    public static void main(String[] args) {
        System.out.println("=== Interface Shape vs Abstract Class Polygon ===\n");

        // Create objects implementing Shape (interface)
        Shape circle = new Circle(5.0);
        Shape rectangle = new Rectangle(4.0, 6.0);
        Shape triangle = new Triangle(3.0, 4.0, 5.0);

        // Demonstrate interface behaviour (polymorphism through Shape interface)
        System.out.println("--- Using Shape Interface ---");
        displayShapeInfo(circle);
        displayShapeInfo(rectangle);
        displayShapeInfo(triangle);

        System.out.println();

        // Demonstrate abstract class behaviour (concrete method describe())
        System.out.println("--- Using Abstract Class Polygon (concrete describe()) ---");
        Polygon polyCircle = new Circle(5.0);
        Polygon polyRectangle = new Rectangle(4.0, 6.0);
        Polygon polyTriangle = new Triangle(3.0, 4.0, 5.0);

        polyCircle.describe();
        polyCircle.printType();

        polyRectangle.describe();
        polyRectangle.printType();

        polyTriangle.describe();
        polyTriangle.printType();

        System.out.println();

        // Comparison summary
        System.out.println("--- Comparison ---");
        System.out.println("Interface Shape: defines contract (area(), perimeter()). "
                + "Classes implement it to guarantee those methods.");
        System.out.println("Abstract Class Polygon: provides reusable concrete method describe() "
                + "plus shared state (sides). Cannot be instantiated directly.");
        System.out.println("Circle/Rectangle/Triangle demonstrate multiple implementation: "
                + "they extend Polygon AND implement Shape.");
    }

    // Helper method demonstrating polymorphism via the Shape interface
    public static void displayShapeInfo(Shape shape) {
        System.out.println("Area:    " + shape.area());
        System.out.println("Perimeter: " + shape.perimeter());
        System.out.println();
    }
}
