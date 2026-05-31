package filehandling;

import java.io.*;
import java.util.*;

public class FileManager {

    public static void createFileIfNotExists(String filename) {
        File file = new File(filename);
        if (!file.exists()) {
            try {
                file.getParentFile().mkdirs();
                file.createNewFile();
            } catch (IOException e) {
                System.out.println("Error creating file: " + filename);
            }
        }
    }

    public static void saveRecord(String filename, String data) {
        createFileIfNotExists(filename);
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename, true))) {
            bw.write(data);
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Error saving record: " + e.getMessage());
        }
    }

    public static List<String> loadRecords(String filename) {
        createFileIfNotExists(filename);
        List<String> records = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    records.add(line.trim());
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        return records;
    }

    public static void rewriteFile(String filename, List<String> records) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename, false))) {
            for (String record : records) {
                bw.write(record);
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error updating file: " + e.getMessage());
        }
    }

    public static boolean recordExists(String filename, String id) {
        for (String record : loadRecords(filename)) {
            String[] parts = record.split(",");
            if (parts[0].trim().equals(id)) return true;
        }
        return false;
    }

    public static void deleteRecord(String filename, String id) {
        List<String> records = loadRecords(filename);
        List<String> updated = new ArrayList<>();
        for (String record : records) {
            if (!record.split(",")[0].trim().equals(id)) {
                updated.add(record);
            }
        }
        rewriteFile(filename, updated);
    }
}
