package main;

import filehandling.FileManager;

import java.util.List;

public class MedicalMenu {

    private static final String DIAGNOSIS_FILE = "data/diagnoses.csv";
    private static final String PRESCRIPTION_FILE = "data/prescriptions.csv";

    public static void addDiagnosis() {
        System.out.println("\n-- Add Diagnosis --");
        String id = ConsoleHelper.getInput("Diagnosis ID");
        String patientId = ConsoleHelper.getInput("Patient ID");
        String doctorId = ConsoleHelper.getInput("Doctor ID");
        String date = ConsoleHelper.getInput("Date");
        String description = ConsoleHelper.getInput("Description");

        if (id.isEmpty() || patientId.isEmpty() || description.isEmpty()) {
            System.out.println("ID, Patient ID and Description are required.");
            ConsoleHelper.pause();
            return;
        }

        String record = id + "," + patientId + "," + doctorId + "," + date + "," + description;
        FileManager.saveRecord(DIAGNOSIS_FILE, record);
        System.out.println("Diagnosis added successfully.");
        ConsoleHelper.pause();
    }

    public static void addPrescription() {
        System.out.println("\n-- Add Prescription --");
        String id = ConsoleHelper.getInput("Prescription ID");
        String patientId = ConsoleHelper.getInput("Patient ID");
        String doctorId = ConsoleHelper.getInput("Doctor ID");
        String medicine = ConsoleHelper.getInput("Medicine Name");
        String dosage = ConsoleHelper.getInput("Dosage");
        String date = ConsoleHelper.getInput("Date");

        if (id.isEmpty() || patientId.isEmpty() || medicine.isEmpty()) {
            System.out.println("ID, Patient ID and Medicine are required.");
            ConsoleHelper.pause();
            return;
        }

        String record = id + "," + patientId + "," + doctorId + "," + medicine + "," + dosage + "," + date;
        FileManager.saveRecord(PRESCRIPTION_FILE, record);
        System.out.println("Prescription added successfully.");
        ConsoleHelper.pause();
    }

    public static void viewRecords() {
        System.out.println("\n-- View Medical Records --");
        String patientId = ConsoleHelper.getInput("Enter Patient ID");

        // Show diagnoses
        System.out.println("\nDiagnoses:");
        ConsoleHelper.printLine();
        List<String> diagnoses = FileManager.loadRecords(DIAGNOSIS_FILE);
        boolean found = false;
        for (String r : diagnoses) {
            String[] p = r.split(",", -1);
            if (p[1].trim().equals(patientId)) {
                System.out.println("ID          : " + p[0]);
                System.out.println("Doctor      : " + p[2]);
                System.out.println("Date        : " + p[3]);
                System.out.println("Description : " + p[4]);
                ConsoleHelper.printLine();
                found = true;
            }
        }
        if (!found) System.out.println("No diagnoses found.");

        System.out.println("\nPrescriptions:");
        ConsoleHelper.printLine();
        List<String> prescriptions = FileManager.loadRecords(PRESCRIPTION_FILE);
        found = false;
        for (String r : prescriptions) {
            String[] p = r.split(",", -1);
            if (p[1].trim().equals(patientId)) {
                System.out.println("ID       : " + p[0]);
                System.out.println("Doctor   : " + p[2]);
                System.out.println("Medicine : " + p[3]);
                System.out.println("Dosage   : " + p[4]);
                System.out.println("Date     : " + p[5]);
                ConsoleHelper.printLine();
                found = true;
            }
        }
        if (!found) System.out.println("No prescriptions found.");
        ConsoleHelper.pause();
    }
}