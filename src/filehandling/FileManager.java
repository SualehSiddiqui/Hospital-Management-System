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
        try (FileWriter fw = new FileWriter(filename, true);
             BufferedWriter bw = new BufferedWriter(fw)) {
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
        try (FileWriter fw = new FileWriter(filename, false);
             BufferedWriter bw = new BufferedWriter(fw)) {
            for (String record : records) {
                bw.write(record);
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error updating file: " + e.getMessage());
        }
    }

    public static boolean recordExists(String filename, String id) {
        List<String> records = loadRecords(filename);
        for (String record : records) {
            String[] parts = record.split(",");
            if (parts[0].trim().equals(id)) return true;
        }
        return false;
    }

    public static void deleteRecord(String filename, String id) {
        List<String> records = loadRecords(filename);
        List<String> updated = new ArrayList<>();
        for (String record : records) {
            String[] parts = record.split(",");
            if (!parts[0].trim().equals(id)) {
                updated.add(record);
            }
        }
        rewriteFile(filename, updated);
    }

    public static void updateRecord(String filename, String id, String newData) {
        List<String> records = loadRecords(filename);
        List<String> updated = new ArrayList<>();
        for (String record : records) {
            String[] parts = record.split(",");
            if (parts[0].trim().equals(id)) {
                updated.add(newData);
            } else {
                updated.add(record);
            }
        }
        rewriteFile(filename, updated);
    }
}