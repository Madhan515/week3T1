package Taskw3;

class Student{
    int std_id;
    String std_name;
    String department;
    int marks1,marks2,marks3;

    public Student(int std_id, String std_name,String department,int marks1, int marks2, int marks3){
        this.std_id = std_id;
        this.std_name = std_name;
        this. department = department;
        this.marks1 = marks1;
        this.marks2 = marks2;
        this.marks3 = marks3;
    }

    int calculatetotalmarks(){
        return marks1 + marks2 + marks3;
    }

    double calculatepercentage(){
        return calculatetotalmarks() / 3.0; 
    }

    String passorfail(){
        if(marks1 >= 35 && marks2 >= 35 && marks3 >= 35){
            return "pass";
        }else{
            return "fail";
        }
    }

    void displayDetails(){
        System.out.println("Stedent id:" + std_id);
        System.out.println("Student name:" + std_name);
        System.out.println("Department:" + department);
        System.out.println("Subject 1:" + marks1);
        System.out.println("Subject 2:" + marks2);
        System.out.println("Subject 3:" + marks3);
        System.out.println("Total marks:" + calculatetotalmarks());
        System.out.println("Percentage:" + calculatepercentage());
        System.out.println("Result:" + passorfail());
    }
}

public class StudentAcademicManagement {
    public static void main(String[] args){
        Student s = new Student(101,"Kishore","CSE",67,90,98);

        s.calculatetotalmarks();
        s.calculatepercentage();
        s.passorfail();
        s.displayDetails();
    }
}
