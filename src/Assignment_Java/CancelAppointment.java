/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Assignment_Java;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author user
 */
public class CancelAppointment extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(CancelAppointment.class.getName());
    
    private String patientId;
    
    private List<String[]> appointmentList = new ArrayList<>();


    public CancelAppointment() {
        initComponents();
    }
    
    void setPatientId(String patientId){
        this.patientId = patientId;
        welcomelabel.setText("Name: "+Patient.getNameById(patientId));
        loadAppointments();
    }
    
    private void loadAppointments(){
        appointmentList.clear();
        List<Object[]> rows = new ArrayList<>();
        
        try{
            BufferedReader read = new BufferedReader (new FileReader(FileLocation.APPOINTMENTS));
            String line;
            while((line = read.readLine())!= null){
                String[] data =line.split("\\|");
                if (data.length ==5 && data[1].equals(patientId) && data[4].equalsIgnoreCase("BOOKED")){
                    String doctorName = Patient.getNameById(data[2]);
                    appointmentList.add(new String[] {data[0],data[2],data[3],data[4]});
                    rows.add(new Object[]{data[0],doctorName,data[3],data[4]});
                }
            }read.close();
        }catch (IOException e){
            JOptionPane.showMessageDialog(this, "Error loading appoinments");
        }
        
        DefaultTableModel model = new DefaultTableModel(rows.toArray(new Object[0][]), new String[]{"AppId","Doctor Name","DateTime","Status"}){
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; 
            }
        };
        jTable1.setModel(model);
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        CancelButton = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();
        welcomelabel = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "AppID", "Doctor Name", "DateTime", "Status"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane1.setViewportView(jTable1);

        CancelButton.setText("Cancel Appointment");
        CancelButton.addActionListener(this::CancelButtonActionPerformed);

        jLabel1.setText("Please choose an appointment to cancel:");

        jButton2.setText("Back");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        welcomelabel.setText("Welcome, ");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(CancelButton)
                .addGap(38, 38, 38))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(84, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 538, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(86, 86, 86))
            .addGroup(layout.createSequentialGroup()
                .addGap(98, 98, 98)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 264, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(welcomelabel, javax.swing.GroupLayout.PREFERRED_SIZE, 249, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addComponent(welcomelabel, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 282, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton2)
                    .addComponent(CancelButton))
                .addContainerGap(25, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void CancelButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CancelButtonActionPerformed
        int selectedRow = jTable1.getSelectedRow();
        if (selectedRow < 0 || selectedRow >= appointmentList.size()) {
            JOptionPane.showMessageDialog(this, "Please select an appointment to cancel.");
            return;
        }
 
        String apptId = appointmentList.get(selectedRow)[0];
        String doctorId = appointmentList.get(selectedRow)[1];
        String dateTime = appointmentList.get(selectedRow)[2];
 
        int confirm = JOptionPane.showConfirmDialog(this,
                "Cancel appointment " + apptId + " on " + dateTime + "?",
                "Confirm Cancellation", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }
 
        try {
            List<String> remainingLines = new ArrayList<>();
            BufferedReader read = new BufferedReader(new FileReader(FileLocation.APPOINTMENTS));
            String line;
            boolean found = false;
            while ((line = read.readLine()) != null) {
                String[] data = line.split("\\|");
                if (data.length == 5 && data[0].equals(apptId) && data[1].equals(patientId)) {
                    found = true;
                    continue;
                }
                remainingLines.add(line);
            }
            read.close();
 
            if (!found) {
                JOptionPane.showMessageDialog(this, "Appointment not found under your account.");
                return;
            }
 
            BufferedWriter writer = new BufferedWriter(new FileWriter(FileLocation.APPOINTMENTS));
            for (String l : remainingLines) {
                writer.write(l);
                writer.newLine();
            }
            writer.close();
 
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error updating appointments");
            return;
        }
 

        try {
            List<String> scheduleLines = new ArrayList<>();
            BufferedReader read = new BufferedReader(new FileReader(FileLocation.DOCTOR_SCHEDULE));
            String line;
            while ((line = read.readLine()) != null) {
                String[] data = line.split("\\|");
                if (data.length == 7 && data[1].equals(doctorId)) {
                    String display = data[2] + " " + data[4]; 
                    if (display.equals(dateTime)) {
                        data[6] = "AVAILABLE";
                        line = String.join("|", data);
                    }
                }
                scheduleLines.add(line);
            }
            read.close();
 
            BufferedWriter writer = new BufferedWriter(new FileWriter(FileLocation.DOCTOR_SCHEDULE));
            for (String l : scheduleLines) {
                writer.write(l);
                writer.newLine();
            }
            writer.close();
 
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Appointment was cancelled, but the doctor's schedule could not be updated." );
            loadAppointments();
            return;
        }
 
        JOptionPane.showMessageDialog(this, "Appointment cancelled.");
        loadAppointments();
    }//GEN-LAST:event_CancelButtonActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        Appointment appointmentWindow = new Appointment();
        appointmentWindow.setPatientId(patientId);
        appointmentWindow.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton2ActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new CancelAppointment().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton CancelButton;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel welcomelabel;
    // End of variables declaration//GEN-END:variables
}
