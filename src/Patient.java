public class Patient extends Person implements Billable {
    private String diagnosis;
    private double outstandingBalance;

    public Patient() {
        super();
        this.diagnosis = "Not assigned";
        this.outstandingBalance = 0.0;
    }
    public Patient(String name, int age, String diagnosis, double outstandingBalance) {
        super(name, age);
        if (diagnosis != null && !diagnosis.isBlank()) {
            this.diagnosis = diagnosis;
        }
        else {
            this.diagnosis = "Not assigned";
        }
        if (Double.isFinite(outstandingBalance) && outstandingBalance >= 0) {
            this.outstandingBalance = outstandingBalance;
        }
        else {
            this.outstandingBalance = 0.0;
        }
    }
    public String getDiagnosis() {
        return diagnosis;
    }
    public void setDiagnosis(String diagnosis) {
        if (diagnosis != null && !diagnosis.isBlank()) {
            this.diagnosis = diagnosis;
        }
    }
    public double getOutstandingBalance() {
        return outstandingBalance;
    }
    private boolean isValidPositiveAmount(double amount) {
        return Double.isFinite(amount) && amount > 0;
    }
    @Override
    public boolean addCharge(double amount) {
        if (!isValidPositiveAmount(amount)) {
            return false;
        }
        double newBalance = this.outstandingBalance + amount;
        if (!Double.isFinite(newBalance)) {
            return false;
        }
        this.outstandingBalance = newBalance;
        return true;
    }
    @Override
    public boolean payBill(double amount) {
        if (!isValidPositiveAmount(amount) || amount > this.outstandingBalance) {
            return false;
        }
        this.outstandingBalance -= amount;
        return true;
    }
    public String getShortCard() {
        return "Patient #" + id + ": " + getName() + " (" + getAge() + " y.o), Diagnosis: " + diagnosis;
    }
    @Override
    public void displayInfo() {
        System.out.println(this.toString());
    }
    @Override
    public String toString() {
        return super.toString() + ", Diagnosis: " + diagnosis + ", OutstandingBalance: " + outstandingBalance;
    }
}
