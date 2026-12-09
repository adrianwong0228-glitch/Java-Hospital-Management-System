/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Assignment_Java;

/**
 *
 * @author user
 */
public class MedicalManager extends User{
    public MedicalManager ( String userId, String name,String icNumber, String phoneNumber, String username, String password){
        super(userId, name, icNumber, phoneNumber, username, password, "MEDICAL_MANAGER");
    }
    
    @Override
    public void displayRole(){
        System.out.println("User Role: Medical Manager");
    }
}
