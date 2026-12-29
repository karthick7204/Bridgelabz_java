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

// Contract for maintaining private clinical notes
interface MedicalRecord {
    void addRecord(String entry);
    List<String> viewRecords();
}

abstract class Patient implements MedicalRecord {
    private final String patientId;
    private String name;
    private int age;
    private final List<String> records = new ArrayList<>(); // Encapsulated clinical history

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

    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative.");
        }
        this.age = age;
    }

    @Override
    public void addRecord(String entry) {
        if (entry != null && !entry.isBlank()) {
            records.add(entry.trim());
        }
    }

    @Override
    public List<String> viewRecords() {
        return new ArrayList<>(records); // Defensive copy
    }

    public void getPatientDetails() {
        System.out.println("Patient [" + patientId + "] " + name + " (Age: " + age + ")"
                + " | Bill: " + calculateBill()
                + " | Records: " + viewRecords());
    }

    public abstract double calculateBill();
}

class InPatient extends Patient {
    private final int daysAdmitted;
    private final double dailyRate;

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
    private final double consultationFee;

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

        for (Patient p : patients) {
            p.getPatientDetails();
        }
    }
}
