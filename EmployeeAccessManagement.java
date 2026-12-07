package Taskw3;


class EmployeeAccount {

    private int employeeId;
    private String username;
    private String password;
    private String accessLevel;

    
    EmployeeAccount(int employeeId, String username,
                    String password, String accessLevel) {

        this.employeeId = employeeId;
        this.username = username;
        this.password = password;
        this.accessLevel = accessLevel;
    }

   
    void updatePassword(String oldPassword, String newPassword) {

        if (password.equals(oldPassword)) {

            if (newPassword != null && !newPassword.isEmpty()
                    && newPassword.length() >= 6) {

                password = newPassword;
                System.out.println("Password updated successfully!");

            } else {
                System.out.println("New password must contain at least 6 characters!");
            }

        } else {
            System.out.println("Incorrect old password!");
        }
    }

    void displayDetails() {

        System.out.println("\n----- EMPLOYEE DETAILS -----");
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Username: " + username);
        System.out.println("Access Level: " + accessLevel);
        System.out.println("Password: ********");
    }
}

public class EmployeeAccessManagement {

    public static void main(String[] args) {

        EmployeeAccount e1 = new EmployeeAccount(
            101, "Madhan", "madhan123", "Admin"
        );

        e1.displayDetails();

        
        e1.updatePassword("madhan123", "java12345");

 
        e1.updatePassword("wrong123", "newpass123");

        
        e1.displayDetails();
    }
}

