package Assignment_Java;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public final class RatesInsuranceGUI extends JFrame {

    private static final long serialVersionUID = 1L;

    private final JTextField txtRateID;
    private final JTextField txtType;
    private final JTextField txtRate;

    private final JTable rateTable;
    private final DefaultTableModel rateModel;

    private final JTextField txtInsuranceID;
    private final JTextField txtProvider;
    private final JTextField txtCoverage;

    private final JComboBox<String> cmbInsuranceStatus;

    private final JTable insuranceTable;
    private final DefaultTableModel insuranceModel;

    private final String rateFile = FileLocation.CONSULTATION_RATES;
    private final String insuranceFile = FileLocation.INSURANCE;

    public RatesInsuranceGUI() {

        setTitle("Rates and Insurance");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();

        JPanel ratePanel = new JPanel(new BorderLayout(10, 10));
        ratePanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel rateForm = new JPanel(new GridLayout(3, 2, 10, 10));
        txtRateID = new JTextField();
        txtType = new JTextField();
        txtRate = new JTextField();

        rateForm.add(new JLabel("Rate ID (RT01):"));
        rateForm.add(txtRateID);
        rateForm.add(new JLabel("Consultation Type:"));
        rateForm.add(txtType);
        rateForm.add(new JLabel("Rate (RM):"));
        rateForm.add(txtRate);

        String[] rateColumns = {"Rate ID", "Consultation Type", "Rate (RM)"};
        rateModel = new DefaultTableModel(rateColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        rateTable = new JTable(rateModel);
        rateTable.setAutoCreateRowSorter(true);

        JPanel rateButtons = new JPanel();
        JButton btnAddRate = new JButton("Add");
        JButton btnUpdateRate = new JButton("Update");
        JButton btnDeleteRate = new JButton("Delete");
        rateButtons.add(btnAddRate);
        rateButtons.add(btnUpdateRate);
        rateButtons.add(btnDeleteRate);

        ratePanel.add(rateForm, BorderLayout.NORTH);
        ratePanel.add(new JScrollPane(rateTable), BorderLayout.CENTER);
        ratePanel.add(rateButtons, BorderLayout.SOUTH);

        JPanel insurancePanel = new JPanel(new BorderLayout(10, 10));
        insurancePanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel insuranceForm = new JPanel(new GridLayout(4, 2, 10, 10));
        txtInsuranceID = new JTextField();
        txtProvider = new JTextField();
        txtCoverage = new JTextField();

        String[] statuses = {"ACCEPTED", "NOT ACCEPTED"};
        cmbInsuranceStatus = new JComboBox<String>(statuses);

        insuranceForm.add(new JLabel("Insurance ID (INS01):"));
        insuranceForm.add(txtInsuranceID);
        insuranceForm.add(new JLabel("Provider Name:"));
        insuranceForm.add(txtProvider);
        insuranceForm.add(new JLabel("Coverage (%):"));
        insuranceForm.add(txtCoverage);
        insuranceForm.add(new JLabel("Status:"));
        insuranceForm.add(cmbInsuranceStatus);

        String[] insuranceColumns = {
                "Insurance ID", "Provider Name", "Coverage (%)", "Status"
        };
        insuranceModel = new DefaultTableModel(insuranceColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        insuranceTable = new JTable(insuranceModel);
        insuranceTable.setAutoCreateRowSorter(true);

        JPanel insuranceButtons = new JPanel();
        JButton btnAddInsurance = new JButton("Add");
        JButton btnUpdateInsurance = new JButton("Update");
        JButton btnDeleteInsurance = new JButton("Delete");
        insuranceButtons.add(btnAddInsurance);
        insuranceButtons.add(btnUpdateInsurance);
        insuranceButtons.add(btnDeleteInsurance);

        insurancePanel.add(insuranceForm, BorderLayout.NORTH);
        insurancePanel.add(new JScrollPane(insuranceTable), BorderLayout.CENTER);
        insurancePanel.add(insuranceButtons, BorderLayout.SOUTH);

        tabs.addTab("Consultation Rates", ratePanel);
        tabs.addTab("Insurance", insurancePanel);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(tabs, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();
        JButton btnClose = new JButton("Close");
        bottomPanel.add(btnClose);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        loadRates();
        loadInsurance();

        rateTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = rateTable.getSelectedRow();
                if (row != -1) {
                    txtRateID.setText(rateTable.getValueAt(row, 0).toString());
                    txtType.setText(rateTable.getValueAt(row, 1).toString());
                    txtRate.setText(rateTable.getValueAt(row, 2).toString());
                    txtRateID.setEditable(false);
                }
            }
        });

        insuranceTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = insuranceTable.getSelectedRow();
                if (row != -1) {
                    txtInsuranceID.setText(insuranceTable.getValueAt(row, 0).toString());
                    txtProvider.setText(insuranceTable.getValueAt(row, 1).toString());
                    txtCoverage.setText(insuranceTable.getValueAt(row, 2).toString());
                    cmbInsuranceStatus.setSelectedItem(insuranceTable.getValueAt(row, 3).toString());
                    txtInsuranceID.setEditable(false);
                }
            }
        });

        btnAddRate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addRate();
            }
        });

        btnUpdateRate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateRate();
            }
        });

        btnDeleteRate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteRate();
            }
        });

        btnAddInsurance.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addInsurance();
            }
        });

        btnUpdateInsurance.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateInsurance();
            }
        });

        btnDeleteInsurance.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteInsurance();
            }
        });

        btnClose.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

    }

    private void loadRates() {

        rateModel.setRowCount(0);
        ArrayList<String> rates = FileHandler.readFile(rateFile);

        for (int i = 1; i < rates.size(); i++) {
            String[] details = rates.get(i).split("\\|", -1);
            if (details.length == 3) {
                rateModel.addRow(details);
            }
        }
    }

    private boolean validateRateFields() {

        String rateID = txtRateID.getText().trim();
        String type = txtType.getText().trim();
        String rateText = txtRate.getText().trim();

        if (rateID.isEmpty() || type.isEmpty() || rateText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please complete all rate fields.");
            return false;
        }

        if (!ValidationUtils.isValidRateId(rateID)) {
            JOptionPane.showMessageDialog(this, "Rate ID must use the format RT01 or RT001.");
            return false;
        }

        if (!ValidationUtils.isValidProviderName(type)) {
            JOptionPane.showMessageDialog(this,
                    "Consultation Type may contain letters, spaces and common name symbols only.");
            return false;
        }

        if (!ValidationUtils.isValidPositiveNumber(rateText)) {
            JOptionPane.showMessageDialog(this, "Rate must be a number greater than 0.");
            return false;
        }

        return true;
    }

    private void addRate() {

        if (!validateRateFields()) {
            return;
        }

        String newID = txtRateID.getText().trim();
        ArrayList<String> rates = FileHandler.readFile(rateFile);

        for (int i = 1; i < rates.size(); i++) {
            String[] details = rates.get(i).split("\\|", -1);

            if (details.length == 3 && details[0].equals(newID)) {
                JOptionPane.showMessageDialog(this, "Rate ID already exists.");
                return;
            }
        }

        String data = newID + "|" + txtType.getText().trim() + "|" + txtRate.getText().trim();
        FileHandler.addToFile(rateFile, data);

        JOptionPane.showMessageDialog(this, "Consultation rate added.");
        loadRates();
        clearRateFields();
    }

    private void updateRate() {

        int row = rateTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a consultation rate.");
            return;
        }

        if (!validateRateFields()) {
            return;
        }

        String selectedID = rateTable.getValueAt(row, 0).toString();
        String newID = txtRateID.getText().trim();

        if (!selectedID.equals(newID)) {
            JOptionPane.showMessageDialog(this,
                    "Rate ID cannot be changed because billing records may reference it.");
            return;
        }

        ArrayList<String> rates = FileHandler.readFile(rateFile);

        for (int i = 1; i < rates.size(); i++) {
            String[] details = rates.get(i).split("\\|", -1);

            if (details.length == 3 && details[0].equals(selectedID)) {
                rates.set(i, selectedID + "|" + txtType.getText().trim()
                        + "|" + txtRate.getText().trim());
                break;
            }
        }

        FileHandler.writeFile(rateFile, rates);
        JOptionPane.showMessageDialog(this, "Consultation rate updated.");
        loadRates();
        clearRateFields();
    }

    private void deleteRate() {

        int row = rateTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a consultation rate.");
            return;
        }

        String selectedID = rateTable.getValueAt(row, 0).toString();

        if (isRateReferenced(selectedID)) {
            JOptionPane.showMessageDialog(this,
                    "This rate cannot be deleted because billing records reference it.");
            return;
        }

        int answer = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete " + selectedID + "?",
                "Delete Consultation Rate",
                JOptionPane.YES_NO_OPTION);

        if (answer != JOptionPane.YES_OPTION) {
            return;
        }

        ArrayList<String> rates = FileHandler.readFile(rateFile);
        for (int i = 1; i < rates.size(); i++) {
            String[] details = rates.get(i).split("\\|", -1);

            if (details.length == 3 && details[0].equals(selectedID)) {
                rates.remove(i);
                break;
            }
        }

        FileHandler.writeFile(rateFile, rates);
        JOptionPane.showMessageDialog(this, "Consultation rate deleted.");
        loadRates();
        clearRateFields();
    }

    private boolean isRateReferenced(String rateID) {

        ArrayList<String> billing = FileHandler.readFile(FileLocation.BILLING);

        for (int i = 1; i < billing.size(); i++) {
            String[] details = billing.get(i).split("\\|", -1);

            if (details.length == 7 && details[3].equals(rateID)) {
                return true;
            }
        }

        return false;
    }

    private void loadInsurance() {

        insuranceModel.setRowCount(0);
        ArrayList<String> insurance = FileHandler.readFile(insuranceFile);

        for (int i = 1; i < insurance.size(); i++) {
            String[] details = insurance.get(i).split("\\|", -1);

            if (details.length == 4) {
                insuranceModel.addRow(details);
            }
        }
    }

    private boolean validateInsuranceFields() {

        String insuranceID = txtInsuranceID.getText().trim();
        String provider = txtProvider.getText().trim();
        String coverageText = txtCoverage.getText().trim();
        String status = cmbInsuranceStatus.getSelectedItem().toString();

        if (insuranceID.isEmpty() || provider.isEmpty() || coverageText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please complete all insurance fields.");
            return false;
        }

        if (!ValidationUtils.isValidInsuranceId(insuranceID)) {
            JOptionPane.showMessageDialog(this, "Insurance ID must use the format INS01 or INS001.");
            return false;
        }

        if (!ValidationUtils.isValidProviderName(provider)) {
            JOptionPane.showMessageDialog(this,
                    "Provider Name may contain letters, spaces and common name symbols only.");
            return false;
        }

        if (!ValidationUtils.isValidCoverage(coverageText)) {
            JOptionPane.showMessageDialog(this, "Coverage must be a number between 0 and 100.");
            return false;
        }

        double coverage = Double.parseDouble(coverageText);

        if (status.equals("ACCEPTED") && coverage <= 0) {
            JOptionPane.showMessageDialog(this,
                    "An ACCEPTED insurance provider must have coverage greater than 0%.");
            return false;
        }

        if (status.equals("NOT ACCEPTED") && coverage != 0) {
            JOptionPane.showMessageDialog(this,
                    "A NOT ACCEPTED insurance provider must have 0% coverage.");
            return false;
        }

        return true;
    }

    private void addInsurance() {

        if (!validateInsuranceFields()) {
            return;
        }

        String newID = txtInsuranceID.getText().trim();
        ArrayList<String> insurance = FileHandler.readFile(insuranceFile);

        for (int i = 1; i < insurance.size(); i++) {
            String[] details = insurance.get(i).split("\\|", -1);

            if (details.length >= 3 && details[0].equals(newID)) {
                JOptionPane.showMessageDialog(this, "Insurance ID already exists.");
                return;
            }
        }

        String data = newID + "|" + txtProvider.getText().trim() + "|"
                + txtCoverage.getText().trim() + "|"
                + cmbInsuranceStatus.getSelectedItem().toString();

        FileHandler.addToFile(insuranceFile, data);
        JOptionPane.showMessageDialog(this, "Insurance provider added.");
        loadInsurance();
        clearInsuranceFields();
    }

    private void updateInsurance() {

        int row = insuranceTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select an insurance provider.");
            return;
        }

        if (!validateInsuranceFields()) {
            return;
        }

        String selectedID = insuranceTable.getValueAt(row, 0).toString();
        String newID = txtInsuranceID.getText().trim();

        if (!selectedID.equals(newID)) {
            JOptionPane.showMessageDialog(this,
                    "Insurance ID cannot be changed because billing records may reference it.");
            return;
        }

        ArrayList<String> insurance = FileHandler.readFile(insuranceFile);

        for (int i = 1; i < insurance.size(); i++) {
            String[] details = insurance.get(i).split("\\|", -1);

            if (details.length == 4 && details[0].equals(selectedID)) {
                insurance.set(i,
                        selectedID + "|" + txtProvider.getText().trim() + "|"
                                + txtCoverage.getText().trim() + "|"
                                + cmbInsuranceStatus.getSelectedItem().toString());
                break;
            }
        }

        FileHandler.writeFile(insuranceFile, insurance);
        JOptionPane.showMessageDialog(this, "Insurance provider updated.");
        loadInsurance();
        clearInsuranceFields();
    }

    private void deleteInsurance() {

        int row = insuranceTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select an insurance provider.");
            return;
        }

        String selectedID = insuranceTable.getValueAt(row, 0).toString();

        if (isInsuranceReferenced(selectedID)) {
            JOptionPane.showMessageDialog(this,
                    "This insurance provider cannot be deleted because billing records reference it.");
            return;
        }

        int answer = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete " + selectedID + "?",
                "Delete Insurance Provider",
                JOptionPane.YES_NO_OPTION);

        if (answer != JOptionPane.YES_OPTION) {
            return;
        }

        ArrayList<String> insurance = FileHandler.readFile(insuranceFile);
        for (int i = 1; i < insurance.size(); i++) {
            String[] details = insurance.get(i).split("\\|", -1);

            if (details.length >= 3 && details[0].equals(selectedID)) {
                insurance.remove(i);
                break;
            }
        }

        FileHandler.writeFile(insuranceFile, insurance);
        JOptionPane.showMessageDialog(this, "Insurance provider deleted.");
        loadInsurance();
        clearInsuranceFields();
    }

    private boolean isInsuranceReferenced(String insuranceID) {

        ArrayList<String> billing = FileHandler.readFile(FileLocation.BILLING);

        for (int i = 1; i < billing.size(); i++) {
            String[] details = billing.get(i).split("\\|", -1);

            if (details.length == 7 && details[4].equals(insuranceID)) {
                return true;
            }
        }

        return false;
    }

    private void clearRateFields() {
        txtRateID.setText("");
        txtType.setText("");
        txtRate.setText("");
        txtRateID.setEditable(true);
        rateTable.clearSelection();
    }

    private void clearInsuranceFields() {
        txtInsuranceID.setText("");
        txtProvider.setText("");
        txtCoverage.setText("");
        cmbInsuranceStatus.setSelectedIndex(0);
        txtInsuranceID.setEditable(true);
        insuranceTable.clearSelection();
    }
}
