/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Assignment_Java;
import java.io.*;
import java.util.ArrayList;
/**
 *
 * @author Adrianwong
 */
public class ScheduleFileService {
        // Read schedule data
    public static ArrayList<DoctorSchedule> loadSchedules() {

        ArrayList<DoctorSchedule> list = new ArrayList<>();

        try {
            BufferedReader br =
        new BufferedReader(new FileReader(FileLocation.DOCTOR_SCHEDULE));

            String line;

            // Skip header
            br.readLine();

            while ((line = br.readLine()) != null) {

                String[] data = line.split("\\|");

                if (data.length == 7) {

                    DoctorSchedule schedule =
                            new DoctorSchedule(
                                    data[0],
                                    data[1],
                                    data[2],
                                    data[3],
                                    data[4],
                                    data[5],
                                    data[6]);

                    list.add(schedule);
                }
            }

            br.close();

        } catch (IOException e) {
            System.out.println("Error reading schedule file.");
        }

        return list;
    }


    // Save schedule data
    public static void saveSchedules(
            ArrayList<DoctorSchedule> list) {

        try {
            PrintWriter pw = new PrintWriter(
                    new FileWriter(FileLocation.DOCTOR_SCHEDULE));

            pw.println("scheduleId|doctorId|date|shift|startTime|endTime|status");

            for (DoctorSchedule r : list) {
                pw.println(r);
            }

            pw.close();

        } catch (IOException e) {
            System.out.println("Error saving schedule file.");
        }
    }


    // Check doctor availability
    public static boolean isDoctorShiftAvailable(
            String doctorId,
            String date,
            String shift) {

        ArrayList<DoctorSchedule> list = loadSchedules();

        for (DoctorSchedule r : list) {

            if (r.getDoctorId().equalsIgnoreCase(doctorId)
                    && r.getDate().equalsIgnoreCase(date)
                    && r.getShift().equalsIgnoreCase(shift)) {

                return false;
            }
        }

        return true;
    }
    public static boolean isDoctorAssignedToManager(String doctorId, String managerId) {
    try {
        BufferedReader br = new BufferedReader(
                new FileReader(FileLocation.DOCTOR_ASSIGNMENTS));

        String line;

        while ((line = br.readLine()) != null) {

            String[] data = line.split("\\|");

            if (data.length == 3
        && data[1].trim().equalsIgnoreCase(doctorId.trim())
        && data[2].trim().equalsIgnoreCase(managerId.trim())) {

                br.close();
                return true;
            }
        }

        br.close();

    } catch (IOException e) {
        System.out.println("Error reading doctor assignments.");
    }

    return false;
}
    // Check doctor ID
public static boolean doctorExists(String doctorId) {

    try {
        BufferedReader br = new BufferedReader(
                new FileReader(FileLocation.USERS));

        String line;

        // Skip header
        br.readLine();

        while ((line = br.readLine()) != null) {

            String[] data = line.split("\\|");

            if (data.length == 7
                   && data[0].trim().equalsIgnoreCase(doctorId.trim())
                   && data[6].trim().equalsIgnoreCase("DOCTOR")) {

                br.close();
                return true;
            }
        }

        br.close();

    } catch (IOException e) {
        System.out.println("Error reading users file.");
    }

    return false;
}
}
