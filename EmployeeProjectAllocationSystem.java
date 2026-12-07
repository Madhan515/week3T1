package Taskw3;


import java.util.ArrayList;

class Employee {
    private int employeeId;
    private String name;
    private String role;

    Employee(int employeeId, String name, String role) {
        this.employeeId = employeeId;
        this.name = name;
        this.role = role;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    void displayEmployee() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Role: " + role);
    }
}

class Project {
    private String projectName;
    private int duration;
    private String status;

    Project(String projectName, int duration, String status) {
        this.projectName = projectName;
        this.duration = duration;
        this.status = status;
    }

    public String getProjectName() {
        return projectName;
    }

    public void displayProject() {
        System.out.println("Project Name: " + projectName);
        System.out.println("Duration: " + duration + " months");
        System.out.println("Status: " + status);
    }
}

class Team {
    private ArrayList<Employee> members = new ArrayList<>();

    void addEmployee(Employee employee) {
        for (Employee e : members) {
            if (e.getEmployeeId() == employee.getEmployeeId()) {
                System.out.println(employee.getName()
                        + " is already allocated to this project.");
                return;
            }
        }

        members.add(employee);
        System.out.println(employee.getName()
                + " allocated successfully.");
    }

    void displayTeam() {
        for (Employee employee : members) {
            employee.displayEmployee();
            System.out.println("--------------------");
        }
    }
}

class ProjectManager extends Employee {
    private Project project;
    private Team team;

    ProjectManager(int id, String name, Project project) {
        super(id, name, "Project Manager");
        this.project = project;
        this.team = new Team();
    }

    void allocateEmployee(Employee employee) {
        team.addEmployee(employee);
    }

    void displayReport() {
        System.out.println("\n===== PROJECT ALLOCATION REPORT =====");

        displayEmployee();
        System.out.println();

        project.displayProject();

        System.out.println("\nTeam Members:");
        team.displayTeam();
    }
}

public class EmployeeProjectAllocationSystem {
    public static void main(String[] args) {

        Project project = new Project(
                "Fused Silica Storage System", 6, "In Progress");

        ProjectManager manager = new ProjectManager(
                101, "Madhan", project);

        Employee e1 = new Employee(102, "Arun", "Java Developer");
        Employee e2 = new Employee(103, "Priya", "Frontend Developer");
        Employee e3 = new Employee(104, "Rahul", "Database Developer");

        manager.allocateEmployee(e1);
        manager.allocateEmployee(e2);
        manager.allocateEmployee(e3);

        manager.allocateEmployee(e1);

        manager.displayReport();
    }
}

