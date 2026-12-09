/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Assignment_Java;
import java.io.*;
import javax.swing.JOptionPane;

/**
 *
 * @author Adrianwong
 */
public class ManagerReportGUI extends javax.swing.JFrame {
    
    private String managerId;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ManagerReportGUI.class.getName());

    /**
     * Creates new form ManagerReportGUI
     */
    public ManagerReportGUI() {
        initComponents();
        loadReport();
    }
    public ManagerReportGUI(String managerId) {
    initComponents();
    this.managerId = managerId;
    loadReport();
}
    private void loadReport() {

    lblDoctors.setText(String.valueOf(countDoctors()));
    lblDepartments.setText(String.valueOf(countDepartments()));
    lblAppointments.setText(String.valueOf(countAppointments()));
    lblCompleted.setText(String.valueOf(countCompletedAppointments()));
    lblRecords.setText(String.valueOf(countRecords()));
    lblRating.setText(String.valueOf(averageRating()));
    lblRevenue.setText("RM " + String.format("%.2f", calculateRevenue()));
    lblBilled.setText("RM " + String.format("%.2f", calculateTotalBilled()));
    lblOutstanding.setText(
        "RM " + String.format("%.2f", calculateOutstanding()));
}
    private int countDoctors() {

    int count = 0;

    try {
        BufferedReader br = new BufferedReader(
                new FileReader(FileLocation.USERS));

        String line;

        br.readLine();

        while ((line = br.readLine()) != null) {

            String[] data = line.split("\\|");

            if (data.length == 7
        && data[6].replace("\u00A0", "").trim().equalsIgnoreCase("DOCTOR")) {

                count++;
            }
        }

        br.close();

    } catch (IOException e) {
        System.out.println("Error reading users file.");
    }

    return count;
}
    private int countDepartments() {

    int count = 0;

    try {
        BufferedReader br = new BufferedReader(
                new FileReader(FileLocation.DEPARTMENTS));

        String line;

        br.readLine();

        while ((line = br.readLine()) != null) {
            count++;
        }

        br.close();

    } catch (IOException e) {
        System.out.println("Error reading departments file.");
    }

    return count;
}
    private int countAppointments() {

    int count = 0;

    try {
        BufferedReader br = new BufferedReader(
                new FileReader(FileLocation.APPOINTMENTS));

        String line;

        br.readLine();

        while ((line = br.readLine()) != null) {
            count++;
        }

        br.close();

    } catch (IOException e) {
        System.out.println("Error reading appointments file.");
    }

    return count;
}
    private int countCompletedAppointments() {

    int count = 0;

    try {
        BufferedReader br = new BufferedReader(
                new FileReader(FileLocation.APPOINTMENTS));

        String line;

        br.readLine();

        while ((line = br.readLine()) != null) {

            String[] data = line.split("\\|");

            if (data.length == 5
                    && data[4].equalsIgnoreCase("COMPLETED")) {

                count++;
            }
        }

        br.close();

    } catch (IOException e) {
        System.out.println("Error reading appointments file.");
    }

    return count;
    }
    private int countRecords() {

    int count = 0;

    try {
        BufferedReader br = new BufferedReader(
                new FileReader(FileLocation.RECORDS));

        String line;

        br.readLine(); // skip header

        while ((line = br.readLine()) != null) {
            count++;
        }

        br.close();

    } catch (IOException e) {
        System.out.println("Error reading records file.");
    }

    return count;
}
    private double averageRating() {

    double total = 0;
    int count = 0;

    try {
        BufferedReader br = new BufferedReader(
                new FileReader(FileLocation.FEEDBACK));

        String line;

        br.readLine(); // skip header

        while ((line = br.readLine()) != null) {

            String[] data = line.split("\\|");

            if (data.length == 5) {

                total += Double.parseDouble(data[3]);
                count++;
            }
        }

        br.close();

    } catch (IOException e) {
        System.out.println("Error reading feedback file.");
    }

    if (count == 0) {
        return 0;
    }

    return total / count;
}
    private double calculateRevenue() {

    double total = 0;

    try {
        BufferedReader br = new BufferedReader(
                new FileReader(FileLocation.BILLING));

        String line;

        br.readLine(); // skip header

        while ((line = br.readLine()) != null) {

            String[] data = line.split("\\|");

            if (data.length == 7
        && data[6].replace("\u00A0", "").trim().equalsIgnoreCase("PAID")) {

    total += Double.parseDouble(data[5].trim());
}
        }

        br.close();

    } catch (IOException e) {
        System.out.println("Error reading billing file.");
    }

    return total;
}
    private double calculateTotalBilled() {

    double total = 0;

    try {
        BufferedReader br = new BufferedReader(
                new FileReader(FileLocation.BILLING));

        String line;
        br.readLine();

        while ((line = br.readLine()) != null) {

            String[] data = line.split("\\|");

            if (data.length == 7) {
    total += Double.parseDouble(data[5].trim());
}
        }

        br.close();

    } catch (IOException e) {
        System.out.println("Error reading billing file.");
    }

    return total;
}
    private double calculateOutstanding() {

    double total = 0;

    try {
        BufferedReader br = new BufferedReader(
                new FileReader(FileLocation.BILLING));

        String line;
        br.readLine();

        while ((line = br.readLine()) != null) {

            String[] data = line.split("\\|");

            if (data.length == 7
        && data[6].replace("\u00A0", "").trim().equalsIgnoreCase("UNPAID")) {

    total += Double.parseDouble(data[5].trim());
}
        }

        br.close();

    } catch (IOException e) {
        System.out.println("Error reading billing file.");
    }

    return total;
}
    
    private int countAppointmentsByDoctor(String doctorId) {

    int count = 0;

    try {
        BufferedReader br = new BufferedReader(
                new FileReader(FileLocation.APPOINTMENTS));

        String line;
        br.readLine();

        while ((line = br.readLine()) != null) {

            String[] data = line.split("\\|");

            if (data.length == 5 &&
                    data[2].equalsIgnoreCase(doctorId)) {

                count++;
            }
        }

        br.close();

    } catch (IOException e) {
        System.out.println("Error reading appointments file.");
    }

    return count;
}
    private int countCompletedByDoctor(String doctorId) {

    int count = 0;

    try {
        BufferedReader br = new BufferedReader(
                new FileReader(FileLocation.APPOINTMENTS));

        String line;
        br.readLine();

        while ((line = br.readLine()) != null) {

            String[] data = line.split("\\|");

            if (data.length == 5 &&
                    data[2].equalsIgnoreCase(doctorId) &&
                    data[4].equalsIgnoreCase("COMPLETED")) {

                count++;
            }
        }

        br.close();

    } catch (IOException e) {
        System.out.println("Error reading appointments file.");
    }

    return count;
}
    private int countRecordsByDoctor(String doctorId) {

    int count = 0;

    try {
        BufferedReader br = new BufferedReader(
                new FileReader(FileLocation.RECORDS));

        String line;
        br.readLine();

        while ((line = br.readLine()) != null) {

            String[] data = line.split("\\|");

            if (data.length == 7 &&
                    data[2].equalsIgnoreCase(doctorId)) {

                count++;
            }
        }

        br.close();

    } catch (IOException e) {
        System.out.println("Error reading records file.");
    }

    return count;
}
    private double averageRatingByDoctor(String doctorId) {

    double total = 0;
    int count = 0;

    try {
        BufferedReader br = new BufferedReader(
                new FileReader(FileLocation.FEEDBACK));

        String line;
        br.readLine();

        while ((line = br.readLine()) != null) {

            String[] data = line.split("\\|");

            if (data.length == 5 &&
                    data[2].equalsIgnoreCase(doctorId)) {

                total += Double.parseDouble(data[3]);
                count++;
            }
        }

        br.close();

    } catch (IOException e) {
        System.out.println("Error reading feedback file.");
    }

    if (count == 0) {
        return 0;
    }

    return total / count;
}
    private String getDoctorName(String doctorId) {

    try {
        BufferedReader br = new BufferedReader(
                new FileReader(FileLocation.USERS));

        String line;
        br.readLine();

        while ((line = br.readLine()) != null) {

            String[] data = line.split("\\|");

            if (data.length == 7 &&
                    data[0].equalsIgnoreCase(doctorId) &&
                    data[6].equalsIgnoreCase("DOCTOR")) {

                br.close();
                return data[1];
            }
        }

        br.close();

    } catch (IOException e) {
        System.out.println("Error reading users file.");
    }

    return "Unknown Doctor";
}
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        btnRefresh = new javax.swing.JButton();
        lblDoctors = new javax.swing.JLabel();
        lblDepartments = new javax.swing.JLabel();
        lblAppointments = new javax.swing.JLabel();
        lblCompleted = new javax.swing.JLabel();
        lblRecords = new javax.swing.JLabel();
        lblRating = new javax.swing.JLabel();
        lblRevenue = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        txtDoctorId = new javax.swing.JTextField();
        btnFilter = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        lblBilled = new javax.swing.JLabel();
        lblOutstanding = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("Hospital Overall Report");

        jLabel2.setText("Total Doctors:");

        jLabel3.setText("Total Departments:");

        jLabel4.setText("Total Appointments:");

        jLabel5.setText("Completed Appointments:");

        jLabel6.setText("Total Medical Records:");

        jLabel7.setText("Average Feedback Rating:");

        jLabel8.setText("Collected Revenue:");

        btnRefresh.setText("Refresh");
        btnRefresh.addActionListener(this::btnRefreshActionPerformed);

        lblDoctors.setBackground(new java.awt.Color(255, 255, 255));
        lblDoctors.setText("jLabel9");
        lblDoctors.setOpaque(true);

        lblDepartments.setBackground(new java.awt.Color(255, 255, 255));
        lblDepartments.setText("jLabel10");
        lblDepartments.setOpaque(true);

        lblAppointments.setBackground(new java.awt.Color(255, 255, 255));
        lblAppointments.setText("jLabel11");
        lblAppointments.setOpaque(true);

        lblCompleted.setBackground(new java.awt.Color(255, 255, 255));
        lblCompleted.setText("jLabel12");
        lblCompleted.setOpaque(true);

        lblRecords.setBackground(new java.awt.Color(255, 255, 255));
        lblRecords.setText("jLabel13");
        lblRecords.setOpaque(true);

        lblRating.setBackground(new java.awt.Color(255, 255, 255));
        lblRating.setText("jLabel14");
        lblRating.setOpaque(true);

        lblRevenue.setBackground(new java.awt.Color(255, 255, 255));
        lblRevenue.setText("RM 0.00");
        lblRevenue.setOpaque(true);

        jLabel9.setText("Doctor ID:");

        btnFilter.setText("Filter");
        btnFilter.addActionListener(this::btnFilterActionPerformed);

        btnClear.setText("Clear");
        btnClear.addActionListener(this::btnClearActionPerformed);

        btnBack.setText("Back");
        btnBack.addActionListener(this::btnBackActionPerformed);

        jLabel10.setText("Total Billed Amount:");

        jLabel11.setText("Oustanding Amount:");

        lblBilled.setBackground(new java.awt.Color(255, 255, 255));
        lblBilled.setText("RM0.00");
        lblBilled.setOpaque(true);

        lblOutstanding.setBackground(new java.awt.Color(255, 255, 255));
        lblOutstanding.setText("RM0.00");
        lblOutstanding.setOpaque(true);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(38, 38, 38)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(btnBack)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(btnRefresh)))
                                .addGap(18, 18, 18)
                                .addComponent(txtDoctorId, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 6, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnFilter)
                                .addGap(18, 18, 18)
                                .addComponent(btnClear))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(50, 50, 50)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(lblRevenue, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(lblRating, javax.swing.GroupLayout.DEFAULT_SIZE, 85, Short.MAX_VALUE)
                                    .addComponent(lblRecords, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(lblCompleted, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(lblAppointments, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(lblDepartments, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(lblDoctors, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(lblOutstanding, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(lblBilled, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                        .addGap(49, 49, 49))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(lblDoctors))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblDepartments)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblAppointments)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblCompleted)
                    .addComponent(jLabel5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblRecords)
                    .addComponent(jLabel6))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblRating)
                    .addComponent(jLabel7))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addComponent(jLabel10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel8))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(lblBilled)
                        .addGap(18, 18, 18)
                        .addComponent(lblRevenue)))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(lblOutstanding))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(txtDoctorId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnFilter)
                    .addComponent(btnClear))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 14, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRefresh)
                    .addComponent(btnBack))
                .addGap(14, 14, 14))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnRefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshActionPerformed
    loadReport();    // TODO add your handling code here:
    }//GEN-LAST:event_btnRefreshActionPerformed

    private void btnFilterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFilterActionPerformed
    String doctorId = txtDoctorId.getText().trim();
    String doctorName = getDoctorName(doctorId);

