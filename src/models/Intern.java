package models;

public class Intern extends Person {
    private String department;
    private double stipend;

    public Intern() {
        super();
        this.stipend = 20000.0;
        this.department = "General";
    }

    public Intern(String name, String surname, String department, double stipend) {
        super(name, surname);
        this.department = department;
        this.stipend = stipend;
    }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public double getStipend() { return stipend; }
    public void setStipend(double stipend) { this.stipend = stipend; }

    @Override
    public double getPaymentAmount() {
        return stipend;
    }

    @Override
    public String getPosition() {
        return "Intern";
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
