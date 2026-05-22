package main;

import filehandling.FileManager;

import java.util.List;
import java.util.ArrayList;

public class AppointmentMenu {

    private static final String FILE = "data/appointments.csv";

    public static void show() {
        boolean running = true;
        while (running) {
            System.out.println("\n--- Appointment Management ---");
            System.out.println("1. Book Appointment");
            System.out.println("2. Cancel Appointment");
            System.out.println("3. View All Appointments");
            System.out.println("0. Back");
            ConsoleHelper.printLine();

            int choice = ConsoleHelper.getMenuChoice(0, 3);
            switch (choice) {
                case 1:
                    book();
                    break;
                case 2:
                    cancel();
                    break;
                case 3:
                    viewAll();
                    break;
                case 0:
                    running = false;
                    break;
            }
        }
    }

    public static void book() {
        System.out.println("\n-- Book Appointment --");
        String id = ConsoleHelper.getInput("Appointment ID");
        String patientId = ConsoleHelper.getInput("Patient ID");
        String doctorId = ConsoleHelper.getInput("Doctor ID");
        String date = ConsoleHelper.getInput("Date (e.g. 2026-05-10)");
        String timeSlot = ConsoleHelper.getInput("Time Slot (e.g. 10:00AM)");
        String notes = ConsoleHelper.getInput("Notes (optional)");

        if (id.isEmpty() || patientId.isEmpty() || doctorId.isEmpty() || date.isEmpty()) {
            System.out.println("ID, Patient ID, Doctor ID and Date are required.");
            ConsoleHelper.pause();
            return;
        }

        if (FileManager.recordExists(FILE, id)) {
            System.out.println("Appointment ID already exists.");
            ConsoleHelper.pause();
            return;
        }

        // Format: appointmentId,patientId,doctorId,date,timeSlot,status,notes
        String record = id + "," + patientId + "," + doctorId + ","
                + date + "," + timeSlot + ",Scheduled," + notes;
        FileManager.saveRecord(FILE, record);
        System.out.println("Appointment booked successfully.");
        ConsoleHelper.pause();
    }

    public static void cancel() {
        System.out.println("\n-- Cancel Appointment --");
        String id = ConsoleHelper.getInput("Appointment ID to cancel");

        if (!FileManager.recordExists(FILE, id)) {
            System.out.println("Appointment not found.");
            ConsoleHelper.pause();
            return;
        }

        List<String> records = FileManager.loadRecords(FILE);
        List<String> updated = new ArrayList<>();
        for (String r : records) {
            String[] p = r.split(",", -1);
            if (p[0].trim().equals(id)) {
                p[5] = "Cancelled";
                updated.add(String.join(",", p));
            } else {
                updated.add(r);
            }
        }
        FileManager.rewriteFile(FILE, updated);
        System.out.println("Appointment cancelled.");
        ConsoleHelper.pause();
    }

    public static void viewAll() {
        System.out.println("\n-- All Appointments --");
        List<String> records = FileManager.loadRecords(FILE);
        if (records.isEmpty()) {
            System.out.println("No appointments found.");
        } else {
            ConsoleHelper.printLine();
            for (String r : records) {
                String[] p = r.split(",", -1);
                System.out.println("ID        : " + p[0]);
                System.out.println("Patient   : " + p[1]);
                System.out.println("Doctor    : " + p[2]);
                System.out.println("Date      : " + p[3]);
                System.out.println("Time      : " + p[4]);
                System.out.println("Status    : " + p[5]);
                ConsoleHelper.printLine();
            }
        }
        ConsoleHelper.pause();
    }
}