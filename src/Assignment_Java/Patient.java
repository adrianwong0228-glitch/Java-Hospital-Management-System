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
 * @author user
 */
public class Patient extends User{
 
    // Constructor
    public Patient(String userId, String name, String icNumber,
                   String phoneNumber, String username,
                   String password) {
        super(userId, name, icNumber, phoneNumber, username, password,"PATIENT");
    }
 
    public void setName(String name) {
        super.setName(name);
    }
 
    public void setIcNumber(String icNumber) {
        super.setIcNumber(icNumber);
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
        System.out.println("User Role: Patient");
    }
 

    public String toFileLine() {        
        return getUserId() + "|" +
               getName() + "|" +
               getIcNumber() + "|" +
               getPhoneNumber() + "|" +
               getUsername() + "|" +
               getPassword() + "|" +
               getRole();
    }
 
    public static Patient fromFileLine(String line) {
        String[] data = line.split("\\|", -1);
        if (data.length != 7) {
            return null;
        }
 
        return new Patient(data[0],data[1],data[2],data[3],data[4],data[5]);
    }

    public static String getNameById(String userId) {
        try {
            BufferedReader read = new BufferedReader(new FileReader(FileLocation.USERS));
            String line;
            while ((line = read.readLine()) != null) {
                if (line.startsWith("UserID"))continue;
                String[] data = line.split("\\|", -1);
                if (data.length == 7 && data[0].equals(userId)) {
                    read.close();
                    return data[1]; 
                }
            }
            read.close();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "File not found");
        }
        return userId;
    }
 
    @Override
    public String toString() {
        return "Patient ID: " + getUserId() +
               "\nName: " + getName() +
               "\nIC Number: " + getIcNumber() +
               "\nPhone: " + getPhoneNumber() +
               "\nUsername: " + getUsername() +
               "\nRole: " + getRole();
    }
}
 