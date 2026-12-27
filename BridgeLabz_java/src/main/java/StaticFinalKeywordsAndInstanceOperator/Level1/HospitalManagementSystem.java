package main.java.StaticFinalKeywordsAndInstanceOperator.Level1;
/*
 * Author: Karthick Raja
 * Date: December 27, 2026
 * Program: HospitalManagementSystem
 *
 * Explanation:
 * Defines a Patient class demonstrating static members (hospitalName,
 * totalPatients, getTotalPatients), a final patientID field, 'this' for
 * constructor initialization, and an 'instanceof' guard before displaying
 * patient records in HospitalManagementSystem.
 */

class Patient {
    // Shared hospital name across all Patient instances
    static String hospitalName = "SRM General Hospital";

    // Running count of admitted patients
    private static int totalPatients = 0;

    // Immutable patient ID uniquely identifying each patient
    final String patientID;

    // Instance fields unique to each patient
    String name;
    int age;
    String ailment;

    // Parameterized constructor using 'this' to initialize fields and increment count
    public Patient(String name, int age, String ailment, String patientID) {
        this.name = name;
        this.age = age;
        this.ailment = ailment;
        this.patientID = patientID;
        totalPatients++;
    }

    // Static method displaying the total number of patients admitted
    public static void getTotalPatients() {
        System.out.println("Total Patients Admitted: " + totalPatients);
    }

    // Displays this patient's details alongside the shared hospital name
    public void displayPatientDetails() {
        System.out.println("Hospital: " + hospitalName
                + " | Patient ID: " + patientID
                + " | Name: " + name
                + " | Age: " + age
                + " | Ailment: " + ailment);
    }
}

public class HospitalManagementSystem {
    // Checks runtime type via instanceof before casting and displaying details
    public static void displayIfPatient(Object obj) {
        if (obj instanceof Patient) {
            Patient patient = (Patient) obj;
            patient.displayPatientDetails();
        } else {
            System.out.println("Provided object is not an instance of Patient.");
        }
    }

    public static void main(String[] args) {
        // Admit two patients with unique final IDs
        Patient p1 = new Patient("Karthick Raja", 22, "Seasonal cold", "PAT101");
        Patient p2 = new Patient("rajesh", 23, "fever", "PAT102");

        // Display records using instanceof guards
        displayIfPatient(p1);
        displayIfPatient(p2);
        displayIfPatient("Not a patient");

        // Display total admitted patients via static method
        Patient.getTotalPatients();
    }
}
