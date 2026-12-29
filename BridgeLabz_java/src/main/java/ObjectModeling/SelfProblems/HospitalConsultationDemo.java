package main.java.ObjectModeling.SelfProblems;
/*
 * Author: Karthick Raja
 * Date: December 29, 2026
 * Program: HospitalConsultationDemo
 *
 * Explanation:
 * Models many-to-many association and communication between Doctor and
 * Patient through Doctor.consult(), coordinated within a Hospital.
 */

import java.util.ArrayList;
import java.util.List;

class Patient {
    private final String patientId; // Patient identifier
    private final String name;      // Patient name
    private final List<Doctor> consultedDoctors = new ArrayList<>(); // Associated doctors

    Patient(String patientId, String name) {
        this.patientId = patientId;
        this.name = name;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }

    // Records a doctor consultation without duplicates
    void recordDoctor(Doctor doctor) {
        if (doctor != null && !consultedDoctors.contains(doctor)) {
            consultedDoctors.add(doctor);
        }
    }

    public void viewDoctors() {
        System.out.println("Patient " + name + " consulted doctors:");
        for (Doctor d : consultedDoctors) {
            System.out.println("  - Dr. " + d.getName() + " (" + d.getSpecialization() + ")");
        }
    }
}

class Doctor {
    private final String doctorId;       // Doctor ID
    private final String name;           // Doctor name
    private final String specialization; // Clinical specialty
    private final List<Patient> patients = new ArrayList<>(); // Associated patients

    Doctor(String doctorId, String name, String specialization) {
        this.doctorId = doctorId;
        this.name = name;
        this.specialization = specialization;
    }

    public String getName() {
        return name;
    }

    public String getSpecialization() {
        return specialization;
    }

    // Links Doctor and Patient bidirectionally and logs consultation notes
    public void consult(Object patientObj, String notes) {
        if (!(patientObj instanceof Patient)) {
            System.out.println("Consultation skipped: invalid Patient.");
            return;
        }
        Patient patient = (Patient) patientObj;
        if (!patients.contains(patient)) {
            patients.add(patient);
        }
        patient.recordDoctor(this);
        System.out.println("Consultation: Dr. " + name + " (" + specialization + ") saw "
                + patient.getName() + " [" + patient.getPatientId() + "] -> " + notes);
    }

    public void viewPatients() {
        System.out.println("Dr. " + name + " patients:");
        for (Patient p : patients) {
            System.out.println("  - " + p.getName() + " (" + p.getPatientId() + ")");
        }
    }
}

class Hospital {
    private final String hospitalName; // Hospital name
    private final List<Doctor> doctors = new ArrayList<>();   // Registered doctors
    private final List<Patient> patients = new ArrayList<>(); // Admitted patients

    Hospital(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    public void registerDoctor(Doctor doctor) {
        if (doctor != null && !doctors.contains(doctor)) {
            doctors.add(doctor);
        }
    }

    public void admitPatient(Patient patient) {
        if (patient != null && !patients.contains(patient)) {
            patients.add(patient);
        }
    }

    public void displaySummary() {
        System.out.println("Hospital: " + hospitalName
                + " | Doctors: " + doctors.size()
                + " | Patients: " + patients.size());
    }
}

public class HospitalConsultationDemo {
    public static void main(String[] args) {
        Hospital hospital = new Hospital("SRM General Hospital");

        Doctor cardio = new Doctor("DOC-1", "Karthik", "Cardiology");
        Doctor ortho = new Doctor("DOC-2", "Divya", "Orthopedics");

        Patient p1 = new Patient("PAT-1", "Kishore");
        Patient p2 = new Patient("PAT-2", "Amsavigneshwari");

        hospital.registerDoctor(cardio);
        hospital.registerDoctor(ortho);
        hospital.admitPatient(p1);
        hospital.admitPatient(p2);

        // Many-to-many consultations
        cardio.consult(p1, "ECG normal; advised hydration.");
        ortho.consult(p1, "Mild ankle sprain; brace prescribed.");
        cardio.consult(p2, "Routine BP check.");

        hospital.displaySummary();
        p1.viewDoctors();
        cardio.viewPatients();
    }
}
