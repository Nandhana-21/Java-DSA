package Oops;

class Vehicle {
    String brand = "Toyota";
    int speed = 120;

    void start() {
        System.out.println("Vehicle is starting");
    }
}

class Car extends Vehicle {
    String model = "Innova";

    void displayCarDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed);
        System.out.println("Model: " + model);
    }
}

public class VehicleCarSingleInheritance {
    public static void main(String[] args) {
        Car c = new Car();

        c.start();
        c.displayCarDetails();
    }
}

