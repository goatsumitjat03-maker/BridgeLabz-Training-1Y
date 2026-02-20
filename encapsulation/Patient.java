abstract class Patient {
    private int patientId;
    private String name;
    private int age;

    public Patient(int patientId, String name, int age) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
    }

    public int getPatientId() { return patientId; }
    public String getName() { return name; }
    public int getAge() { return age; }

    public abstract double calculateBill();

    public void getPatientDetails() {
        System.out.println("ID: " + patientId + ", Name: " + name + ", Age: " + age);
    }
}

interface MedicalRecord {
    void addRecord(String record);
    void viewRecords();
}

class InPatient extends Patient implements MedicalRecord {
    private double dailyRate;
    private int days;
    private String record;

    public InPatient(int id, String name, int age, double dailyRate, int days) {
        super(id, name, age);
        this.dailyRate = dailyRate;
        this.days = days;
    }

    public double calculateBill() { return dailyRate * days; }
    public void addRecord(String record) { this.record = record; }
    public void viewRecords() { System.out.println("Record: " + record); }
}

class OutPatient extends Patient implements MedicalRecord {
    private double consultationFee;
    private String record;

    public OutPatient(int id, String name, int age, double consultationFee) {
        super(id, name, age);
        this.consultationFee = consultationFee;
    }

    public double calculateBill() { return consultationFee; }
    public void addRecord(String record) { this.record = record; }
    public void viewRecords() { System.out.println("Record: " + record); }
}

public class MainHospital {
    public static void main(String[] args) {
        Patient p1 = new InPatient(1, "Amit", 30, 2000, 5);
        Patient p2 = new OutPatient(2, "Sumit", 25, 500);
        p1.getPatientDetails();
        System.out.println("Bill: " + p1.calculateBill());
        p2.getPatientDetails();
        System.out.println("Bill: " + p2.calculateBill());
    }
}