package auth;

import filehandling.FileManager;
import main.ConsoleHelper;

import java.util.List;

public class LoginManager {

    private static final String CREDENTIALS_FILE = "data/credentials.csv";
    private static final int MAX_ATTEMPTS = 3;

    public static String[] login() {
        int attempts = 0;
        while (attempts < MAX_ATTEMPTS) {
            System.out.println("--- Login ---");
            String username = ConsoleHelper.getInput("Username");
            String password = ConsoleHelper.getInput("Password");

            String[] result = validate(username, password);
            if (result != null) {
                System.out.println("Login successful! Welcome, " + username + ".");
                return result;
            }
            attempts++;
            int remaining = MAX_ATTEMPTS - attempts;
            if (remaining > 0) {
                System.out.println("Invalid credentials. " + remaining + " attempt(s) left.");
            }
        }
        System.out.println("Too many failed attempts.");
        return null;
    }

    private static String[] validate(String username, String password) {
        FileManager.createFileIfNotExists(CREDENTIALS_FILE);
        List<String> records = FileManager.loadRecords(CREDENTIALS_FILE);
        for (String record : records) {
            String[] parts = record.split(",");
            if (parts.length < 4) continue;
            if (parts[1].trim().equals(username) && parts[2].trim().equals(password)) {
                return new String[]{parts[0].trim(), parts[1].trim(), parts[3].trim()};
            }
        }
        return null;
    }
}