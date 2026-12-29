import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Patient p1 = new Patient("Ali Nurlybek", 24, "Flu", 15000.0);
        Patient p2 = new Patient("Amina Serik", 31, "Migraine", 22000.0);
        Patient p3 = new Patient();
        p3.setName("Dias Akhmet");
        p3.setAge(19);
        p3.setDiagnosis("Sprained ankle");
        p3.addCharge(12000.0);

        Patient[] patients = {p1, p2, p3};

        Doctor d1 = new Doctor("Dr. Arman Kaldykov", 35, "Cardiologist", 450000.0);
        Doctor d2 = new Doctor("Dr. Dana Omarova", 25, "Therapist", 380000.0);
        Doctor d3 = new Doctor();
        d3.setName("Yeldana Utimbetova");
        d3.setAge(99);
        d3.setSpecialization("Traumalogist");
        d3.setSalary(999999.9);

        Doctor[] doctors = {d1, d2, d3};

        Department dep1 = new Department("Therapy & Cardiology", new Doctor[]{d1, d2});
        Department dep2 = new Department("Traumalogy", new Doctor[]{d3});

        Department[] departments = {dep1, dep2};

        Appointment a1 = new Appointment(p1, d2, "2026-12-30", "10:00", "Room 101");
        Appointment a2 = new Appointment(p2, d1, "2026-12-30", "11:00", "Room 203");
        Appointment a3 = new Appointment(p3, d3, "2026-12-31", "09:30", "Room 306");

        Appointment[] appointments = {a1, a2, a3};

        System.out.println("=== PATIENTS ===");
        for (int i = 0; i < patients.length; i++) {
            patients[i].displayInfo();
        }

        System.out.println("\n=== DEPARTMENTS ===");
        for (int i = 0; i < departments.length; i++) {
            departments[i].displayInfo();
        }

        System.out.println("\n=== APPOINTMENTS (BEFORE) ===");
        for (int i = 0; i < appointments.length; i++) {
            appointments[i].displayInfo();
        }

        System.out.println("\n=== CHANGING DOCTOR d1 SPECIALIZATION ===");
        d1.setSpecialization("Senior Cardiologist");
        a2.displayInfo();

        System.out.println("\n=== EXTRA CHECKS ===");
        System.out.println("Pay 5000 for p1: " + p1.payBill(5000.0));
        System.out.println("p1 balance now: " + p1.getOutstandingBalance());
        System.out.println(p1.getShortCard());
        System.out.println(p1.getBasicLabel());

        Person[] people = {p1, p2, p3, d1, d2, d3};
        System.out.println("\n=== ALL PEOPLE (POLYMORPHISM) ===");
        for (int i = 0; i < people.length; i++) {
            people[i].displayInfo();
        }

        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println("\n=== HOSPITAL MENU ===");
            System.out.println("1 - Display all patients");
            System.out.println("2 - Display all doctors");
            System.out.println("3 - Display departments and their doctors");
            System.out.println("4 - Display appointments and their details");
            System.out.println("5 - Find a person by ID");
            System.out.println("6 - Add a patient charge");
            System.out.println("7 - Pay a patient bill");
            System.out.println("8 - Update a doctor's specialization");
            System.out.println("0 - Exit");
            System.out.println("Choose an option: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Error: Please enter a valid number");
                scanner.nextLine();
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch(choice) {
                case 1:
                    System.out.println("\n=== PATIENTS");
                    for (int i = 0; i < patients.length; i++) {
                        patients[i].displayInfo();
                    }
                    break;

                case 2:
                    System.out.println("\n=== DOCTORS ===");
                    for (int i = 0; i < doctors.length; i++) {
                        doctors[i].displayInfo();
                    }
                    break;

                case 3:
                    System.out.println("\n=== DEPARTMENTS ===");
                    for (int i = 0; i < departments.length; i++) {
                        departments[i].displayInfo();
                    }
                    break;

                case 4:
                    System.out.println("\n=== APPOINTMENTS ===");
                    for (int i = 0; i < appointments.length; i++) {
                        appointments[i].displayInfo();
                    }
                    break;

                case 5:
                    System.out.println("Enter person ID: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Error: ID must be an integer.");
                        scanner.nextLine();
                        break;
                    }
                    int searchId = scanner.nextInt();
                    scanner.nextLine();

                    boolean foundPerson = false;
                    for (int i = 0; i < patients.length; i++) {
                        if (patients[i].getId() == searchId) {
                            System.out.println("Found Patient: ");
                            patients[i].displayInfo();
                            foundPerson = true;
                            break;
                        }
                    }
                    if (!foundPerson) {
                        for (int i = 0; i < doctors.length; i++) {
                            if (doctors[i].getId() == searchId) {
                                System.out.println("Found Doctor: ");
                                doctors[i].displayInfo();
                                foundPerson = true;
                                break;
                            }
                        }
                    }
                    if (!foundPerson) {
                        System.out.println("Error: Person with ID " + searchId + "not found.");
                    }
                    break;

                case 6:
                    System.out.println("Enter patient ID: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Error: ID must be an integer.");
                        scanner.nextLine();
                        break;
                    }
                    int chargeId = scanner.nextInt();
                    scanner.nextLine();

                    Patient chargePatient = findPatientById(patients, chargeId);
                    if (chargePatient == null) {
                        System.out.println("Error: Patient with ID " + chargeId + " not found.");
                        break;
                    }

                    System.out.println("Enter charge amount: ");
                    if (!scanner.hasNextDouble()) {
                        System.out.println("Error: Amount must be a number.");
                        scanner.nextLine();
                        break;
                    }
                    double chargeAmount = scanner.nextDouble();
                    scanner.nextLine();

                    if (chargePatient.addCharge(chargeAmount)) {
                        System.out.println("Success: Charge added. New balance: " + chargePatient.getOutstandingBalance());
                    }
                    else {
                        System.out.println("Error: Invalid charge amount.");
                    }
                    break;

                case 7:
                    System.out.println("Enter patient ID: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Error: ID must be an integer.");
                        scanner.nextLine();
                        break;
                    }
                    int payId = scanner.nextInt();
                    scanner.nextLine();

                    Patient payPatient = findPatientById(patients, payId);
                    if (payPatient == null) {
                        System.out.println("Error: Patient with ID " + payId + " not found.");
                        break;
                    }

                    System.out.println("Enter payment amount: ");
                    if (!scanner.hasNextDouble()) {
                        System.out.println("Error: Amount must be a number.");
                        scanner.nextLine();
                        break;
                    }

                    double payAmount = scanner.nextDouble();
                    scanner.nextLine();

                    if (payPatient.payBill(payAmount)) {
                        System.out.println("Success: Payment accepted. New balance: " + payPatient.getOutstandingBalance());
                    }
                    else{
                        System.out.println("Error: Invalid payment amount or exceeds balance.");
                    }
                    break;

                case 8:
                    System.out.println("Enter doctor ID: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Error: ID must be an integer.");
                        scanner.nextLine();
                        break;
                    }
                    int doctorId = scanner.nextInt();
                    scanner.nextLine();

                    Doctor targetDoctor = findDoctorById(doctors, doctorId);
                    if (targetDoctor == null) {
                        System.out.println("Error: Doctor with ID " + doctorId + " not found.");
                        break;
                    }

                    System.out.println("Enter new specialization: ");
                    String newSpec = scanner.nextLine();
                    if (newSpec != null && !newSpec.isBlank()) {
                        targetDoctor.setSpecialization(newSpec);
                        System.out.println("Success: Specialization updated.");
                        targetDoctor.displayInfo();
                    }
                    else {
                        System.out.println("Error: Specialization cannot be blank.");
                    }
                    break;

                case 0:
                    System.out.println("Exiting program");
                    running = false;
                    break;

                default:
                    System.out.println("Error: Invalid option. Choose between 0 and 8.");
                    break;
            }
        }
        scanner.close();
    }
    public static Patient findPatientById(Patient[] patients, int id) {
        for (int i = 0; i < patients.length; i++) {
            if (patients[i].getId() == id) {
                return patients[i];
            }
        }
        return null;
    }

    public static Doctor findDoctorById(Doctor[] doctors, int id) {
        for (int i = 0; i < doctors.length; i++) {
            if (doctors[i].getId() == id) {
                return doctors[i];
            }
        }
        return null;
    }
}