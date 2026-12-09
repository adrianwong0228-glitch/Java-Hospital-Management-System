package Assignment_Java;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public final class AdminDashboard extends JFrame {

    private static final long serialVersionUID = 1L;

    public AdminDashboard(Admin admin) {

        setTitle("Admin Dashboard");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel =
                new JPanel(new BorderLayout(20, 20));

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        30, 40, 30, 40));

        JLabel lblTitle =
                new JLabel(
                        "ADMIN DASHBOARD",
                        SwingConstants.CENTER);

        lblTitle.setFont(
                new Font("Arial", Font.BOLD, 24));

        JLabel lblWelcome =
                new JLabel(
                        "Welcome, " + admin.getName()
                                + " (" + admin.getUserId() + ")",
                        SwingConstants.CENTER);

        JPanel topPanel =
                new JPanel(new GridLayout(2, 1));

        topPanel.add(lblTitle);
        topPanel.add(lblWelcome);

        JPanel buttonPanel =
                new JPanel(new GridLayout(0, 2, 20, 20));

        JButton btnUsers =
                new JButton("Manage Users");

        JButton btnDoctor =
                new JButton("Doctor Assignment");

        JButton btnAssets =
                new JButton("Manage Hospital Assets");

        JButton btnRates =
                new JButton("Rates & Insurance");

        JButton btnBilling =
                new JButton("Billing");

        JButton btnLabRequests =
                new JButton("Lab Requests");

        buttonPanel.add(btnUsers);
        buttonPanel.add(btnDoctor);
        buttonPanel.add(btnAssets);
        buttonPanel.add(btnRates);
        buttonPanel.add(btnBilling);
        buttonPanel.add(btnLabRequests);

        JButton btnLogout =
                new JButton("Logout");

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(buttonPanel, BorderLayout.CENTER);
        mainPanel.add(btnLogout, BorderLayout.SOUTH);

        add(mainPanel);


        btnUsers.addActionListener(new ActionListener() {

            @Override

            public void actionPerformed(ActionEvent e) {
                ManageUsersGUI manageUsersGUI = new ManageUsersGUI();
                manageUsersGUI.setVisible(true);
            }
        });


        btnDoctor.addActionListener(new ActionListener() {

            @Override

            public void actionPerformed(ActionEvent e) {
                DoctorAssignmentGUI doctorAssignmentGUI = new DoctorAssignmentGUI();
                doctorAssignmentGUI.setVisible(true);
            }
        });


        btnAssets.addActionListener(new ActionListener() {

            @Override

            public void actionPerformed(ActionEvent e) {
                ManageAssetsGUI manageAssetsGUI = new ManageAssetsGUI();
                manageAssetsGUI.setVisible(true);
            }
        });


        btnRates.addActionListener(new ActionListener() {

            @Override

            public void actionPerformed(ActionEvent e) {
                RatesInsuranceGUI ratesInsuranceGUI = new RatesInsuranceGUI();
                ratesInsuranceGUI.setVisible(true);
            }
        });


        btnBilling.addActionListener(new ActionListener() {

            @Override

            public void actionPerformed(ActionEvent e) {
                BillingGUI billingGUI = new BillingGUI();
                billingGUI.setVisible(true);
            }
        });


        btnLabRequests.addActionListener(new ActionListener() {

            @Override

            public void actionPerformed(ActionEvent e) {
                LabRequestGUI labRequestGUI = new LabRequestGUI();
                labRequestGUI.setVisible(true);
            }
        });


        btnLogout.addActionListener(new ActionListener() {

            @Override

            public void actionPerformed(ActionEvent e) {

                dispose();
                LoginGUI loginGUI = new LoginGUI();
                loginGUI.setVisible(true);
            }
        });

    }
}
