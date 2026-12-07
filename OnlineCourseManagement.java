package Taskw3;

class Course {

    int courseId;
    String courseName;
    double courseFee;

    Course(int courseId, String courseName, double courseFee) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.courseFee = courseFee;
    }

    void displayCourse() {
        System.out.println("Course ID: " + courseId);
        System.out.println("Course Name: " + courseName);
        System.out.println("Course Fee: Rs." + courseFee);
    }
}


class OnlineCourse extends Course {

    String platformName;
    int duration;

    OnlineCourse(int id, String name, double fee,
                 String platformName, int duration) {

        super(id, name, fee);
        this.platformName = platformName;
        this.duration = duration;
    }

    
    double calculateFee() {
        return courseFee + 500;
    }

    void displayCourse() {
        System.out.println("\n----- ONLINE COURSE -----");
        super.displayCourse();
        System.out.println("Platform: " + platformName);
        System.out.println("Duration: " + duration + " Months");
        System.out.println("Final Fee: Rs." + calculateFee());
    }
}


class OfflineCourse extends Course {

    String classroomLocation;
    String batchTiming;

    OfflineCourse(int id, String name, double fee,
                  String classroomLocation, String batchTiming) {

        super(id, name, fee);
        this.classroomLocation = classroomLocation;
        this.batchTiming = batchTiming;
    }

    
    double calculateFee() {
        return courseFee + 2000;
    }

    void displayCourse() {
        System.out.println("\n----- OFFLINE COURSE -----");
        super.displayCourse();
        System.out.println("Classroom: " + classroomLocation);
        System.out.println("Batch Timing: " + batchTiming);
        System.out.println("Final Fee: Rs." + calculateFee());
    }
}


public class OnlineCourseManagement {

    public static void main(String[] args) {

        OnlineCourse online = new OnlineCourse(
            101, "Java Full Stack", 10000,
            "Udemy", 6
        );

        OfflineCourse offline = new OfflineCourse(
            102, "Python Programming", 12000,
            "Hyderabad", "9 AM - 12 PM"
        );

        online.displayCourse();

        offline.displayCourse();
    }
}

