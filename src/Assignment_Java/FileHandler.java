package Assignment_Java;

import java.io.*;
import java.util.ArrayList;

public final class FileHandler {

    public static void ensureFile(String fileName, String header) {

        File file = new File(fileName);

        File folder = file.getParentFile();
        if (folder != null && !folder.exists()) {
            folder.mkdirs();
        }

        try {
            if (!file.exists() || file.length() == 0) {
                try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                    writer.write(header);
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            System.out.println("Cannot create file: " + fileName);
        }
    }

    public static ArrayList<String> readFile(String fileName) {
        ArrayList<String> data = new ArrayList<String>();

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    data.add(line);
                }
            }
        } catch (IOException e) {
            System.out.println("Cannot read file: " + fileName);
        }

        return data;
    }

    public static void writeFile(String fileName, ArrayList<String> data) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (String line : data) {
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Cannot write file: " + fileName);
        }
    }

    public static void addToFile(String fileName, String data) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
            writer.write(data);
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Cannot write file: " + fileName);
        }
    }
}
