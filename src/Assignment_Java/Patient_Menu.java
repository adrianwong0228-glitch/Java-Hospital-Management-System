/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Assignment_Java;

import javax.swing.JOptionPane;



public class Patient_Menu extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Patient_Menu.class.getName());
    
    private String patientId;
    

    public Patient_Menu() {
        initComponents();
    }
    
    public void setPatientId(String id){
        this.patientId = id;
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Appointment = new javax.swing.JButton();
        editProfile = new javax.swing.JButton();
        medical_Record = new javax.swing.JButton();
        submitFeedback = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        Appointment.setText("Appointment");
        Appointment.addActionListener(this::AppointmentActionPerformed);

        editProfile.setText("Edit Personal Profile");
        editProfile.addActionListener(this::editProfileActionPerformed);

        medical_Record.setText("View Medical History");
        medical_Record.addActionListener(this::medical_RecordActionPerformed);

        submitFeedback.setText("Submit Rating/Feedback");
        submitFeedback.addActionListener(this::submitFeedbackActionPerformed);

        jButton2.setText("Logout");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(74, 74, 74)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(editProfile, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(Appointment, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(medical_Record, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(submitFeedback, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE))))
                .addContainerGap(90, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addComponent(editProfile, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(Appointment, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(medical_Record, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(submitFeedback, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 21, Short.MAX_VALUE)
                .addComponent(jButton2)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    
    
    private void AppointmentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AppointmentActionPerformed
        // TODO add your handling code here:
        if (patientId == null || patientId.isEmpty()){
            JOptionPane.showMessageDialog(this,"No patient logged in.");
            return;
        }
        Appointment appointmentWindow = new Appointment();
        appointmentWindow.setPatientId(patientId);
        appointmentWindow.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_AppointmentActionPerformed

    private void editProfileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editProfileActionPerformed
        if (patientId == null || patientId.isEmpty()){
            JOptionPane.showMessageDialog(this,"No patient logged in.");
            return;
        }
        EditProfileGUI profileWindow = new EditProfileGUI(patientId, "PATIENT");
        profileWindow.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_editProfileActionPerformed

    private void submitFeedbackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_submitFeedbackActionPerformed
        if (patientId == null || patientId.isEmpty()){
            JOptionPane.showMessageDialog(this,"No patient logged in.");
            return;
        }
 
        Feedback feedbackWindow = new Feedback();
        feedbackWindow.setPatientId(patientId);
        feedbackWindow.setVisible(true);
        this.setVisible(false);
        
    }//GEN-LAST:event_submitFeedbackActionPerformed

    private void medical_RecordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_medical_RecordActionPerformed
        if (patientId == null || patientId.isEmpty()){
            JOptionPane.showMessageDialog(this,"No patient logged in.");
            return;
        }
 
        Medical_record medicalWindow = new Medical_record();
        medicalWindow.setPatientId(patientId);
        medicalWindow.setVisible(true);
        this.setVisible(false);
        
    }//GEN-LAST:event_medical_RecordActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        new LoginGUI().setVisible(true);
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
        java.awt.EventQueue.invokeLater(() -> new Patient_Menu().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Appointment;
    private javax.swing.JButton editProfile;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton medical_Record;
    private javax.swing.JButton submitFeedback;
    // End of variables declaration//GEN-END:variables
}
