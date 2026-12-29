package main.java.EncapsulationPolymorphismAbstractInterfaces;
/*
 * Author: Karthick Raja
 * Date: December 29, 2026
 * Program: HospitalPatientManagement
 *
 * Explanation:
 * Demonstrates Patient abstraction, MedicalRecord interface, encapsulated
 * diagnosis/history notes, and polymorphic billing logic.
 */

import java.util.ArrayList;
import java.util.List;

// Interface contract for recording and reading clinical notes
interface MedicalRecord {
    void addRecord(String entry);  // Appends a clinical note
    List<String> viewRecords();    // Returns a safe copy of clinical notes
}

abstract class Patient implements MedicalRecord {
    private final String patientId;                  // Immutable patient ID
    private String name;                             // Patient name
    private int age;                                 // Validated patient age
    private final List<String> records = new ArrayList<>(); // Private medical history

    Patient(String patientId, String name, int age) {
        this.patientId = patientId;
        this.name = name;
        setAge(age);
    }

    public String getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    // Rejects negative ages
    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative.");
        }
        this.age = age;
    }

    // Ignores null/blank entries before storing
    @Override
    public void addRecord(String entry) {
        if (entry != null && !entry.isBlank()) {
            records.add(entry.trim());
        }
    }

    // Defensive copy prevents external callers from mutating internal records
    @Override
    public List<String> viewRecords() {
        return new ArrayList<>(records);
    }

    // Concrete summary method using polymorphic calculateBill()
    public void getPatientDetails() {
        System.out.println("Patient [" + patientId + "] " + name + " (Age: " + age + ")"
                + " | Bill: " + calculateBill()
                + " | Records: " + viewRecords());
    }

    // Subclass-specific billing calculation
    public abstract double calculateBill();
}

class InPatient extends Patient {
    private final int daysAdmitted;  // Number of inpatient days
    private final double dailyRate;  // Room/ward charge per day

    InPatient(String id, String name, int age, int daysAdmitted, double dailyRate) {
        super(id, name, age);
        this.daysAdmitted = Math.max(1, daysAdmitted);
        this.dailyRate = Math.max(0, dailyRate);
    }

    @Override
    public double calculateBill() {
        return daysAdmitted * dailyRate;
    }
}

class OutPatient extends Patient {
    private final double consultationFee; // Flat OPD consultation fee

    OutPatient(String id, String name, int age, double consultationFee) {
        super(id, name, age);
        this.consultationFee = Math.max(0, consultationFee);
    }

    @Override
    public double calculateBill() {
        return consultationFee;
    }
}

public class HospitalPatientManagement {
    public static void main(String[] args) {
        List<Patient> patients = new ArrayList<>();

        Patient p1 = new InPatient("PAT-1", "Karthick Raja", 22, 3, 2500.0);
        p1.addRecord("Diagnosis: Viral fever; IV fluids administered.");

        Patient p2 = new OutPatient("PAT-2", "Kishore", 23, 800.0);
        p2.addRecord("Consultation: Routine checkup.");

        patients.add(p1);
        patients.add(p2);

        // Polymorphic billing and record display
        for (Patient p : patients) {
            p.getPatientDetails();
        }
    }
}
