package main;

import filehandling.FileManager;

import java.util.List;
import java.util.ArrayList;

public class PatientMenu {

    private static final String FILE = "data/patients.csv";

    public static void show() {
        boolean running = true;
        while (running) {
            System.out.println("\n--- Patient Management ---");
            System.out.println("1. Add Patient");
            System.out.println("2. View All Patients");
            System.out.println("3. Update Patient");
            System.out.println("4. Delete Patient");
            System.out.println("0. Back");
            ConsoleHelper.printLine();

            int choice = ConsoleHelper.getMenuChoice(0, 4);
            switch (choice) {
                case 1:
                    add();
                    break;
                case 2:
                    viewAll();
                    break;
                case 3:
                    update();
                    break;
                case 4:
                    delete();
                    break;
                case 0:
                    running = false;
                    break;
            }
        }
    }

    public static void add() {
        System.out.println("\n-- Add Patient --");
        String id = ConsoleHelper.getInput("Patient ID");
        String name = ConsoleHelper.getInput("Name");
        int age = ConsoleHelper.getIntInput("Age");
        String gender = ConsoleHelper.getInput("Gender");
        String phone = ConsoleHelper.getInput("Phone");
        String bloodGroup = ConsoleHelper.getInput("Blood Group");
        String address = ConsoleHelper.getInput("Address");

        if (id.isEmpty() || name.isEmpty()) {
            System.out.println("ID and Name are required.");
            ConsoleHelper.pause();
            return;
        }

        if (FileManager.recordExists(FILE, id)) {
            System.out.println("Patient ID already exists.");
            ConsoleHelper.pause();
            return;
        }

        // Format: id,name,age,gender,phone,bloodGroup,address,isAdmitted,wardId,admissionDate,dischargeDate
        String record = id + "," + name + "," + age + "," + gender + "," + phone + ","
                + bloodGroup + "," + address + ",false,,,";
        FileManager.saveRecord(FILE, record);
        System.out.println("Patient added successfully.");
        ConsoleHelper.pause();
    }

    public static void viewAll() {
        System.out.println("\n-- All Patients --");
        List<String> records = FileManager.loadRecords(FILE);
        if (records.isEmpty()) {
            System.out.println("No patients found.");
        } else {
            ConsoleHelper.printLine();
            for (String r : records) {
                String[] p = r.split(",");
                System.out.println("ID     : " + p[0]);
                System.out.println("Name   : " + p[1]);
                System.out.println("Age    : " + p[2]);
                System.out.println("Gender : " + p[3]);
                System.out.println("Phone  : " + p[4]);
                System.out.println("Blood  : " + p[5]);
                System.out.println("Status : " + (p[7].equals("true") ? "Admitted" : "Not Admitted"));
                ConsoleHelper.printLine();
            }
        }
        ConsoleHelper.pause();
    }

    public static void update() {
        System.out.println("\n-- Update Patient --");
        String id = ConsoleHelper.getInput("Enter Patient ID to update");
        if (!FileManager.recordExists(FILE, id)) {
            System.out.println("Patient not found.");
            ConsoleHelper.pause();
            return;
        }

        String name = ConsoleHelper.getInput("New Name");
        String phone = ConsoleHelper.getInput("New Phone");
        String address = ConsoleHelper.getInput("New Address");

        List<String> records = FileManager.loadRecords(FILE);
        List<String> updated = new ArrayList<>();
        for (String r : records) {
            String[] p = r.split(",");
            if (p[0].trim().equals(id)) {
                // Keep existing values for fields not being updated
                p[1] = name.isEmpty() ? p[1] : name;
                p[4] = phone.isEmpty() ? p[4] : phone;
                p[6] = address.isEmpty() ? p[6] : address;
                updated.add(String.join(",", p));
            } else {
                updated.add(r);
            }
        }
        FileManager.rewriteFile(FILE, updated);
        System.out.println("Patient updated successfully.");
        ConsoleHelper.pause();
    }

    public static void delete() {
        System.out.println("\n-- Delete Patient --");
        String id = ConsoleHelper.getInput("Enter Patient ID to delete");
        if (!FileManager.recordExists(FILE, id)) {
            System.out.println("Patient not found.");
            ConsoleHelper.pause();
            return;
        }
        FileManager.deleteRecord(FILE, id);
        System.out.println("Patient deleted successfully.");
        ConsoleHelper.pause();
    }
}