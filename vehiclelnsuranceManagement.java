package Taskw3;



abstract class Insurance {

    private int policyId;
    private String customerName;

    Insurance(int policyId, String customerName) {
        this.policyId = policyId;
        this.customerName = customerName;
    }

    public int getPolicyId() {
        return policyId;
    }

    public String getCustomerName() {
        return customerName;
    }

    abstract double calculatePremium();

    void displayReport() {
        System.out.println("\n----- INSURANCE REPORT -----");
        System.out.println("Policy ID: " + policyId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Insurance Premium: Rs." + calculatePremium());
    }
}

class CarInsurance extends Insurance {

    private double carValue;

    CarInsurance(int id, String name, double carValue) {
        super(id, name);
        this.carValue = carValue;
    }

    @Override
    double calculatePremium() {
        return carValue * 0.05;
    }
}

class BikeInsurance extends Insurance {

    private double bikeValue;

    BikeInsurance(int id, String name, double bikeValue) {
        super(id, name);
        this.bikeValue = bikeValue;
    }

    @Override
    double calculatePremium() {
        return bikeValue * 0.03;
    }
}

class HealthInsurance extends Insurance {

    private int age;
    private double coverageAmount;

    HealthInsurance(int id, String name, int age, double coverageAmount) {
        super(id, name);
        this.age = age;
        this.coverageAmount = coverageAmount;
    }

    @Override
    double calculatePremium() {

        double premium = coverageAmount * 0.02;

        if (age > 50) {
            premium += 5000;
        }

        return premium;
    }
}

public class vehiclelnsuranceManagement {

    public static void main(String[] args) {

        Insurance insurance;

        insurance = new CarInsurance(101, "Madhan", 1000000);

        System.out.println("----- CAR INSURANCE -----");
        insurance.displayReport();

        insurance = new BikeInsurance(102, "Arun", 200000);

        System.out.println("\n----- BIKE INSURANCE -----");
        insurance.displayReport();

        insurance = new HealthInsurance(103, "Kumar", 55, 500000);

        System.out.println("\n----- HEALTH INSURANCE -----");
        insurance.displayReport();
    }
}

