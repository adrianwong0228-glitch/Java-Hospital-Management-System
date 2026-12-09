package Assignment_Java;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Locale;

public final class BillingGUI extends JFrame {

    private static final long serialVersionUID = 1L;

    private final JTextField txtBillingID;
    private final JTextField txtAmount;

    private final JComboBox<String> cmbAppointment;
    private final JComboBox<String> cmbRate;
    private final JComboBox<String> cmbInsurance;
    private final JComboBox<String> cmbStatus;

    private final JTable table;
    private final DefaultTableModel tableModel;

    private final String billingFile = FileLocation.BILLING;
    private final String appointmentFile = FileLocation.APPOINTMENTS;
    private final String rateFile = FileLocation.CONSULTATION_RATES;
    private final String insuranceFile = FileLocation.INSURANCE;

    public BillingGUI() {

        setTitle("Billing");
        setSize(950, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("BILLING", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        mainPanel.add(title, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 10));

        txtBillingID = new JTextField();
        cmbAppointment = new JComboBox<String>();
        cmbRate = new JComboBox<String>();
        cmbInsurance = new JComboBox<String>();
        txtAmount = new JTextField();
        txtAmount.setEditable(false);

        String[] statuses = {"UNPAID", "PAID"};
        cmbStatus = new JComboBox<String>(statuses);

        formPanel.add(new JLabel("Billing ID (B001):"));
        formPanel.add(txtBillingID);
        formPanel.add(new JLabel("Appointment:"));
        formPanel.add(cmbAppointment);
        formPanel.add(new JLabel("Consultation Rate:"));
        formPanel.add(cmbRate);
        formPanel.add(new JLabel("Insurance:"));
        formPanel.add(cmbInsurance);
        formPanel.add(new JLabel("Total Amount (RM):"));
        formPanel.add(txtAmount);
        formPanel.add(new JLabel("Status:"));
        formPanel.add(cmbStatus);

        String[] columns = {
                "Billing ID", "Appt ID", "Patient ID",
                "Rate ID", "Insurance ID", "Amount (RM)", "Status"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setAutoCreateRowSorter(true);

        JPanel centrePanel = new JPanel(new BorderLayout(10, 10));
        centrePanel.add(formPanel, BorderLayout.NORTH);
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

        loadAppointments();
        loadRates();
        loadInsurance();
        loadBilling();

        cmbRate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                autoCalculateAmount();
            }
        });

