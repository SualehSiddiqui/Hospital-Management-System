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
        try {
            FileWriter fw = new FileWriter(filename, true);
            fw.write(data + "\n");
            fw.close();
        } catch (IOException e) {
            System.out.println("Error saving record");
        }
    }

    public static List<String> loadRecords(String filename) {
        createFileIfNotExists(filename);
        List<String> records = new ArrayList<>();
        try {
            File file = new File(filename);
            Scanner sc = new Scanner(file);

            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                if (!line.trim().isEmpty()) {
                    records.add(line.trim());
                }
            }
            sc.close();
        } catch (FileNotFoundException e) {
            System.out.println("Error reading file");
        }
        return records;
    }

    public static void rewriteFile(String filename, List<String> records) {

        try {
            FileWriter fw = new FileWriter(filename);

            for (String record : records) {
                fw.write(record + "\n");
            }

            fw.close();
        } catch (IOException e) {
            System.out.println("Error updating file");
        }
    }

    public static boolean recordExists(String filename, String id) {
        for (String record : loadRecords(filename)) {
            String[] parts = record.split(",");
            if (parts[0].trim().equals(id))
                return true;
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
}
