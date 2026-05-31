package main;

import filehandling.FileManager;

import java.util.*;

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
        String blood = ConsoleHelper.getInput("Blood Group");
        String address = ConsoleHelper.getInput("Address");

        if (id.isEmpty() || name.isEmpty()) {
            System.out.println("ID and Name are required.");
            return;
        }
        if (FileManager.recordExists(FILE, id)) {
            System.out.println("Patient ID already exists.");
            return;
        }

        String record = id + "," + name + "," + age + "," + gender + "," + phone + ","
                + blood + "," + address + ",false,,";
        FileManager.saveRecord(FILE, record);

        String credentials = id + "," + name + "," + id + ",Patient";
        FileManager.saveRecord("data/credentials.csv", credentials);

        System.out.println("Patient added. Username: " + name + " | Password: " + id);
    }

    public static void viewAll() {
        System.out.println("\n-- All Patients --");
        List<String> records = FileManager.loadRecords(FILE);
        if (records.isEmpty()) {
            System.out.println("No patients found.");
            return;
        }
        for (String r : records) {
            String[] p = r.split(",", -1);
            System.out.println("-----------------------------");
            System.out.println("ID    : " + p[0]);
            System.out.println("Name  : " + p[1]);
            System.out.println("Age   : " + p[2]);
            System.out.println("Gender: " + p[3]);
            System.out.println("Blood : " + p[5]);
            System.out.println("Status: " + (p[7].equals("true") ? "Admitted" : "Not Admitted"));
        }
        System.out.println("-----------------------------");
    }

    public static void update() {
        System.out.println("\n-- Update Patient --");
        String id = ConsoleHelper.getInput("Patient ID to update");
        if (!FileManager.recordExists(FILE, id)) {
            System.out.println("Patient not found.");
            return;
        }
        String name = ConsoleHelper.getInput("New Name (leave blank to keep)");
        String phone = ConsoleHelper.getInput("New Phone (leave blank to keep)");
        String address = ConsoleHelper.getInput("New Address (leave blank to keep)");

        List<String> records = FileManager.loadRecords(FILE);
        List<String> updated = new ArrayList<>();
        for (String r : records) {
            String[] p = r.split(",", -1);
            if (p[0].trim().equals(id)) {
                if (!name.isEmpty()) p[1] = name;
                if (!phone.isEmpty()) p[4] = phone;
                if (!address.isEmpty()) p[6] = address;
                updated.add(String.join(",", p));
            } else {
                updated.add(r);
            }
        }
        FileManager.rewriteFile(FILE, updated);
        System.out.println("Patient updated.");
    }

    public static void delete() {
        System.out.println("\n-- Delete Patient --");
        String id = ConsoleHelper.getInput("Patient ID to delete");
        if (!FileManager.recordExists(FILE, id)) {
            System.out.println("Patient not found.");
            return;
        }
        FileManager.deleteRecord(FILE, id);
        System.out.println("Patient deleted.");
    }
}