        cmbInsurance.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                autoCalculateAmount();
            }
        });

        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addBilling();
            }
        });

        btnUpdate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateBilling();
            }
        });

        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteBilling();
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
                displaySelectedBilling();
            }
        });

        setVisible(true);
    }

    private void loadAppointments() {

        cmbAppointment.removeAllItems();
        ArrayList<String> appointments = FileHandler.readFile(appointmentFile);

        for (int i = 1; i < appointments.size(); i++) {
            String[] details = appointments.get(i).split("\\|", -1);

            if (details.length == 5) {
                cmbAppointment.addItem(details[0] + " - " + details[1] + " - "
                        + details[2] + " - " + details[3]);
            }
        }

        if (cmbAppointment.getItemCount() == 0) {
            cmbAppointment.addItem("NO APPOINTMENTS AVAILABLE");
        }
    }

    private void loadRates() {

        cmbRate.removeAllItems();
        ArrayList<String> rates = FileHandler.readFile(rateFile);

        for (int i = 1; i < rates.size(); i++) {
            String[] details = rates.get(i).split("\\|", -1);

            if (details.length == 3) {
                cmbRate.addItem(details[0] + " - " + details[1] + " - RM " + details[2]);
            }
        }
    }

    private void loadInsurance() {

        cmbInsurance.removeAllItems();
        cmbInsurance.addItem("NONE - No Insurance - Coverage 0%");

        ArrayList<String> insurance = FileHandler.readFile(insuranceFile);

        for (int i = 1; i < insurance.size(); i++) {
            String[] details = insurance.get(i).split("\\|", -1);

            // Only accepted insurance can be selected for a billing record.
            if (details.length == 4 && details[3].equals("ACCEPTED")) {
                cmbInsurance.addItem(details[0] + " - " + details[1]
                        + " - Coverage " + details[2] + "%");
            }
        }
    }

    private void loadBilling() {

        tableModel.setRowCount(0);
        ArrayList<String> billing = FileHandler.readFile(billingFile);

        for (int i = 1; i < billing.size(); i++) {
            String[] details = billing.get(i).split("\\|", -1);

            if (details.length == 7) {
                tableModel.addRow(details);
            }
        }
    }

    private void autoCalculateAmount() {
        double consultationRate = getSelectedConsultationRate();
        double insuranceCoverage = getSelectedInsuranceCoverage();
        double totalAmount = consultationRate * (1.0 - insuranceCoverage / 100.0);

        txtAmount.setText(String.format(Locale.US, "%.2f", totalAmount));
    }

    private double getSelectedConsultationRate() {

        if (cmbRate.getSelectedItem() == null) {
            return 0.0;
        }

        String rateText = cmbRate.getSelectedItem().toString();
        int rmIndex = rateText.lastIndexOf("RM ");

        if (rmIndex == -1) {
            return 0.0;
        }

        try {
            return Double.parseDouble(rateText.substring(rmIndex + 3).trim());
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    private double getSelectedInsuranceCoverage() {

        if (cmbInsurance.getSelectedItem() == null) {
            return 0.0;
        }

        String insuranceText = cmbInsurance.getSelectedItem().toString();

        if (insuranceText.startsWith("NONE -")) {
            return 0.0;
        }

        int coverageIndex = insuranceText.lastIndexOf("Coverage ");

        if (coverageIndex == -1) {
            return 0.0;
        }

        String coverageText = insuranceText.substring(coverageIndex + 9)
                .replace("%", "").trim();

        try {
            return Double.parseDouble(coverageText);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    private void addBilling() {

        if (!validateForm()) {
            return;
        }

        String billingID = txtBillingID.getText().trim();
        String apptID = extractFirstField(cmbAppointment.getSelectedItem().toString());

        ArrayList<String> billing = FileHandler.readFile(billingFile);

        for (int i = 1; i < billing.size(); i++) {
            String[] details = billing.get(i).split("\\|", -1);

            if (details.length == 7) {
                if (details[0].equals(billingID)) {
                    JOptionPane.showMessageDialog(this, "Billing ID already exists.");
                    return;
                }

                if (details[1].equals(apptID)) {
                    JOptionPane.showMessageDialog(this,
                            "This appointment already has a billing record.");
                    return;
                }
            }
        }

        String patientID = extractSecondField(cmbAppointment.getSelectedItem().toString());
        String rateID = extractFirstField(cmbRate.getSelectedItem().toString());
        String insuranceID = extractFirstField(cmbInsurance.getSelectedItem().toString());
        autoCalculateAmount();
        String amount = txtAmount.getText().trim();
        String status = cmbStatus.getSelectedItem().toString();

        String newBilling = billingID + "|" + apptID + "|" + patientID + "|"
                + rateID + "|" + insuranceID + "|" + amount + "|" + status;

        FileHandler.addToFile(billingFile, newBilling);

        JOptionPane.showMessageDialog(this, "Billing record added successfully.");
        loadBilling();
        clearFields();
    }

    private void updateBilling() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a billing record to update.");
            return;
        }

        if (!validateForm()) {
            return;
        }

        String oldBillingID = table.getValueAt(selectedRow, 0).toString();
        String newBillingID = txtBillingID.getText().trim();
        String apptID = extractFirstField(cmbAppointment.getSelectedItem().toString());

        ArrayList<String> billing = FileHandler.readFile(billingFile);

        for (int i = 1; i < billing.size(); i++) {
            String[] details = billing.get(i).split("\\|", -1);

            if (details.length == 7 && !details[0].equals(oldBillingID)) {
                if (details[0].equals(newBillingID)) {
                    JOptionPane.showMessageDialog(this, "Billing ID already exists.");
                    return;
                }

                if (details[1].equals(apptID)) {
                    JOptionPane.showMessageDialog(this,
                            "This appointment already has another billing record.");
                    return;
                }
            }
        }

        String patientID = extractSecondField(cmbAppointment.getSelectedItem().toString());
        String rateID = extractFirstField(cmbRate.getSelectedItem().toString());
        String insuranceID = extractFirstField(cmbInsurance.getSelectedItem().toString());
        autoCalculateAmount();
        String amount = txtAmount.getText().trim();
        String status = cmbStatus.getSelectedItem().toString();

        String updatedBilling = newBillingID + "|" + apptID + "|" + patientID + "|"
                + rateID + "|" + insuranceID + "|" + amount + "|" + status;

        for (int i = 1; i < billing.size(); i++) {
            String[] details = billing.get(i).split("\\|", -1);

            if (details.length == 7 && details[0].equals(oldBillingID)) {
                billing.set(i, updatedBilling);
                break;
            }
        }

        FileHandler.writeFile(billingFile, billing);

        JOptionPane.showMessageDialog(this, "Billing record updated successfully.");
        loadBilling();
        clearFields();
    }

    private void deleteBilling() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a billing record to delete.");
            return;
        }

        String billingID = table.getValueAt(selectedRow, 0).toString();

        int answer = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete " + billingID + "?",
                "Delete Billing Record",
                JOptionPane.YES_NO_OPTION);

        if (answer != JOptionPane.YES_OPTION) {
            return;
        }

        ArrayList<String> billing = FileHandler.readFile(billingFile);

        for (int i = 1; i < billing.size(); i++) {
            String[] details = billing.get(i).split("\\|", -1);

            if (details.length == 7 && details[0].equals(billingID)) {
                billing.remove(i);
                break;
            }
        }

        FileHandler.writeFile(billingFile, billing);

        JOptionPane.showMessageDialog(this, "Billing record deleted successfully.");
        loadBilling();
        clearFields();
    }

    private boolean validateForm() {

        String billingID = txtBillingID.getText().trim();

        if (billingID.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Billing ID.");
            return false;
        }

        if (!ValidationUtils.isValidBillingId(billingID)) {
            JOptionPane.showMessageDialog(this, "Billing ID must use the format B001, B002, etc.");
            return false;
        }

        if (cmbAppointment.getSelectedItem() == null
                || cmbAppointment.getSelectedItem().toString().equals("NO APPOINTMENTS AVAILABLE")) {
            JOptionPane.showMessageDialog(this,
                    "No appointment available to bill. Create an appointment first.");
            return false;
        }

        if (cmbRate.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Please select a consultation rate.");
            return false;
        }

        if (cmbInsurance.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Please select an insurance option.");
            return false;
        }

        autoCalculateAmount();
        return true;
    }

    private String extractFirstField(String comboText) {
        int dash = comboText.indexOf(" - ");
        return dash == -1 ? comboText : comboText.substring(0, dash);
    }

    private String extractSecondField(String comboText) {
        String[] parts = comboText.split(" - ");
        return parts.length > 1 ? parts[1] : "";
    }

    private void displaySelectedBilling() {

        int row = table.getSelectedRow();
        if (row == -1) {
            return;
        }

        txtBillingID.setText(table.getValueAt(row, 0).toString());

        String apptID = table.getValueAt(row, 1).toString();
        String rateID = table.getValueAt(row, 3).toString();
        String insuranceID = table.getValueAt(row, 4).toString();

        selectComboStartingWith(cmbAppointment, apptID);
        selectComboStartingWith(cmbRate, rateID);
        selectComboStartingWith(cmbInsurance, insuranceID);

        txtAmount.setText(table.getValueAt(row, 5).toString());
        cmbStatus.setSelectedItem(table.getValueAt(row, 6).toString());
    }

    private void selectComboStartingWith(JComboBox<String> combo, String id) {
        for (int i = 0; i < combo.getItemCount(); i++) {
            String item = combo.getItemAt(i);

            if (item.startsWith(id + " - ")) {
                combo.setSelectedIndex(i);
                return;
            }
        }
    }

    private void clearFields() {

        txtBillingID.setText("");
        txtAmount.setText("");

        if (cmbAppointment.getItemCount() > 0) {
            cmbAppointment.setSelectedIndex(0);
        }
        if (cmbRate.getItemCount() > 0) {
            cmbRate.setSelectedIndex(0);
        }
        if (cmbInsurance.getItemCount() > 0) {
            cmbInsurance.setSelectedIndex(0);
        }

        cmbStatus.setSelectedIndex(0);
        table.clearSelection();
        autoCalculateAmount();
    }
}
