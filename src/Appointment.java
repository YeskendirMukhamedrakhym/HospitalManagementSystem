public class Appointment {
    private Patient patient;
    private Doctor doctor;
    private final AppointmentDetails details;

    public Appointment(Patient patient, Doctor doctor, String date, String time, String room) {
        this.patient = patient;
        this.doctor = doctor;
        this.details = new AppointmentDetails(date, time, room);
    }
    public Patient getPatient() {
        return patient;
    }
    public Doctor getDoctor() {
        return doctor;
    }
    public AppointmentDetails getDetails() {
        return details;
    }
    public void displayInfo() {
        System.out.println("=== Appointment ===");
        if (patient != null) {
            System.out.println("Patient: " + patient.toString());
        }
        else {
            System.out.println("Patient: Not assigned");
        }

        if (doctor != null) {
            System.out.println("Doctor: " + doctor.toString());
        }
        else {
            System.out.println("Doctor: Not assigned");
        }
        System.out.println("Details: " + details.toString());
    }
    @Override
    public String toString() {
        return "Appointment | " + details.toString();
    }
}
