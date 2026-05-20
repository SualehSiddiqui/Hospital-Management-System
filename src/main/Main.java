package main;
import auth.LoginManager;

public class Main {

    public static void main(String[] args) {

        boolean running = true;

        while (running) {

            String[] session = LoginManager.login();

            if (session == null) {
                System.out.println("--------------------------");
                System.out.println("HOSPITAL MANAGEMENT SYSTEM");
                System.out.println("--------------------------");
                System.out.println("  1. Try Again");
                System.out.println("  0. Exit");
                System.out.println("--------------------------");

                int choice = ConsoleHelper.getMenuChoice(0, 1);

                if (choice == 0) {
                    running = false;
                }
                continue;
            }

            String userId   = session[0];
            String username = session[1];
            String role     = session[2];

            boolean loggedIn = true;

            while (loggedIn) {
                switch (role) {
                    case "Admin":
                        loggedIn = showAdminMenu(username);
                        break;
                    case "Doctor":
                        loggedIn = showDoctorMenu(username);
                        break;
                    case "Patient":
                        loggedIn = showPatientMenu(username);
                        break;
                    default:
                        ConsoleHelper.printError("Unknown role. Logging out.");
                        loggedIn = false;
                }
            }
        }

        System.out.println("--------------------------");
        System.out.println("Thank you!");
        System.out.println("--------------------------");
    }

    private static boolean showAdminMenu(String username) {
        System.out.println("--------------------------");
        System.out.println("ADMIN DASHBOARD");
        System.out.println("--------------------------");

        System.out.println("Logged in as: " + username);
        System.out.println("--------------------------");

        System.out.println("1. Manage Patients");
        System.out.println("2. Manage Doctors");
        System.out.println("3. Manage Nurses");
        System.out.println("4. Ward & Bed Management");
        System.out.println("5. Billing");
        System.out.println("0. Logout");

        int choice = ConsoleHelper.getMenuChoice(0, 5);

        switch (choice) {
            case 1:
                // PatientManager.showMenu();
                ConsoleHelper.printInfo("Patient Management");
                break;
            case 2:
                // DoctorManager.showMenu();
                ConsoleHelper.printInfo("Doctor Management");
                break;
            case 3:
                // NurseManager.showMenu();
                ConsoleHelper.printInfo("Nurse Management");
                break;
            case 4:
                // WardManager.showMenu();
                ConsoleHelper.printInfo("Ward & Bed Management");
                break;
            case 5:
                // BillingManager.showMenu();
                ConsoleHelper.printInfo("Billing");
                break;
            case 0:
                return false;
        }
        return true;
    }

    private static boolean showDoctorMenu(String username) {
        System.out.println("--------------------------");
        System.out.println("DOCTOR DASHBOARD");
        System.out.println("--------------------------");

        System.out.println("  Logged in as: " + username);
        System.out.println("--------------------------");

        System.out.println("1. View My Appointments");
        System.out.println("2. View Assigned Patients");
        System.out.println("3. Add Diagnosis");
        System.out.println("4. Add Prescription");
        System.out.println("0. Logout");

        int choice = ConsoleHelper.getMenuChoice(0, 4);

        switch (choice) {
            case 1:
                ConsoleHelper.printInfo("View Appointments");
                break;
            case 2:
                ConsoleHelper.printInfo("View Assigned Patients");
                break;
            case 3:
                ConsoleHelper.printInfo("Add Diagnosis");
                break;
            case 4:
                ConsoleHelper.printInfo("Add Prescription");
                break;
            case 0:
                return false;
        }
        return true;
    }

    private static boolean showPatientMenu(String username) {
        System.out.println("--------------------------");
        System.out.println("PATIENT DASHBOARD");
        System.out.println("--------------------------");

        System.out.println("  Logged in as: " + username);
        System.out.println("--------------------------");

        System.out.println("1. View My Appointments");
        System.out.println("2. Book Appointment");
        System.out.println("3. Cancel Appointment");
        System.out.println("4. View Medical Records");
        System.out.println("5. View My Bill");
        System.out.println("0. Logout");

        int choice = ConsoleHelper.getMenuChoice(0, 5);

        switch (choice) {
            case 1:
                ConsoleHelper.printInfo("View Appointments");
                break;
            case 2:
                ConsoleHelper.printInfo("Book Appointment");
                break;
            case 3:
                ConsoleHelper.printInfo("Cancel Appointment");
                break;
            case 4:
                ConsoleHelper.printInfo("View Medical Records");
                break;
            case 5:
                ConsoleHelper.printInfo("View My Bill");
                break;
            case 0:
                return false;
        }
        return true;
    }
}