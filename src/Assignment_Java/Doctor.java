/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Assignment_Java;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import javax.swing.JOptionPane;
/**
 *
 * @author Jin Siang
 */
public class Doctor extends User{
    private String userId;
    private String name;
    private String icNumber;
    private String phoneNumber;
    private String username;
    private String password;
    private String role;
    
    public Doctor(String userId, String name, String icNumber, String phoneNumber, String username,String password)
    {
        super(userId, name, icNumber, phoneNumber, username, password, "DOCTOR");
    }
    
    public void setPhoneNumber(String phoneNumber) {
        super.setPhoneNumber(phoneNumber);
    }
 
    public void setUsername(String username) {
        super.setUsername(username);
    }
 
    public void setPassword(String password) {
        super.setPassword(password);
    }
 
    @Override
    public void displayRole() {
        System.out.println("User Role: Doctor");
    }
    
    public String toFileLine() {
        return userId + "|" +name + "|" +icNumber + "|" +phoneNumber + "|" +username + "|" +password + "|" +role;
    }
    public static Doctor fromFileLine(String line){
        String[] data = line.split("\\|", -1);

        if (data.length != 7) 
        {
            return null;
        }

        return new Doctor(data[0],data[1],data[2],data[3],data[4],data[5]);
    }
    public static Doctor findById(String doctorId) {
        try {
            BufferedReader read = new BufferedReader(new FileReader(FileLocation.USERS));
            String line;
            while ((line = read.readLine()) != null) {
                if (line.startsWith("UserID")) continue; 
                String[] data = line.split("\\|", -1);
                if (data.length == 7 && data[0].equals(doctorId) && data[6].equalsIgnoreCase("DOCTOR")) {
                    read.close();
                    return fromFileLine(line);
                }
            }
            read.close();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error reading user data: " + e.getMessage());
        }
        return null;
    }
}
