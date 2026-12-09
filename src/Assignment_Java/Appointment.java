/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Assignment_Java;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
/**
 *
 * @author user
 */
public class Appointment extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Appointment.class.getName());
    private String patientId;

    /**
     * Creates new form Appointment
     */
    public Appointment() {
        initComponents();
    }
    
    void setPatientId(String patientId){
        this.patientId = patientId;
    }
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        viewApp = new javax.swing.JButton();
        RescheduleApp = new javax.swing.JButton();
        BookApp = new javax.swing.JButton();
        CancelApp = new javax.swing.JButton();
        Back1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        viewApp.setText("View Appointment");
        viewApp.addActionListener(this::viewAppActionPerformed);

        RescheduleApp.setText("Reschedule Appointment");
        RescheduleApp.addActionListener(this::RescheduleAppActionPerformed);

        BookApp.setText("Book Apppointment");
        BookApp.addActionListener(this::BookAppActionPerformed);

        CancelApp.setText("Cancel Appointment");
        CancelApp.addActionListener(this::CancelAppActionPerformed);

        Back1.setText("Back");
        Back1.addActionListener(this::Back1ActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(112, 112, 112)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(viewApp, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(CancelApp, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(BookApp, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(RescheduleApp, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(Back1, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(122, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(47, 47, 47)
                .addComponent(viewApp, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 15, Short.MAX_VALUE)
                .addComponent(BookApp, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(RescheduleApp, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(CancelApp, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25)
                .addComponent(Back1)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void viewAppActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viewAppActionPerformed
        if (patientId == null || patientId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No patient logged in.");
            return;
        }
        ViewAppointment viewWindow = new ViewAppointment();
        viewWindow.setPatientId(patientId); 
        viewWindow.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_viewAppActionPerformed

    private void BookAppActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BookAppActionPerformed
        if (patientId == null || patientId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No patient logged in.");
            return;
        }
        BookAppointment BookWindow = new BookAppointment();
        BookWindow.setPatientId(patientId); 
        BookWindow.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_BookAppActionPerformed

    private void CancelAppActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CancelAppActionPerformed
        if (patientId == null || patientId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No patient logged in.");
            return;
        }
        CancelAppointment CancelWindow = new CancelAppointment();
        CancelWindow.setPatientId(patientId); 
        CancelWindow.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_CancelAppActionPerformed

    private void RescheduleAppActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RescheduleAppActionPerformed
        if (patientId == null || patientId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No patient logged in.");
            return;
        }
 
        RescheduleAppointment RescheduleWindow = new RescheduleAppointment();
        RescheduleWindow.setPatientId(patientId); 
        RescheduleWindow.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_RescheduleAppActionPerformed

    private void Back1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Back1ActionPerformed
        Patient_Menu pmenu = new Patient_Menu();
        pmenu.setPatientId(patientId);
        pmenu.setVisible(true);
        this.dispose();
        
    }//GEN-LAST:event_Back1ActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new Appointment().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Back1;
    private javax.swing.JButton BookApp;
    private javax.swing.JButton CancelApp;
    private javax.swing.JButton RescheduleApp;
    private javax.swing.JButton viewApp;
    // End of variables declaration//GEN-END:variables

}
