package Taskw3;


import java.util.Scanner;

abstract class Attendance {

    abstract double calculateWorkingHours();

    void displayAttendance() {
        System.out.println("Employee Attendance Report");
    }
}
class OfficeAttendance extends Attendance {

    double loginTime, logoutTime, breakHours;

    OfficeAttendance(double loginTime, double logoutTime, double breakHours) {
        this.loginTime = loginTime;
        this.logoutTime = logoutTime;
        this.breakHours = breakHours;
    }

    @Override
    double calculateWorkingHours() {
        return (logoutTime - loginTime) - breakHours;
    }
}
class RemoteAttendance extends Attendance {

    double startTime, endTime, breakHours;

    RemoteAttendance(double startTime, double endTime, double breakHours) {
        this.startTime = startTime;
        this.endTime = endTime;
        this.breakHours = breakHours;
    }

    @Override
    double calculateWorkingHours() {
        return (endTime - startTime) - breakHours;
    }
}
public class EmployeeAttendanceSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Attendance attendance;

        System.out.println("1. Office Attendance");
        System.out.println("2. Remote Attendance");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                System.out.print("Enter Login Time: ");
                double login = sc.nextDouble();

                System.out.print("Enter Logout Time: ");
                double logout = sc.nextDouble();

                System.out.print("Enter Break Hours: ");
                double officeBreak = sc.nextDouble();

                attendance = new OfficeAttendance(login, logout, officeBreak);

                attendance.displayAttendance();
                System.out.println("Working Hours: " +
                        attendance.calculateWorkingHours());
                break;

            case 2:
                System.out.print("Enter Start Time: ");
                double start = sc.nextDouble();

                System.out.print("Enter End Time: ");
                double end = sc.nextDouble();

                System.out.print("Enter Break Hours: ");
                double remoteBreak = sc.nextDouble();

                attendance = new RemoteAttendance(start, end, remoteBreak);

                attendance.displayAttendance();
                System.out.println("Working Hours: " +
                        attendance.calculateWorkingHours());
                break;

            default:
                System.out.println("Invalid Choice!");
        }

        sc.close();
    }
}
