package Assignment_Java;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public final class ManageAssetsGUI extends JFrame {

    private static final long serialVersionUID = 1L;

    private final JTextField txtID;
    private final JTextField txtName;

    private final JComboBox<String> cmbType;
    private final JComboBox<String> cmbStatus;

    private final JTable table;
    private final DefaultTableModel tableModel;

    private final String fileName = FileLocation.ASSETS;

    public ManageAssetsGUI() {

        setTitle("Hospital Asset Management");
        setSize(850, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("HOSPITAL ASSET MANAGEMENT", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        mainPanel.add(title, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        txtID = new JTextField();
        txtName = new JTextField();

        String[] types = {
                "CONSULTATION ROOM", "WARD", "LAB", "X-RAY ROOM", "IMAGING ROOM"
        };
        cmbType = new JComboBox<String>(types);

        String[] statuses = {"AVAILABLE", "IN USE", "MAINTENANCE"};
        cmbStatus = new JComboBox<String>(statuses);

        formPanel.add(new JLabel("Asset ID (AS001):"));
        formPanel.add(txtID);
        formPanel.add(new JLabel("Asset Name:"));
        formPanel.add(txtName);
        formPanel.add(new JLabel("Asset Type:"));
        formPanel.add(cmbType);
        formPanel.add(new JLabel("Status:"));
        formPanel.add(cmbStatus);

        String[] columns = {"Asset ID", "Asset Name", "Type", "Status"};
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
        loadAssets();

        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addAsset();
            }
        });

        btnUpdate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateAsset();
            }
        });

        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteAsset();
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
                displaySelectedAsset();
            }
        });

    }

    private void loadAssets() {
        tableModel.setRowCount(0);
        ArrayList<String> assets = FileHandler.readFile(fileName);

        for (int i = 1; i < assets.size(); i++) {
            String[] details = assets.get(i).split("\\|", -1);
            if (details.length == 4) {
                tableModel.addRow(details);
            }
        }
    }

    private boolean validateAssetFields() {

        String id = txtID.getText().trim();
        String name = txtName.getText().trim();

        if (id.isEmpty() || name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please complete all fields.");
            return false;
        }

        if (!ValidationUtils.isValidAssetId(id)) {
            JOptionPane.showMessageDialog(this, "Asset ID must use the format AS001, AS002, etc.");
            return false;
        }

        if (!ValidationUtils.isValidAssetName(name)) {
            JOptionPane.showMessageDialog(this,
                    "Asset Name may contain letters, numbers, spaces and common symbols only.");
            return false;
        }

        return true;
    }

    private void addAsset() {

        if (!validateAssetFields()) {
            return;
        }

        String newID = txtID.getText().trim();
        ArrayList<String> assets = FileHandler.readFile(fileName);

        for (int i = 1; i < assets.size(); i++) {
            String[] details = assets.get(i).split("\\|", -1);

            if (details.length == 4 && details[0].equals(newID)) {
                JOptionPane.showMessageDialog(this, "Asset ID already exists.");
                return;
            }
        }

        String asset = newID + "|" + txtName.getText().trim() + "|"
                + cmbType.getSelectedItem().toString() + "|"
                + cmbStatus.getSelectedItem().toString();

        FileHandler.addToFile(fileName, asset);

        JOptionPane.showMessageDialog(this, "Asset added successfully.");
        loadAssets();
        clearFields();
    }

    private void updateAsset() {

        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select an asset.");
            return;
        }

        if (!validateAssetFields()) {
            return;
        }

        String selectedID = table.getValueAt(row, 0).toString();
        String newID = txtID.getText().trim();

        if (!selectedID.equals(newID)) {
            JOptionPane.showMessageDialog(this,
                    "Asset ID cannot be changed after creation because lab allocation records may reference it.");
            return;
        }

        ArrayList<String> assets = FileHandler.readFile(fileName);

        for (int i = 1; i < assets.size(); i++) {
            String[] details = assets.get(i).split("\\|", -1);

            if (details.length == 4 && details[0].equals(selectedID)) {
                assets.set(i, selectedID + "|" + txtName.getText().trim() + "|"
                        + cmbType.getSelectedItem().toString() + "|"
                        + cmbStatus.getSelectedItem().toString());
                break;
            }
        }

        FileHandler.writeFile(fileName, assets);

        JOptionPane.showMessageDialog(this, "Asset updated successfully.");
        loadAssets();
        clearFields();
    }

    private void deleteAsset() {

        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select an asset.");
            return;
        }

        String selectedID = table.getValueAt(row, 0).toString();

        if (isAssetReferenced(selectedID)) {
            JOptionPane.showMessageDialog(this,
                    "This asset cannot be deleted because it is referenced in lab allocation history.");
            return;
        }

        int answer = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete " + selectedID + "?",
                "Delete Asset",
                JOptionPane.YES_NO_OPTION);

        if (answer != JOptionPane.YES_OPTION) {
            return;
        }

        ArrayList<String> assets = FileHandler.readFile(fileName);

        for (int i = 1; i < assets.size(); i++) {
            String[] details = assets.get(i).split("\\|", -1);

            if (details.length == 4 && details[0].equals(selectedID)) {
                assets.remove(i);
                break;
            }
        }

        FileHandler.writeFile(fileName, assets);

        JOptionPane.showMessageDialog(this, "Asset deleted successfully.");
        loadAssets();
        clearFields();
    }

    private boolean isAssetReferenced(String assetID) {

        ArrayList<String> allocations = FileHandler.readFile(FileLocation.LAB_ALLOCATIONS);

        for (int i = 1; i < allocations.size(); i++) {
            String[] details = allocations.get(i).split("\\|", -1);

            if (details.length == 3 && details[2].equals(assetID)) {
                return true;
            }
        }

        return false;
    }

    private void displaySelectedAsset() {

        int row = table.getSelectedRow();
        if (row == -1) {
            return;
        }

        txtID.setText(table.getValueAt(row, 0).toString());
        txtName.setText(table.getValueAt(row, 1).toString());
        cmbType.setSelectedItem(table.getValueAt(row, 2).toString());
        cmbStatus.setSelectedItem(table.getValueAt(row, 3).toString());

        txtID.setEditable(false);
    }

    private void clearFields() {
        txtID.setText("");
        txtName.setText("");
        cmbType.setSelectedIndex(0);
        cmbStatus.setSelectedIndex(0);
        txtID.setEditable(true);
        table.clearSelection();
    }
}
