package Taskw3;


import java.util.Scanner;

abstract class LeaveManagement {

    int leaveTaken;

    LeaveManagement(int leaveTaken) {
        this.leaveTaken = leaveTaken;
    }

    abstract int calculateLeaveBalance();

    void displayLeaveDetails() {
        System.out.println("Leave Taken: " + leaveTaken);
        System.out.println("Remaining Leave: " + calculateLeaveBalance());
    }
}
class PermanentEmployee extends LeaveManagement {

    PermanentEmployee(int leaveTaken) {
        super(leaveTaken);
    }

    @Override
    int calculateLeaveBalance() {
        return 24 - leaveTaken;
    }
}
class ContractEmployee extends LeaveManagement {

    ContractEmployee(int leaveTaken) {
        super(leaveTaken);
    }

    @Override
    int calculateLeaveBalance() {
        return 12 - leaveTaken;
    }
}
public class EmployeeLevelManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LeaveManagement employee;

        System.out.println("1. Permanent Employee");
        System.out.println("2. Contract Employee");

        System.out.print("Enter Employee Type: ");
        int choice = sc.nextInt();

        System.out.print("Enter Leave Taken: ");
        int leave = sc.nextInt();

        switch (choice) {

            case 1:
                if (leave < 0 || leave > 24) {
                    System.out.println("Invalid Leave Days!");
                    break;
                }

                employee = new PermanentEmployee(leave);

                System.out.println("\n--- Permanent Employee ---");
                employee.displayLeaveDetails();
                break;

            case 2:
                if (leave < 0 || leave > 12) {
                    System.out.println("Invalid Leave Days!");
                    break;
                }

                employee = new ContractEmployee(leave);

                System.out.println("\n--- Contract Employee ---");
                employee.displayLeaveDetails();
                break;

            default:
                System.out.println("Invalid Employee Type!");
        }

        sc.close();
    }
}

