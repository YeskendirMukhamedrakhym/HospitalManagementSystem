public class Doctor extends Person {
    private String specialization;
    private double salary;
    public Doctor() {
        super();
        this.specialization = "Not assigned";
        this.salary = 0.0;
    }
    public Doctor(String name, int age, String specialization, double salary) {
        super(name, age);
        if (specialization != null && !specialization.isBlank()) {
            this.specialization = specialization;
        }
        else {
            this.specialization = "Not assigned";
        }
        if (Double.isFinite(salary) && salary >= 0) {
            this.salary = salary;
        }
        else {
            this.salary = 0.0;
        }
    }
    public String getSpecialization() {
        return specialization;
    }
    public void setSpecialization(String specialization) {
        if (specialization != null && !specialization.isBlank()) {
            this.specialization = specialization;
        }
    }
    public double getSalary() {
        return salary;
    }
    public void setSalary(double salary) {
        if (Double.isFinite(salary) && salary >= 0) {
            this.salary = salary;
        }
    }
    @Override
    public void displayInfo() {
        System.out.println(this.toString());
    }
    @Override
    public String toString() {
        return super.toString() + ", Specialization: " + specialization + ", Salary: " + salary;
    }
}
