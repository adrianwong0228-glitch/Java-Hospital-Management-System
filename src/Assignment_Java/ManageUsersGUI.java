package Assignment_Java;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public final class ManageUsersGUI extends JFrame {

    private static final long serialVersionUID = 1L;

    private final JTextField txtID;
    private final JTextField txtName;
    private final JTextField txtIC;
    private final JTextField txtPhone;
    private final JTextField txtUsername;
    private final JPasswordField txtPassword;

    private final JComboBox<String> cmbRole;

    private final JTable table;
    private final DefaultTableModel tableModel;

    private final String fileName = FileLocation.USERS;

    public ManageUsersGUI() {

        setTitle("Manage Users");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("USER MANAGEMENT", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        mainPanel.add(title, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(7, 2, 5, 5));

        txtID = new JTextField();
        txtName = new JTextField();
        txtIC = new JTextField();
        txtPhone = new JTextField();
        txtUsername = new JTextField();
        txtPassword = new JPasswordField();

        String[] roles = {"PATIENT", "DOCTOR", "MEDICAL_MANAGER", "ADMIN"};
        cmbRole = new JComboBox<String>(roles);

        formPanel.add(new JLabel("User ID (U001/U002/U003):"));
        formPanel.add(txtID);
        formPanel.add(new JLabel("Name:"));
        formPanel.add(txtName);
        formPanel.add(new JLabel("IC Number (12 digits):"));
        formPanel.add(txtIC);
        formPanel.add(new JLabel("Phone Number (10-11 digits):"));
        formPanel.add(txtPhone);
        formPanel.add(new JLabel("Username (4-20 letters/numbers/_):"));
        formPanel.add(txtUsername);
        formPanel.add(new JLabel("Password:"));
        formPanel.add(txtPassword);
        formPanel.add(new JLabel("Role:"));
        formPanel.add(cmbRole);

        String[] columns = {
                "User ID", "Name", "IC Number", "Phone",
                "Username", "Password", "Role"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setAutoCreateRowSorter(true);
        JScrollPane scrollPane = new JScrollPane(table);

        JPanel centrePanel = new JPanel(new BorderLayout(10, 10));
        centrePanel.add(formPanel, BorderLayout.NORTH);
        centrePanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(centrePanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton btnAdd = new JButton("Add User");
        JButton btnUpdate = new JButton("Update User");
        JButton btnDelete = new JButton("Delete User");
        JButton btnClear = new JButton("Clear");
        JButton btnClose = new JButton("Close");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnClear);
        buttonPanel.add(btnClose);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
        loadUsers();

        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addUser();
            }
        });

        btnUpdate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateUser();
            }
        });

        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteUser();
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
                displaySelectedUser();
            }
        });

    }

    private void loadUsers() {
        tableModel.setRowCount(0);

        ArrayList<String> users = FileHandler.readFile(fileName);

        for (int i = 1; i < users.size(); i++) {
            String[] details = users.get(i).split("\\|", -1);
            if (details.length == 7) {
                tableModel.addRow(details);
            }
        }
    }

    private boolean checkEmptyFields() {
        if (txtID.getText().trim().isEmpty()
                || txtName.getText().trim().isEmpty()
                || txtIC.getText().trim().isEmpty()
                || txtPhone.getText().trim().isEmpty()
                || txtUsername.getText().trim().isEmpty()
                || new String(txtPassword.getPassword()).isEmpty()) {

            JOptionPane.showMessageDialog(this, "Please complete all fields.");
            return false;
        }

        return true;
    }

    private boolean validateUserFields() {

        if (!checkEmptyFields()) {
            return false;
        }

        String id = txtID.getText().trim();
        String name = txtName.getText().trim();
        String ic = txtIC.getText().trim();
        String phone = txtPhone.getText().trim();
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());
        String role = cmbRole.getSelectedItem().toString();

        if (!ValidationUtils.isValidUserId(id)) {
            JOptionPane.showMessageDialog(this,
                    "Invalid User ID. Use the format U001, U002, U003, etc.");
            return false;
        }

        if (!ValidationUtils.isValidName(name)) {
            JOptionPane.showMessageDialog(this,
                    "Name may contain letters, spaces, apostrophes, hyphens and periods only. Numbers are not allowed.");
            return false;
        }

        if (!ValidationUtils.isValidIC(ic)) {
            JOptionPane.showMessageDialog(this,
                    "IC Number must contain exactly 12 digits and no letters.");
            return false;
        }

        if (!ValidationUtils.isValidPhone(phone)) {
            JOptionPane.showMessageDialog(this,
                    "Phone Number must contain 10 to 11 digits and no letters.");
            return false;
        }

        if (!ValidationUtils.isValidUsername(username)) {
            JOptionPane.showMessageDialog(this,
                    "Username must be 4-20 characters using letters, numbers or underscore only.");
            return false;
        }

        if (!ValidationUtils.isValidPassword(password)) {
            JOptionPane.showMessageDialog(this,
                    "Password must be at least 8 characters and include uppercase, lowercase and a number.");
            return false;
        }

        return true;
    }

    private boolean hasDuplicateUserValue(ArrayList<String> users,
                                          String selectedID,
                                          String newID,
                                          String ic,
                                          String phone,
                                          String username) {

        for (int i = 1; i < users.size(); i++) {
            String[] details = users.get(i).split("\\|", -1);

            if (details.length != 7) {
                continue;
            }

            if (selectedID != null && details[0].equals(selectedID)) {
                continue;
            }

            if (details[0].equals(newID)) {
                JOptionPane.showMessageDialog(this, "User ID already exists.");
                return true;
            }

            if (details[2].equals(ic)) {
                JOptionPane.showMessageDialog(this, "IC Number already exists.");
                return true;
            }

            if (details[3].equals(phone)) {
                JOptionPane.showMessageDialog(this, "Phone Number already exists.");
                return true;
            }

            if (details[4].equals(username)) {
                JOptionPane.showMessageDialog(this, "Username already exists.");
                return true;
            }
        }

        return false;
    }

    private void addUser() {

        if (!validateUserFields()) {
            return;
        }

        String newID = txtID.getText().trim();
        String name = txtName.getText().trim();
        String ic = txtIC.getText().trim();
        String phone = txtPhone.getText().trim();
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());
        String role = cmbRole.getSelectedItem().toString();

        ArrayList<String> users = FileHandler.readFile(fileName);

        if (hasDuplicateUserValue(users, null, newID, ic, phone, username)) {
            return;
        }

        String newUser = newID + "|" + name + "|" + ic + "|" + phone + "|"
                + username + "|" + password + "|" + role;

        FileHandler.addToFile(fileName, newUser);

        JOptionPane.showMessageDialog(this, "User added successfully.");
        loadUsers();
        clearFields();
    }

    private void updateUser() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a user from the table.");
            return;
        }

        if (!validateUserFields()) {
            return;
        }

        selectedRow = table.convertRowIndexToModel(selectedRow);

        String selectedID = tableModel.getValueAt(selectedRow, 0).toString();
        String newID = txtID.getText().trim();
        String selectedRole = tableModel.getValueAt(selectedRow, 6).toString();
        String newRole = cmbRole.getSelectedItem().toString();

        if (!selectedID.equals(newID)) {
            JOptionPane.showMessageDialog(this,
                    "User ID cannot be changed after creation because other data may reference it.");
            return;
        }

        if (!selectedRole.equals(newRole)) {
            JOptionPane.showMessageDialog(this,
                    "User role cannot be changed after creation because other records may depend on this user's role.");
            return;
        }

        String name = txtName.getText().trim();
        String ic = txtIC.getText().trim();
        String phone = txtPhone.getText().trim();
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());

        ArrayList<String> users = FileHandler.readFile(fileName);

        if (hasDuplicateUserValue(users, selectedID, newID, ic, phone, username)) {
            return;
        }

        for (int i = 1; i < users.size(); i++) {
            String[] details = users.get(i).split("\\|", -1);

            if (details.length == 7 && details[0].equals(selectedID)) {
                users.set(i, selectedID + "|" + name + "|" + ic + "|" + phone + "|"
                        + username + "|" + password + "|" + selectedRole);
                break;
            }
        }

        FileHandler.writeFile(fileName, users);

        JOptionPane.showMessageDialog(this, "User updated successfully.");
        loadUsers();
        clearFields();
    }

    private void deleteUser() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a user.");
            return;
        }

        selectedRow = table.convertRowIndexToModel(selectedRow);

        String selectedID = tableModel.getValueAt(selectedRow, 0).toString();

        if (isUserReferenced(selectedID)) {
            JOptionPane.showMessageDialog(this,
                    "This user cannot be deleted because the ID is still referenced by other records. "
                            + "Delete or update those related records first.");
            return;
        }

        int answer = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete " + selectedID + "?",
                "Delete User",
                JOptionPane.YES_NO_OPTION);

        if (answer != JOptionPane.YES_OPTION) {
            return;
        }

        ArrayList<String> users = FileHandler.readFile(fileName);

        for (int i = 1; i < users.size(); i++) {
            String[] details = users.get(i).split("\\|", -1);

            if (details.length == 7 && details[0].equals(selectedID)) {
                users.remove(i);
                break;
            }
        }

        FileHandler.writeFile(fileName, users);

        JOptionPane.showMessageDialog(this, "User deleted successfully.");
        loadUsers();
        clearFields();
    }

    private boolean isUserReferenced(String userID) {

        return isReferencedInFile(FileLocation.DOCTOR_ASSIGNMENTS, userID, 1)
                || isReferencedInFile(FileLocation.DOCTOR_ASSIGNMENTS, userID, 2)
                || isReferencedInFile(FileLocation.APPOINTMENTS, userID, 1)
                || isReferencedInFile(FileLocation.APPOINTMENTS, userID, 2)
                || isReferencedInFile(FileLocation.LAB_REQUESTS, userID, 1)
                || isReferencedInFile(FileLocation.LAB_REQUESTS, userID, 2)
                || isReferencedInFile(FileLocation.BILLING, userID, 2);
    }

    private boolean isReferencedInFile(String file, String userID, int columnIndex) {

        ArrayList<String> rows = FileHandler.readFile(file);

        for (int i = 1; i < rows.size(); i++) {
            String[] details = rows.get(i).split("\\|", -1);

            if (details.length > columnIndex && details[columnIndex].equals(userID)) {
                return true;
            }
        }

        return false;
    }

    private void displaySelectedUser() {

        int row = table.getSelectedRow();

        if (row == -1) {
            return;
        }

        txtID.setText(table.getValueAt(row, 0).toString());
        txtName.setText(table.getValueAt(row, 1).toString());
        txtIC.setText(table.getValueAt(row, 2).toString());
        txtPhone.setText(table.getValueAt(row, 3).toString());
        txtUsername.setText(table.getValueAt(row, 4).toString());
        txtPassword.setText(table.getValueAt(row, 5).toString());
        cmbRole.setSelectedItem(table.getValueAt(row, 6).toString());

        txtID.setEditable(false);
        cmbRole.setEnabled(false);
    }

    private void clearFields() {

        txtID.setText("");
        txtName.setText("");
        txtIC.setText("");
        txtPhone.setText("");
        txtUsername.setText("");
        txtPassword.setText("");

        cmbRole.setSelectedIndex(0);
        txtID.setEditable(true);
        cmbRole.setEnabled(true);
        table.clearSelection();
    }
}
