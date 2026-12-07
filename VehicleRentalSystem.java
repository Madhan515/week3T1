package Taskw3;
class Vehicle {

    String vehicleNumber;
    String brand;
    double rentalPrice;

    Vehicle(String vehicleNumber, String brand, double rentalPrice) {
        this.vehicleNumber = vehicleNumber;
        this.brand = brand;
        this.rentalPrice = rentalPrice;
    }

    void displayDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Rental Price Per Day: Rs." + rentalPrice);
    }
}
class Car extends Vehicle {

    int seats;

    Car(String number, String brand, double price, int seats) {
        super(number, brand, price);
        this.seats = seats;
    }

    double calculateRental(int days) {
        return (rentalPrice * days) + 500;
    }

    void displayDetails() {
        System.out.println("\n----- CAR DETAILS -----");
        super.displayDetails();
        System.out.println("Seats: " + seats);
    }
}
class Bike extends Vehicle {

    int engineCC;

    Bike(String number, String brand, double price, int engineCC) {
        super(number, brand, price);
        this.engineCC = engineCC;
    }

    double calculateRental(int days) {
        return rentalPrice * days;
    }

    void displayDetails() {
        System.out.println("\n----- BIKE DETAILS -----");
        super.displayDetails();
        System.out.println("Engine CC: " + engineCC);
    }
}
class Bus extends Vehicle {

    int capacity;

    Bus(String number, String brand, double price, int capacity) {
        super(number, brand, price);
        this.capacity = capacity;
    }

    double calculateRental(int days) {
        return (rentalPrice * days) + 1000;
    }

    void displayDetails() {
        System.out.println("\n----- BUS DETAILS -----");
        super.displayDetails();
        System.out.println("Seating Capacity: " + capacity);
    }
}
public class VehicleRentalSystem {
    public static void main(String[] args) {

        Car c1 = new Car("AP01AB1234", "Toyota", 2000, 5);

        Bike b1 = new Bike("AP02CD5678", "Honda", 500, 150);

        Bus bus1 = new Bus("AP03EF9012", "Tata", 5000, 40);

        int days = 3;

        c1.displayDetails();
        System.out.println("Rental Days: " + days);
        System.out.println("Total Rental: Rs." + c1.calculateRental(days));

        b1.displayDetails();
        System.out.println("Rental Days: " + days);
        System.out.println("Total Rental: Rs." + b1.calculateRental(days));

        bus1.displayDetails();
        System.out.println("Rental Days: " + days);
        System.out.println("Total Rental: Rs." + bus1.calculateRental(days));
    }
}
