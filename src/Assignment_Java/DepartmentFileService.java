/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Assignment_Java;

/**
 *
 * @author Adrianwong
 */
import java.io.*;
import java.util.ArrayList;

public class DepartmentFileService {

    public static ArrayList<ClinicalDepartment> loadDepartments() {

        ArrayList<ClinicalDepartment> list = new ArrayList<>();

        try {
            BufferedReader br =
                    new BufferedReader(
                            new FileReader(FileLocation.DEPARTMENTS));

            String line;

            // Skip header
            br.readLine();

            while ((line = br.readLine()) != null) {

                String[] data = line.split("\\|");

                ClinicalDepartment department =
                        new ClinicalDepartment(
                                data[0],
                                data[1],
                                data[2]);

                list.add(department);
            }

            br.close();

        } catch (IOException e) {
            System.out.println("Error reading file.");
        }

        return list;
    }


    public static void saveDepartments(
            ArrayList<ClinicalDepartment> list) {

        try {
            PrintWriter pw =
                    new PrintWriter(
                            new FileWriter(FileLocation.DEPARTMENTS));

            pw.println(
                    "departmentId|departmentName|specialization");

            for (ClinicalDepartment d : list) {
                pw.println(d);
            }

            pw.close();

        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }
}
