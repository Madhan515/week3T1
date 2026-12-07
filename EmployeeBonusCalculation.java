package Taskw3;


class EmployeeBonus {

    double calculateBonus(double salary, int rating) {
        return salary * rating * 0.05;
    }

    double calculateExperienceBonus(double salary, int experience) {
        return salary * experience * 0.02;
    }

    
    double calculateBonus(double salary, int rating, int experience) {
        return salary * rating * experience * 0.01;
    }

    public static void main(String[] args) {

        EmployeeBonus emp = new EmployeeBonus();

        double salary = 30000;

        System.out.println("Bonus based on performance: " + emp.calculateBonus(salary, 4));

        System.out.println("Bonus based on experience: " + emp.calculateExperienceBonus(salary, 5));

        System.out.println("Bonus based on performance and experience: " + emp.calculateBonus(salary, 4, 5));
    }
}

