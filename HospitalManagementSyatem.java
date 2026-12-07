package Taskw3;


class Person {

    private int id;
    private String name;
    private int age;

    Person(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}

class Doctor extends Person {

    private String specialization;
    private double consultationFee;

    Doctor(int id, String name, int age,
           String specialization, double consultationFee) {

        super(id, name, age);
        this.specialization = specialization;
        this.consultationFee = consultationFee;
    }

    public String getSpecialization() {
        return specialization;
    }

    public double getConsultationFee() {
        return consultationFee;
    }
}

class Patient extends Person {

    private String disease;

    Patient(int id, String name, int age, String disease) {

        super(id, name, age);
        this.disease = disease;
    }

    public String getDisease() {
        return disease;
    }
}

class Appointment {

    private Doctor doctor;
    private Patient patient;
    private String appointmentDate;
    private String timeSlot;

    Appointment(Doctor doctor, Patient patient,
                String appointmentDate, String timeSlot) {

        this.doctor = doctor;
        this.patient = patient;
        this.appointmentDate = appointmentDate;
        this.timeSlot = timeSlot;
    }

    void displayAppointment() {

        System.out.println("\n----- APPOINTMENT DETAILS -----");

        System.out.println("Doctor Name: " + doctor.getName());
        System.out.println("Specialization: " + doctor.getSpecialization());

        System.out.println("Patient Name: " + patient.getName());
        System.out.println("Patient Age: " + patient.getAge());
        System.out.println("Disease: " + patient.getDisease());

        System.out.println("Appointment Date: " + appointmentDate);
        System.out.println("Time Slot: " + timeSlot);

        System.out.println("Consultation Fee: Rs." +
                doctor.getConsultationFee());
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public String getAppointmentDate() {
        return appointmentDate;
    }

    public String getTimeSlot() {
        return timeSlot;
    }
}

class Hospital {

    private String hospitalName;
    private java.util.ArrayList<Appointment> appointments =
            new java.util.ArrayList<>();

    Hospital(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    void bookAppointment(Appointment newAppointment) {

        for (Appointment appointment : appointments) {

            if (appointment.getDoctor().getId()
                    == newAppointment.getDoctor().getId()
                    && appointment.getAppointmentDate()
                    .equals(newAppointment.getAppointmentDate())
                    && appointment.getTimeSlot()
                    .equalsIgnoreCase(newAppointment.getTimeSlot())) {

                System.out.println("Appointment slot is already booked!");
                return;
            }
        }

        appointments.add(newAppointment);

        System.out.println("Appointment booked successfully!");
    }

    void displayAppointments() {

        System.out.println("\n===== " + hospitalName + " =====");

        for (Appointment appointment : appointments) {
            appointment.displayAppointment();
        }
    }
}
public class HospitalManagementSyatem {

    public static void main(String[] args) {

        Doctor doctor = new Doctor(
                101, "Dr. Kumar", 40,
                "Cardiologist", 800
        );

        Patient patient1 = new Patient(
                201, "Madhan", 22, "Heart Checkup"
        );

        Patient patient2 = new Patient(
                202, "Arun", 25, "Chest Pain"
        );

        Hospital hospital = new Hospital("City Care Hospital");

        Appointment appointment1 = new Appointment(
                doctor, patient1, "10-12-2026", "10:00 AM"
        );

        Appointment appointment2 = new Appointment(
                doctor, patient2, "10-12-2026", "10:00 AM"
        );

        Appointment appointment3 = new Appointment(
                doctor, patient2, "10-12-2026", "11:00 AM"
        );

        hospital.bookAppointment(appointment1);

        hospital.bookAppointment(appointment2);

        hospital.bookAppointment(appointment3);

        hospital.displayAppointments();
    }
}

