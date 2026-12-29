public class Department {
    private String name;
    private Doctor[] doctors;

    public Department(String name, Doctor[] doctors) {
        if (name != null && !name.isBlank()) {
            this.name = name;
        }
        else {
            this.name = "Not assigned";
        }
        this.doctors = doctors;
    }
    public String getName() {
        return name;
    }
    public Doctor[] getDoctors() {
        return doctors;
    }

    public void displayInfo() {
        System.out.println("=== Department ===" + name + " ===");
        if (doctors == null || doctors.length == 0) {
            System.out.println("No doctors assigned.");
            return;
        }
        for (int i = 0; i < doctors.length; i++) {
            if (doctors[i] != null) {
                doctors[i].displayInfo();
            }
        }
    }
    @Override
    public String toString() {
        return "Department: " + name;
    }   
}
