package Assignment_Java;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public final class LabRequestGUI extends JFrame {

    private static final long serialVersionUID = 1L;

    private final JTable requestTable;
    private final DefaultTableModel requestTableModel;

    private final JComboBox<String> cmbAsset;
    private final JLabel lblSelectedRequest;

    private final JTable allocationTable;
    private final DefaultTableModel allocationTableModel;

    private final String requestFile = FileLocation.LAB_REQUESTS;
    private final String allocationFile = FileLocation.LAB_ALLOCATIONS;
    private final String assetFile = FileLocation.ASSETS;


    public LabRequestGUI() {

        setTitle("Lab / X-Ray / Imaging Requests");
        setSize(950, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);


        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));


        JLabel title = new JLabel("LAB / X-RAY / IMAGING REQUESTS", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        mainPanel.add(title, BorderLayout.NORTH);

        String[] requestColumns = {
            "Request ID", "Patient ID", "Doctor ID", "Test Type", "Status"
        };

        requestTableModel = new DefaultTableModel(requestColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        requestTable = new JTable(requestTableModel);
        JScrollPane requestScroll = new JScrollPane(requestTable);
        requestScroll.setPreferredSize(new Dimension(900, 220));

        JPanel actionPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        actionPanel.setBorder(BorderFactory.createTitledBorder("Process Selected Request"));

        lblSelectedRequest = new JLabel("No request selected.");

        cmbAsset = new JComboBox<String>();

        actionPanel.add(new JLabel("Selected Request:"));
        actionPanel.add(lblSelectedRequest);

        actionPanel.add(new JLabel("Available Matching Asset:"));
        actionPanel.add(cmbAsset);

        JButton btnApprove = new JButton("Approve & Allocate Asset");
        JButton btnReject = new JButton("Reject");

        actionPanel.add(btnApprove);
        actionPanel.add(btnReject);

        String[] allocationColumns = {
            "Allocation ID", "Request ID", "Asset ID"
        };

        allocationTableModel = new DefaultTableModel(allocationColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        allocationTable = new JTable(allocationTableModel);
        JScrollPane allocationScroll = new JScrollPane(allocationTable);
        allocationScroll.setPreferredSize(new Dimension(900, 150));

        JPanel allocationPanel = new JPanel(new BorderLayout(5, 5));
        allocationPanel.setBorder(BorderFactory.createTitledBorder("Allocation History"));
        allocationPanel.add(allocationScroll, BorderLayout.CENTER);

        JPanel centrePanel = new JPanel();
        centrePanel.setLayout(new BoxLayout(centrePanel, BoxLayout.Y_AXIS));

        requestScroll.setAlignmentX(Component.LEFT_ALIGNMENT);
        requestScroll.setMaximumSize(new Dimension(Integer.MAX_VALUE, 220));

        actionPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        actionPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));

        allocationPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        centrePanel.add(requestScroll);
        centrePanel.add(Box.createVerticalStrut(15));
        centrePanel.add(actionPanel);
        centrePanel.add(Box.createVerticalStrut(15));
        centrePanel.add(allocationPanel);

        mainPanel.add(centrePanel, BorderLayout.CENTER);


        JPanel bottomPanel = new JPanel();
        JButton btnClose = new JButton("Close");
        bottomPanel.add(btnClose);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        loadRequests();
        loadAllocations();

        requestTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                onRequestSelected();
            }
        });

        btnApprove.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                approveSelectedRequest();
            }
        });

        btnReject.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                rejectSelectedRequest();
            }
        });

        btnClose.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

    }

    private void loadRequests() {

        requestTableModel.setRowCount(0);

        ArrayList<String> requests = FileHandler.readFile(requestFile);

        for (int i = 1; i < requests.size(); i++) {

            String[] details = requests.get(i).split("\\|");

            if (details.length == 5) {
                requestTableModel.addRow(details);
            }
        }
    }

    private void loadAllocations() {

        allocationTableModel.setRowCount(0);

        ArrayList<String> allocations = FileHandler.readFile(allocationFile);

        for (int i = 1; i < allocations.size(); i++) {

            String[] details = allocations.get(i).split("\\|");

            if (details.length == 3) {
                allocationTableModel.addRow(details);
            }
        }
    }

    private void onRequestSelected() {

        int row = requestTable.getSelectedRow();

        if (row != -1) {
            row = requestTable.convertRowIndexToModel(row);
        }

        if (row == -1) {
            return;
        }

        String requestID = requestTableModel.getValueAt(row, 0).toString();
        String testType = requestTableModel.getValueAt(row, 3).toString();
        String status = requestTableModel.getValueAt(row, 4).toString();

        lblSelectedRequest.setText(requestID + " (" + testType + ", " + status + ")");

        loadMatchingAssets(testType);
    }

    private String mapTestTypeToAssetType(String testType) {

        if (testType.equalsIgnoreCase("Lab Test")) {
            return "LAB";
        }

        if (testType.equalsIgnoreCase("X-ray")) {
            return "X-RAY ROOM";
        }

        if (testType.equalsIgnoreCase("Imaging")) {
            return "IMAGING ROOM";
        }

        return null;
    }

    private void loadMatchingAssets(String testType) {

        cmbAsset.removeAllItems();

        String neededAssetType = mapTestTypeToAssetType(testType);

        if (neededAssetType == null) {
            cmbAsset.addItem("NO MATCHING ASSET TYPE FOR: " + testType);
            return;
        }

        ArrayList<String> assets = FileHandler.readFile(assetFile);

        for (int i = 1; i < assets.size(); i++) {

            String[] details = assets.get(i).split("\\|");

            if (details.length == 4) {

                String assetID = details[0];
                String assetName = details[1];
                String assetType = details[2];
                String status = details[3];

                if (assetType.equals(neededAssetType) && status.equals("AVAILABLE")) {

                    cmbAsset.addItem(assetID + " - " + assetName);
                }
            }
        }

        if (cmbAsset.getItemCount() == 0) {
            cmbAsset.addItem("NO AVAILABLE " + neededAssetType + " RIGHT NOW");
        }
    }

    private void approveSelectedRequest() {

        int row = requestTable.getSelectedRow();

        if (row != -1) {
            row = requestTable.convertRowIndexToModel(row);
        }

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a request first.");
            return;
        }

        String requestID = requestTableModel.getValueAt(row, 0).toString();
        String currentStatus = requestTableModel.getValueAt(row, 4).toString();

        if (!currentStatus.equals("NOT APPROVED")) {
            JOptionPane.showMessageDialog(
                    this, "This request has already been processed (" + currentStatus + ").");
            return;
        }

        if (cmbAsset.getSelectedItem() == null
                || cmbAsset.getSelectedItem().toString().startsWith("NO ")) {

            JOptionPane.showMessageDialog(
                    this, "No available asset to allocate. Add one in Manage Hospital Assets, or mark an existing one AVAILABLE.");
            return;
        }

        String assetSelection = cmbAsset.getSelectedItem().toString();
        String assetID = assetSelection.substring(0, assetSelection.indexOf(" - "));

        ArrayList<String> requests = FileHandler.readFile(requestFile);

        for (int i = 1; i < requests.size(); i++) {

            String[] details = requests.get(i).split("\\|");

            if (details.length == 5 && details[0].equals(requestID)) {

                String updatedLine =
                        details[0] + "|" + details[1] + "|" + details[2] + "|"
                                + details[3] + "|APPROVED";

                requests.set(i, updatedLine);
                break;
            }
        }

        FileHandler.writeFile(requestFile, requests);

        ArrayList<String> allocations = FileHandler.readFile(allocationFile);
        String allocationID = "AL" + String.format("%03d", allocations.size());

        FileHandler.addToFile(allocationFile, allocationID + "|" + requestID + "|" + assetID);

        ArrayList<String> assets = FileHandler.readFile(assetFile);

        for (int i = 1; i < assets.size(); i++) {

            String[] details = assets.get(i).split("\\|");

            if (details.length == 4 && details[0].equals(assetID)) {

                String updatedAsset =
                        details[0] + "|" + details[1] + "|" + details[2] + "|IN USE";

                assets.set(i, updatedAsset);
                break;
            }
        }

        FileHandler.writeFile(assetFile, assets);

        JOptionPane.showMessageDialog(
                this, "Request approved and asset " + assetID + " allocated.");

        loadRequests();
        loadAllocations();
        lblSelectedRequest.setText("No request selected.");
        cmbAsset.removeAllItems();
    }

    private void rejectSelectedRequest() {

        int row = requestTable.getSelectedRow();

        if (row != -1) {
            row = requestTable.convertRowIndexToModel(row);
        }

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a request first.");
            return;
        }

        String requestID = requestTableModel.getValueAt(row, 0).toString();
        String currentStatus = requestTableModel.getValueAt(row, 4).toString();

        if (!currentStatus.equals("NOT APPROVED")) {
            JOptionPane.showMessageDialog(
                    this, "This request has already been processed (" + currentStatus + ").");
            return;
        }

        int answer = JOptionPane.showConfirmDialog(
                this, "Reject request " + requestID + "?",
                "Reject Request", JOptionPane.YES_NO_OPTION);

        if (answer != JOptionPane.YES_OPTION) {
            return;
        }

        ArrayList<String> requests = FileHandler.readFile(requestFile);

        for (int i = 1; i < requests.size(); i++) {

            String[] details = requests.get(i).split("\\|");

            if (details.length == 5 && details[0].equals(requestID)) {

                String updatedLine =
                        details[0] + "|" + details[1] + "|" + details[2] + "|"
                                + details[3] + "|REJECTED";

                requests.set(i, updatedLine);
                break;
            }
        }

        FileHandler.writeFile(requestFile, requests);

        JOptionPane.showMessageDialog(this, "Request rejected.");

        loadRequests();
        lblSelectedRequest.setText("No request selected.");
        cmbAsset.removeAllItems();
    }
}
