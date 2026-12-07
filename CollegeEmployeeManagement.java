package Taskw3;


class Employee {

    int employeeId;
    String name;
    String department;

    Employee(int employeeId, String name, String department) {
        this.employeeId = employeeId;
        this.name = name;
        this.department = department;
    }

    void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
    }
}


class TeachingStaff extends Employee {

    String subject;
    int teachingHours;

    TeachingStaff(int id, String name, String department,
                  String subject, int teachingHours) {

        super(id, name, department);
        this.subject = subject;
        this.teachingHours = teachingHours;
    }

   
    double calculateSalary() {
        return teachingHours * 500;
    }

    @Override
    void displayDetails() {
        System.out.println("\n----- TEACHING STAFF -----");
        super.displayDetails();
        System.out.println("Subject: " + subject);
        System.out.println("Teaching Hours: " + teachingHours);
        System.out.println("Salary: Rs." + calculateSalary());
    }
}


class NonTeachingStaff extends Employee {

    String jobRole;
    int workingHours;

    NonTeachingStaff(int id, String name, String department,
                     String jobRole, int workingHours) {

        super(id, name, department);
        this.jobRole = jobRole;
        this.workingHours = workingHours;
    }

  
    double calculateSalary() {
        return workingHours * 300;
    }

    @Override
    void displayDetails() {
        System.out.println("\n----- NON-TEACHING STAFF -----");
        super.displayDetails();
        System.out.println("Job Role: " + jobRole);
        System.out.println("Working Hours: " + workingHours);
        System.out.println("Salary: Rs." + calculateSalary());
    }
}


public class CollegeEmployeeManagement {

    public static void main(String[] args) {

        TeachingStaff t1 = new TeachingStaff(
            101, "Madhan", "Computer Science", "Java", 40
        );

        NonTeachingStaff n1 = new NonTeachingStaff(
            102, "Kumar", "Administration", "Office Assistant", 40
        );

        t1.displayDetails();

        n1.displayDetails();
    }
}
