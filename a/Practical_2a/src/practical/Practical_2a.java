package practical;

// Abstract Class
abstract class Vehicle {
    String brand;

    Vehicle(String brand) {
        this.brand = brand;
    }

    // Abstract Method (No body, must be implemented by subclasses)
    abstract void startEngine();

    // Concrete Method (Regular method with a body)
    void stopEngine() {
        System.out.println(brand + " engine stopped.");
    }
}

// Subclass implementing the abstract method
class Car extends Vehicle {
    Car(String brand) {
        super(brand);
    }

    // Providing implementation for the abstract method
    @Override
    void startEngine() {
        System.out.println(brand + " Car: Insert key and turn to start the engine.");
    }
}

// Another Subclass implementing the abstract method
class Bike extends Vehicle {
    Bike(String brand) {
        super(brand);
    }

    // Providing implementation for the abstract method
    @Override
    void startEngine() {
        System.out.println(brand + " Bike: Press the self-start button.");
    }
}

// Main Class named exactly like your file
public class Practical_2a {
    public static void main(String[] args) {
        // Creating objects of concrete subclasses
        Vehicle myCar = new Car("Toyota");
        Vehicle myBike = new Bike("Yamaha");

        // Calling methods
        myCar.startEngine();
        myCar.stopEngine();

        System.out.println("--------------------------------");

        myBike.startEngine();
        myBike.stopEngine();
    }
}   