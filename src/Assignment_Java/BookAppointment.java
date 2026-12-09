/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Assignment_Java;


import java.io.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
/**
 *
 * @author user
 */
public class BookAppointment extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(BookAppointment.class.getName());
    
    private String patientId;
    private List<String[]> doctorList = new ArrayList<>();
    private List<String[]> slotList = new ArrayList<>();
    
    
    public BookAppointment() {
        initComponents();
        loadDoctors();
    }
    
    void setPatientId(String patientId){
        this.patientId = patientId;
    }
    
    private void loadDoctors() {
        doctorList.clear();
        List<String> displayNames = new ArrayList<>();
 
        try {
            BufferedReader r = new BufferedReader(new FileReader(FileLocation.USERS));
            String line;
            while ((line = r.readLine()) != null) {
                String[] data = line.split("\\|");

                if (data.length == 7 && data[6].equalsIgnoreCase("DOCTOR")) {
                    doctorList.add(new String[]{data[0], data[1]}); 
                    displayNames.add(data[1]);
                }
            }
            r.close();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error loading doctors");
        }
 
        doctorCombo.setModel(new DefaultComboBoxModel<>(displayNames.toArray(new String[0])));
        loadAvailableSlots(); // load slots for whichever doctor ends up selected first
    }
 

    private void loadAvailableSlots() {
        slotList.clear();
        List<String> displayTimes = new ArrayList<>();
 
        int doctorIndex = doctorCombo.getSelectedIndex();
        if (doctorIndex >= 0 && doctorIndex < doctorList.size()) {
            String doctorId = doctorList.get(doctorIndex)[0];
 
            try {
                BufferedReader r = new BufferedReader(new FileReader(FileLocation.DOCTOR_SCHEDULE));
                String line;
                while ((line =r.readLine()) != null) {
                    String[] data = line.split("\\|");

                    if (data.length == 7 && data[1].equals(doctorId) && data[6].equalsIgnoreCase("AVAILABLE")) {
                        String displayText = data[2] + " " + data[4];
                        slotList.add(new String[]{data[0], displayText});
                        displayTimes.add(displayText);
                    }
                }
                r.close();
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Error loading available slots");
            }
        }
 
        if (displayTimes.isEmpty()) {
            displayTimes.add("No available slots");
        }
 
        slotCombo.setModel(new DefaultComboBoxModel<>(displayTimes.toArray(new String[0])));
    }
    
    private String generateNextAppointmentId() {
        int maxNum = 0;
        try {
            BufferedReader r = new BufferedReader(new FileReader(FileLocation.APPOINTMENTS));
            String line;
            while ((line = r.readLine()) != null) {
                String[] data = line.split("\\|");
                if (data.length > 0 && data[0].startsWith("A")) {
                    try {
                        int num = Integer.parseInt(data[0].substring(1));
                        if (num > maxNum) {
                            maxNum = num;
                        }
                    } catch (NumberFormatException e) {}
                }
            }
            r.close();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error generating new ID");
        }
        return String.format("A%03d", maxNum + 1);
    }
 


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        BookButton = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        doctorCombo = new javax.swing.JComboBox<>();
        slotCombo = new javax.swing.JComboBox<>();
        jButton2 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        BookButton.setText("Book");
        BookButton.addActionListener(this::BookButtonActionPerformed);

        jLabel1.setText("Select Doctor: ");

        jLabel2.setText("Available Slots: ");

        doctorCombo.addActionListener(this::doctorComboActionPerformed);

        jButton2.setText("Back");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(58, 58, 58)
                        .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(BookButton, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(68, 68, 68)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 19, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(doctorCombo, 0, 153, Short.MAX_VALUE)
                            .addComponent(slotCombo, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addGap(56, 56, 56))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(54, 54, 54)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(doctorCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1))
                        .addGap(54, 54, 54))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel2)
                        .addComponent(slotCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 79, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton2)
                    .addComponent(BookButton))
                .addGap(68, 68, 68))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void doctorComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_doctorComboActionPerformed
        // TODO add your handling code here:
        loadAvailableSlots();
    }//GEN-LAST:event_doctorComboActionPerformed

    private void BookButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BookButtonActionPerformed
        // TODO add your handling code here:
        if (patientId == null || patientId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No patient logged in.");
            return;
        }
 
        int doctorIndex = doctorCombo.getSelectedIndex();
        if (doctorIndex < 0 || doctorIndex >= doctorList.size()) {
            JOptionPane.showMessageDialog(this, "Please select a doctor.");
            return;
        }
        String doctorId = doctorList.get(doctorIndex)[0];
 
        int slotIndex = slotCombo.getSelectedIndex();
        if (slotIndex < 0 || slotIndex >= slotList.size()) {
            JOptionPane.showMessageDialog(this, "No available slot selected for this doctor.");
            return;
        }
        String slotId = slotList.get(slotIndex)[0];
        String dateTime = slotList.get(slotIndex)[1];
 
        try {
            List<String> scheduleLines = new ArrayList<>();
            BufferedReader r = new BufferedReader(new FileReader(FileLocation.DOCTOR_SCHEDULE));
            String line;
            boolean slotFound = false;
            while ((line = r.readLine()) != null) {
                String[] data = line.split("\\|");
                if (data.length == 7 && data[0].equals(slotId) && data[1].equals(doctorId)) {
                    data[6] = "BOOKED";
                    line = String.join("|", data);
                    slotFound = true;
                }
                scheduleLines.add(line);
            }
            r.close();
 
            if (!slotFound) {
                JOptionPane.showMessageDialog(this, "This slot is no longer available. Please pick another.");
                loadAvailableSlots();
                return;
            }
 
            BufferedWriter bw = new BufferedWriter(new FileWriter(FileLocation.DOCTOR_SCHEDULE));
            for (String l : scheduleLines) {
                bw.write(l);
                bw.newLine();
            }
            bw.close();

            String newId = generateNextAppointmentId();
            String newLine = newId + "|" + patientId + "|" + doctorId + "|" + dateTime + "|BOOKED";
 
            BufferedWriter bw2 = new BufferedWriter(new FileWriter(FileLocation.APPOINTMENTS, true));
            bw2.write(newLine);
            bw2.newLine();
            bw2.close();
 
            JOptionPane.showMessageDialog(this, "Appointment booked!\n" + newLine);
 
            loadAvailableSlots(); 
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error booking appointment");
        }
    }//GEN-LAST:event_BookButtonActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new BookAppointment().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BookButton;
    private javax.swing.JComboBox<String> doctorCombo;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JComboBox<String> slotCombo;
    // End of variables declaration//GEN-END:variables
}
