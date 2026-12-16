/*
 * Question 3:
 * Design a class hierarchy: Vehicle -> Car -> ElectricCar.
 * Implement multilevel inheritance with attributes and methods.
 * Demonstrate method overriding at each level, use of super keyword,
 * dynamic method dispatch, and a final method in the base class.
 */

class Vehicle {
    protected String brand;
    protected int year;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public void start() {
        System.out.println(brand + " vehicle is starting...");
    }

    public void stop() {
        System.out.println(brand + " vehicle is stopping...");
    }

    // Final method in base class - cannot be overridden
    public final void displayInfo() {
        System.out.println("Brand: " + brand + ", Year: " + year);
    }
}

class Car extends Vehicle {
    protected int doors;

    public Car(String brand, int year, int doors) {
        super(brand, year); // use of super keyword
        this.doors = doors;
    }

    // Method overriding at Car level
    @Override
    public void start() {
        System.out.println(brand + " car (with " + doors + " doors) is starting with ignition key...");
    }

    public void honk() {
        System.out.println(brand + " car goes beep beep!");
    }
}

class ElectricCar extends Car {
    protected int batteryCapacityKWh;

    public ElectricCar(String brand, int year, int doors, int batteryCapacityKWh) {
        super(brand, year, doors); // use of super keyword
        this.batteryCapacityKWh = batteryCapacityKWh;
    }

    // Method overriding at ElectricCar level
    @Override
    public void start() {
        System.out.println(brand + " electric car is starting silently (battery: "
                + batteryCapacityKWh + " kWh)...");
    }

    public void charge() {
        System.out.println("Charging electric car battery (" + batteryCapacityKWh + " kWh)...");
    }
}

public class Q03_VehicleHierarchy {
    public static void main(String[] args) {
        System.out.println("=== Multilevel Inheritance Demo: Vehicle -> Car -> ElectricCar ===\n");

        // Creating objects of each class
        Vehicle vehicle = new Vehicle("Generic", 2020);
        Car car = new Car("Toyota", 2018, 4);
        ElectricCar electricCar = new ElectricCar("Tesla", 2023, 4, 75);

        // Demonstrate method overriding at each level
        System.out.println("--- Method Overriding (start()) ---");
        vehicle.start();
        car.start();
        electricCar.start();

        System.out.println();

        // Demonstrate final method (cannot be overridden)
        System.out.println("--- Final Method displayInfo() ---");
        vehicle.displayInfo();
        car.displayInfo();
        electricCar.displayInfo();

        System.out.println();

        // Demonstrate dynamic method dispatch
        // Parent class reference pointing to child class object
        System.out.println("--- Dynamic Method Dispatch ---");
        Vehicle dispatchRef = new ElectricCar("Lucid", 2024, 4, 90);
        dispatchRef.start(); // calls ElectricCar's overridden start() at runtime
        dispatchRef.displayInfo(); // calls final method from Vehicle

        // Note: dispatchRef.charge(); would be a compile-time error
        // because the reference type is Vehicle.

        System.out.println("\n--- Additional behaviour ---");
        car.honk();
        electricCar.charge();
    }
}
