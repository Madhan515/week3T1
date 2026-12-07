package Taskw3;

interface VehicleControl {

    void start();

    void stop();

    void accelerate();
}
class Car implements VehicleControl {

    @Override
    public void start() {
        System.out.println("Car started using key.");
    }

    @Override
    public void stop() {
        System.out.println("Car stopped using brakes.");
    }

    @Override
    public void accelerate() {
        System.out.println("Car accelerates smoothly.");
    }
}
class Bike implements VehicleControl {

    @Override
    public void start() {
        System.out.println("Bike started using self-start.");
    }

    @Override
    public void stop() {
        System.out.println("Bike stopped using hand brakes.");
    }

    @Override
    public void accelerate() {
        System.out.println("Bike accelerates quickly.");
    }
}
class ElectricScooter implements VehicleControl {

    @Override
    public void start() {
        System.out.println("Electric Scooter started silently.");
    }

    @Override
    public void stop() {
        System.out.println("Electric Scooter stopped using electric brakes.");
    }

    @Override
    public void accelerate() {
        System.out.println("Electric Scooter accelerates using battery power.");
    }
}


public class VehicleControlSystem {

    public static void main(String[] args) {

        Car car = new Car();
        Bike bike = new Bike();
        ElectricScooter scooter = new ElectricScooter();

        System.out.println("----- CAR -----");
        car.start();
        car.accelerate();
        car.stop();

        System.out.println("\n----- BIKE -----");
        bike.start();
        bike.accelerate();
        bike.stop();

        System.out.println("\n----- ELECTRIC SCOOTER -----");
        scooter.start();
        scooter.accelerate();
        scooter.stop();

        System.out.println("\n----- INTERFACE POLYMORPHISM -----");

        VehicleControl vehicle;

        vehicle = new Car();
        vehicle.start();
        vehicle.accelerate();
        vehicle.stop();

        vehicle = new Bike();
        vehicle.start();
        vehicle.accelerate();
        vehicle.stop();

        vehicle = new ElectricScooter();
        vehicle.start();
        vehicle.accelerate();
        vehicle.stop();
    }
}

