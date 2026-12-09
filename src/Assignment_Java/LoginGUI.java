package Assignment_Java;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public final class LoginGUI extends JFrame {

    private static final long serialVersionUID = 1L;

    private final JTextField txtUsername;
    private final JPasswordField txtPassword;

    public LoginGUI() {

        setTitle("Hospital Management System");
        setSize(450, 320);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(7, 1, 10, 10));
        panel.setBorder(
                BorderFactory.createEmptyBorder(
                        30, 60, 30, 60));

        JLabel lblTitle =
                new JLabel(
                        "APU MEDICAL CENTRE",
                        SwingConstants.CENTER);

        lblTitle.setFont(
                new Font("Arial", Font.BOLD, 20));

        JLabel lblLogin =
                new JLabel(
                        "Login",
                        SwingConstants.CENTER);

        txtUsername = new JTextField();
        txtPassword = new JPasswordField();

        JButton btnLogin = new JButton("Login");

        panel.add(lblTitle);
        panel.add(lblLogin);
        panel.add(new JLabel("Username:"));
        panel.add(txtUsername);
        panel.add(new JLabel("Password:"));
        panel.add(txtPassword);
        panel.add(btnLogin);

        add(panel);

        btnLogin.addActionListener(new ActionListener() {

            @Override

            public void actionPerformed(ActionEvent e) {
                login();
            }
        });

    }


    private void login() {

        String username =
                txtUsername.getText().trim();

        String password =
                new String(txtPassword.getPassword());

        if (username.isEmpty() || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter username and password.");

            return;
        }

        ArrayList<String> users =
                FileHandler.readFile(FileLocation.USERS);

        boolean found = false;
        
        for (int i = 1; i < users.size(); i++) {

            String[] details =
                    users.get(i).split("\\|");

            if (details.length == 7) {

                if (details[4].equals(username)
                        && details[5].equals(password)) {

                    String userId = details[0];
                    String name = details[1];
                    String icNumber = details[2];
                    String phoneNumber = details[3];
                    String role = details[6];

                    found = true;

                    JOptionPane.showMessageDialog(
                            this,
                            "Login successful.");

                    dispose();
                    
                    switch(role){
                        case "ADMIN" -> {
                            Admin admin = new Admin(
                                    userId, name, icNumber, phoneNumber, username, password);
                            admin.displayRole();
 
                            AdminDashboard dashboard = new AdminDashboard(admin);
                            dashboard.setVisible(true);
                        }
                        case "MEDICAL_MANAGER" -> {
                            MedicalManager manager = new MedicalManager(
                                    userId, name, icNumber, phoneNumber, username, password);
                            manager.displayRole();
 
                            MedicalManagerDashboard dashboard =
                                    new MedicalManagerDashboard(manager.getUserId());
                            dashboard.setVisible(true);
                        }
                        case "DOCTOR" -> {
                            Doctor doctor = new Doctor(
                                    userId, name, icNumber, phoneNumber, username, password);
                            doctor.displayRole();
 
                            DoctorMenu menu = new DoctorMenu();
                            menu.setDoctorId(doctor.getUserId());
                            menu.setVisible(true);
                        }
                        case "PATIENT" -> {
                            Patient patient = new Patient(
                                    userId, name, icNumber, phoneNumber, username, password);
                            patient.displayRole();
 
                            Patient_Menu menu = new Patient_Menu();
                            menu.setPatientId(patient.getUserId());
                            menu.setVisible(true);
                        }
                        default -> JOptionPane.showMessageDialog(
                                null,
                                "Unknown role \"" + role + "\" for this account. Please contact the administrator.");
                    }
                    break;
                }
            }
        }

        if (!found) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid username or password.");
        }
    }
}