if (doctorId.isEmpty()) {
    JOptionPane.showMessageDialog(this, "Please enter Doctor ID.");
    return;
}
if (!ScheduleFileService.doctorExists(doctorId)) {
    JOptionPane.showMessageDialog(this, "Doctor ID not found.");
    return;
}

int appointments = countAppointmentsByDoctor(doctorId);
int completed = countCompletedByDoctor(doctorId);
int records = countRecordsByDoctor(doctorId);
double rating = averageRatingByDoctor(doctorId);

JOptionPane.showMessageDialog(this,
        "Doctor Report - " + doctorId
        + "\nDoctor Name: " + doctorName
        + "\n\nAppointments: " + appointments
        + "\nCompleted Appointments: " + completed
        + "\nMedical Records: " + records
        + "\nAverage Rating: " + String.format("%.2f", rating));   // TODO add your handling code here:
    }//GEN-LAST:event_btnFilterActionPerformed

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
    txtDoctorId.setText("");
        // TODO add your handling code here:
    }//GEN-LAST:event_btnClearActionPerformed

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
    new MedicalManagerDashboard(managerId).setVisible(true);
this.dispose();    // TODO add your handling code here:
    }//GEN-LAST:event_btnBackActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new ManagerReportGUI().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnFilter;
    private javax.swing.JButton btnRefresh;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JLabel lblAppointments;
    private javax.swing.JLabel lblBilled;
    private javax.swing.JLabel lblCompleted;
    private javax.swing.JLabel lblDepartments;
    private javax.swing.JLabel lblDoctors;
    private javax.swing.JLabel lblOutstanding;
    private javax.swing.JLabel lblRating;
    private javax.swing.JLabel lblRecords;
    private javax.swing.JLabel lblRevenue;
    private javax.swing.JTextField txtDoctorId;
    // End of variables declaration//GEN-END:variables
}
