package Taskw3;

class Patient {

    private int patientId;
    private String name;
    private int age;
    private String disease;
    private double consultationFee;

    
    Patient(int patientId, String name, int age,
            String disease, double consultationFee) {

        this.patientId = patientId;
        this.name = name;
        setAge(age);
        this.disease = disease;
        setConsultationFee(consultationFee);
    }

    
    public int getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age > 0 && age <= 120) {
            this.age = age;
        } else {
            System.out.println("Invalid patient age!");
        }
    }

    public String getDisease() {
        return disease;
    }

    public void setDisease(String disease) {
        this.disease = disease;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(double fee) {
        if (fee > 0) {
            this.consultationFee = fee;
        } else {
            System.out.println("Invalid consultation fee!");
        }
    }

    
    void displayPatient() {
        System.out.println("\n----- PATIENT DETAILS -----");
        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Disease: " + disease);
        System.out.println("Consultation Fee: Rs." + consultationFee);
    }
}

public class HospitalPatientRecords {
    public static void main(String[] args) {

        Patient p1 = new Patient(101, "Madhan", 22,
                                 "Fever", 500);

        p1.displayPatient();

       
        p1.setAge(25);
        p1.setConsultationFee(700);

        System.out.println("\nAfter Updating:");

        p1.displayPatient();

       
        p1.setAge(-5);
        p1.setConsultationFee(-100);
    }
}
