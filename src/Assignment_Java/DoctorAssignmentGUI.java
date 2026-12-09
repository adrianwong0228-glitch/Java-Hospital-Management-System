package Assignment_Java;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public final class DoctorAssignmentGUI extends JFrame {

    private static final long serialVersionUID = 1L;

    private final JComboBox<String> cmbDoctor;
    private final JComboBox<String> cmbMedicalManager;
    private final JTextField txtAssignmentID;
    private final JLabel lblSummary;

    private final JTable table;
    private final DefaultTableModel tableModel;

    private final String userFile = FileLocation.USERS;
    private final String assignmentFile = FileLocation.DOCTOR_ASSIGNMENTS;
    
    public DoctorAssignmentGUI() {

        setTitle("Doctor Assignment");
        setSize(1050, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("DOCTOR ASSIGNMENT", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        mainPanel.add(title, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));

        txtAssignmentID = new JTextField();
        cmbDoctor = new JComboBox<String>();
        cmbMedicalManager = new JComboBox<String>();

        formPanel.add(new JLabel("Assignment ID (DA001):"));
        formPanel.add(txtAssignmentID);
        formPanel.add(new JLabel("Doctor:"));
        formPanel.add(cmbDoctor);
        formPanel.add(new JLabel("Medical Manager:"));
        formPanel.add(cmbMedicalManager);

        JPanel topPanel = new JPanel(new BorderLayout(5, 5));
        topPanel.add(formPanel, BorderLayout.CENTER);

        lblSummary = new JLabel("Each doctor can be assigned to one Medical Manager.");
        lblSummary.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
        topPanel.add(lblSummary, BorderLayout.SOUTH);

        String[] columns = {
                "Assignment ID", "Doctor ID", "Doctor Name", "Medical Manager ID", "Medical Manager Name"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setAutoCreateRowSorter(true);
        table.setRowHeight(24);

        JPanel centrePanel = new JPanel(new BorderLayout(10, 10));
        centrePanel.add(topPanel, BorderLayout.NORTH);
        centrePanel.add(new JScrollPane(table), BorderLayout.CENTER);
        mainPanel.add(centrePanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton btnAdd = new JButton("Add");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnClear = new JButton("Clear");
        JButton btnClose = new JButton("Close");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnClear);
        buttonPanel.add(btnClose);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        loadDoctorsAndMedicalManagers();
        loadAssignments();

        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addAssignment();
            }
        });

        btnUpdate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateAssignment();
            }
        });

        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteAssignment();
            }
        });

        btnClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearFields();
            }
        });

        btnClose.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                displaySelectedAssignment();
            }
        });

    }

    private void loadDoctorsAndMedicalManagers() {

        cmbDoctor.removeAllItems();
        cmbMedicalManager.removeAllItems();

        ArrayList<String> users = FileHandler.readFile(userFile);

        for (int i = 1; i < users.size(); i++) {
            String[] details = users.get(i).split("\\|", -1);

            if (details.length == 7) {
                String userID = details[0];
                String name = details[1];
                String role = details[6];

                if (role.equals("DOCTOR")) {
                    cmbDoctor.addItem(userID + " - " + name);
                } else if (role.equals("MEDICAL_MANAGER")) {
                    cmbMedicalManager.addItem(userID + " - " + name);
                }
            }
        }
    }

    private void loadAssignments() {

        tableModel.setRowCount(0);
        ArrayList<String> assignments = FileHandler.readFile(assignmentFile);

        for (int i = 1; i < assignments.size(); i++) {
            String[] details = assignments.get(i).split("\\|", -1);

            if (details.length == 3) {
                tableModel.addRow(new Object[] {
                        details[0],
                        details[1],
                        findUserName(details[1], "DOCTOR"),
                        details[2],
                        findUserName(details[2], "MEDICAL_MANAGER")
                });
            }
        }

        lblSummary.setText("Total assignments: " + tableModel.getRowCount()
                + "    |    Each doctor can be assigned to one Medical Manager.");
    }

    private String findUserName(String userID, String expectedRole) {

        ArrayList<String> users = FileHandler.readFile(userFile);

        for (int i = 1; i < users.size(); i++) {
            String[] details = users.get(i).split("\\|", -1);

            if (details.length == 7
                    && details[0].equals(userID)
                    && details[6].equals(expectedRole)) {
                return details[1];
            }
        }

        return "User not found";
    }

    private boolean validateAssignmentFields() {

        String assignmentID = txtAssignmentID.getText().trim();

        if (assignmentID.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Assignment ID.");
            return false;
        }

        if (!ValidationUtils.isValidAssignmentId(assignmentID)) {
            JOptionPane.showMessageDialog(this,
                    "Assignment ID must use the format DA001, DA002, etc.");
            return false;
        }

        if (cmbDoctor.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Please select a doctor.");
            return false;
        }

        if (cmbMedicalManager.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Please select a Medical Manager.");
            return false;
        }

        return true;
    }

    private void addAssignment() {

        if (!validateAssignmentFields()) {
            return;
        }

        String assignmentID = txtAssignmentID.getText().trim();
        String doctorID = extractFirstField(cmbDoctor.getSelectedItem().toString());
        String medicalManagerID = extractFirstField(cmbMedicalManager.getSelectedItem().toString());

        ArrayList<String> assignments = FileHandler.readFile(assignmentFile);

        for (int i = 1; i < assignments.size(); i++) {
            String[] details = assignments.get(i).split("\\|", -1);

            if (details.length == 3) {
                if (details[0].equals(assignmentID)) {
                    JOptionPane.showMessageDialog(this, "Assignment ID already exists.");
                    return;
                }

                if (details[1].equals(doctorID)) {
                    JOptionPane.showMessageDialog(this,
                            "This doctor already has a Medical Manager.");
                    return;
                }
            }
        }

        FileHandler.addToFile(assignmentFile,
                assignmentID + "|" + doctorID + "|" + medicalManagerID);

        JOptionPane.showMessageDialog(this, "Doctor assigned successfully.");
        loadAssignments();
        clearFields();
    }

    private void updateAssignment() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select an assignment to update.");
            return;
        }

        if (!validateAssignmentFields()) {
            return;
        }

        String oldAssignmentID = table.getValueAt(selectedRow, 0).toString();
        String newAssignmentID = txtAssignmentID.getText().trim();
        String doctorID = extractFirstField(cmbDoctor.getSelectedItem().toString());
        String medicalManagerID = extractFirstField(cmbMedicalManager.getSelectedItem().toString());

        ArrayList<String> assignments = FileHandler.readFile(assignmentFile);

        for (int i = 1; i < assignments.size(); i++) {
            String[] details = assignments.get(i).split("\\|", -1);

            if (details.length != 3 || details[0].equals(oldAssignmentID)) {
                continue;
            }

            if (details[0].equals(newAssignmentID)) {
                JOptionPane.showMessageDialog(this,
                        "Assignment ID already exists.");
                return;
            }

            if (details[1].equals(doctorID)) {
                JOptionPane.showMessageDialog(this,
                        "This doctor already has another Medical Manager.");
                return;
            }
        }

        String updatedAssignment = newAssignmentID + "|" + doctorID + "|" + medicalManagerID;

        for (int i = 1; i < assignments.size(); i++) {
            String[] details = assignments.get(i).split("\\|", -1);

            if (details.length == 3 && details[0].equals(oldAssignmentID)) {
                assignments.set(i, updatedAssignment);
                break;
            }
        }

        FileHandler.writeFile(assignmentFile, assignments);

        JOptionPane.showMessageDialog(this, "Assignment updated successfully.");
        loadAssignments();
        clearFields();
    }

    private void deleteAssignment() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select an assignment to delete.");
            return;
        }

        String assignmentID = table.getValueAt(selectedRow, 0).toString();

        int answer = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete " + assignmentID + "?",
                "Delete Assignment",
                JOptionPane.YES_NO_OPTION);

        if (answer != JOptionPane.YES_OPTION) {
            return;
        }

        ArrayList<String> assignments = FileHandler.readFile(assignmentFile);

        for (int i = 1; i < assignments.size(); i++) {
            String[] details = assignments.get(i).split("\\|", -1);

            if (details.length == 3 && details[0].equals(assignmentID)) {
                assignments.remove(i);
                break;
            }
        }

        FileHandler.writeFile(assignmentFile, assignments);

        JOptionPane.showMessageDialog(this, "Assignment deleted successfully.");
        loadAssignments();
        clearFields();
    }

    private void displaySelectedAssignment() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            return;
        }

        String assignmentID = table.getValueAt(selectedRow, 0).toString();
        String doctorID = table.getValueAt(selectedRow, 1).toString();
        String medicalManagerID = table.getValueAt(selectedRow, 3).toString();

        txtAssignmentID.setText(assignmentID);
        selectDoctor(doctorID);
        selectMedicalManager(medicalManagerID);
        txtAssignmentID.setEditable(true);
    }

    private void selectDoctor(String doctorID) {
        for (int i = 0; i < cmbDoctor.getItemCount(); i++) {
            String item = cmbDoctor.getItemAt(i);

            if (item.startsWith(doctorID + " - ")) {
                cmbDoctor.setSelectedIndex(i);
                return;
            }
        }
    }

    private void selectMedicalManager(String medicalManagerID) {
        for (int i = 0; i < cmbMedicalManager.getItemCount(); i++) {
            String item = cmbMedicalManager.getItemAt(i);

            if (item.startsWith(medicalManagerID + " - ")) {
                cmbMedicalManager.setSelectedIndex(i);
                return;
            }
        }
    }

    private String extractFirstField(String text) {
        int dash = text.indexOf(" - ");
        return dash == -1 ? text : text.substring(0, dash);
    }

    private void clearFields() {
        txtAssignmentID.setText("");

        if (cmbDoctor.getItemCount() > 0) {
            cmbDoctor.setSelectedIndex(0);
        }

        if (cmbMedicalManager.getItemCount() > 0) {
            cmbMedicalManager.setSelectedIndex(0);
        }

        txtAssignmentID.setEditable(true);
        table.clearSelection();
    }
}
