package Taskw3;

class DeliveryEmployee {

    int employeeId;
    String name;
    double baseSalary;

    DeliveryEmployee(int employeeId, String name, double baseSalary) {
        this.employeeId = employeeId;
        this.name = name;
        this.baseSalary = baseSalary;
    }
    double calculateSalary() {
        return baseSalary;
    }
    void displayReport() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Base Salary: Rs." + baseSalary);
        System.out.println("Total Salary: Rs." + calculateSalary());
    }
}
class FullTimeDeliveryEmployee extends DeliveryEmployee {

    double allowance;

    FullTimeDeliveryEmployee(int id, String name,
                             double salary, double allowance) {

        super(id, name, salary);
        this.allowance = allowance;
    }
    @Override
    double calculateSalary() {
        return baseSalary + allowance;
    }

    @Override
    void displayReport() {
        System.out.println("\n----- FULL TIME EMPLOYEE -----");
        super.displayReport();
        System.out.println("Fixed Allowance: Rs." + allowance);
    }
}
class PartTimeDeliveryEmployee extends DeliveryEmployee {

    int deliveriesCompleted;
    double paymentPerDelivery;

    PartTimeDeliveryEmployee(int id, String name,
                             double salary, int deliveries,
                             double paymentPerDelivery) {

        super(id, name, salary);
        this.deliveriesCompleted = deliveries;
        this.paymentPerDelivery = paymentPerDelivery;
    }
    @Override
    double calculateSalary() {
        return baseSalary + (deliveriesCompleted * paymentPerDelivery);
    }

    @Override
    void displayReport() {
        System.out.println("\n----- PART TIME EMPLOYEE -----");
        super.displayReport();
        System.out.println("Deliveries Completed: " + deliveriesCompleted);
        System.out.println("Payment Per Delivery: Rs." + paymentPerDelivery);
    }
}
public class FoodDeliveryemployeeManagement {

    public static void main(String[] args) {

        FullTimeDeliveryEmployee f1 =
            new FullTimeDeliveryEmployee(
                101, "Madhan", 15000, 3000
            );

        PartTimeDeliveryEmployee p1 =
            new PartTimeDeliveryEmployee(
                102, "Kumar", 5000, 100, 30
            );
        f1.displayReport();

        p1.displayReport();
    }
}

