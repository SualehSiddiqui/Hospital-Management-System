package auth;

import main.ConsoleHelper;
import java.io.*;
import java.util.*;

public class LoginManager {

    private static final String CREDENTIALS_FILE = "data/credentials.csv";
    private static final int MAX_ATTEMPTS = 3;

    public static String[] login() {
        System.out.println("--------------------------");
        System.out.println("HOSPITAL MANAGEMENT SYSTEM");
        System.out.println("--------------------------");
        System.out.println("Please login to continue.");

        int attempts = 0;

        while (attempts < MAX_ATTEMPTS) {

            String username = ConsoleHelper.getInput("Username");
            String password = ConsoleHelper.getInput("Password");

            String[] result = validateCredentials(username, password);

            if (result != null) {
                ConsoleHelper.printSuccess("Login successful! Welcome " + username + ".");
                return result; // returns [userId, username, role]
            }

            attempts++;
            handleFailedAttempts(attempts);
        }

        // Max attempts reached
        ConsoleHelper.printError("Maximum login attempts reached. Returning to main menu.");
        return null;
    }

    public static String[] validateCredentials(String username, String password) {
        createFileIfNotExists();

        try (BufferedReader reader = new BufferedReader(new FileReader(CREDENTIALS_FILE))) {
            String line;
            boolean firstLine = true;

            while ((line = reader.readLine()) != null) {

                if (firstLine) {
                    firstLine = false;
                    continue;
                }

                if (line.trim().isEmpty())
                    continue;

                String[] parts = line.split(",");
                if (parts.length < 4) continue;

                String fileUserId   = parts[0].trim();
                String fileUsername = parts[1].trim();
                String filePassword = parts[2].trim();
                String fileRole     = parts[3].trim();

                if (fileUsername.equals(username) && filePassword.equals(password)) {
                    return new String[]{fileUserId, fileUsername, fileRole};
                }
            }

        } catch (IOException e) {
            ConsoleHelper.printError("Could not read credentials file: " + e.getMessage());
        }

        return null;
    }

    // ── Handle failed login attempts ─────────────────────────
    public static void handleFailedAttempts(int attempts) {
        int remaining = MAX_ATTEMPTS - attempts;
        if (remaining > 0) {
            ConsoleHelper.printError("Invalid username or password. " + remaining + " attempts remaining.");
        }
    }

    private static void createFileIfNotExists() {
        File file = new File(CREDENTIALS_FILE);
        if (!file.exists()) {
            try {
                file.getParentFile().mkdirs();
                FileWriter writer = new FileWriter(file);
                writer.write("userId,username,password,role\n");
                writer.write("A001,admin,admin123,Admin\n");
                writer.close();
                ConsoleHelper.printInfo("Credentials file created with default admin account.");
            } catch (IOException e) {
                ConsoleHelper.printError("Could not create credentials file: " + e.getMessage());
            }
        }
    }
}