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
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author user
 */
public class RescheduleAppointment extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(RescheduleAppointment.class.getName());
    
    private String patientId;
    
    private List<String[]> appointmentList = new ArrayList<>();
    private List<String[]> doctorList = new ArrayList<>();
    private List<String[]> slotList = new ArrayList<>();
    
    
    public RescheduleAppointment() {
        initComponents();
    }
    
    void setPatientId(String patientId){
        this.patientId = patientId;
        welcomelabel.setText("Welcome, "+Patient.getNameById(patientId));
        loadAppointments();
        loadDoctors();
    }
    
    private void loadAppointments(){
        appointmentList.clear();
        List<Object[]> rows = new ArrayList<>();
 
        try {
            BufferedReader r = new BufferedReader(new FileReader(FileLocation.APPOINTMENTS));
            String line;
            while ((line = r.readLine()) != null) {
                String[] data = line.split("\\|");
                
                if(data.length ==5){
                    String appointmentId = data[0];
                    String patientIdData = data[1];
                    String doctorId = data[2];
                    String dateTime = data[3];
                    String status = data[4];

                    if (patientIdData.equals(patientId) && status.equalsIgnoreCase("BOOKED")) {
                        String doctorName = Patient.getNameById(doctorId);
                        appointmentList.add(new String[]{appointmentId, doctorId, dateTime, status});
                        rows.add(new Object[]{appointmentId, doctorName, dateTime, status});
                    }
                }
            }r.close();
            
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error loading appointments.");
        }
 
        DefaultTableModel model = new DefaultTableModel(
            rows.toArray(new Object[0][]),new String[]{"AppID", "Doctor Name", "DateTime", "Status"}) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;//cannot edit table
            }
        };
        jTable1.setModel(model);
    }
    
    private void loadDoctors() {
        doctorList.clear();
        List<String> names = new ArrayList<>();
 
        try {
            BufferedReader br = new BufferedReader(new FileReader(FileLocation.USERS));
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split("\\|");
                if (data.length == 7) {
                    String doctorId = data[0];
                    String doctorName = data[1];
                    String role = data[6];

                    if (role.equalsIgnoreCase("DOCTOR")) {
                        doctorList.add(new String[]{doctorId, doctorName});
                        names.add(doctorName);
                    }
                }
            }
            br.close();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error loading doctors.");
        }
 
        selectNewDoc.setModel(new DefaultComboBoxModel<>(names.toArray(new String[0])));
        loadAvailableSlots();
    }
    private void loadAvailableSlots() {
        slotList.clear();
        List<String> displayTimes = new ArrayList<>();
 
        int doctorIndex = selectNewDoc.getSelectedIndex();
        if (doctorIndex >= 0 && doctorIndex < doctorList.size()) {
            String doctorId = doctorList.get(doctorIndex)[0];
 
            try {
                BufferedReader r = new BufferedReader(new FileReader(FileLocation.DOCTOR_SCHEDULE));
                String line;
                while ((line = r.readLine()) != null) {
                    String[] data = line.split("\\|");

                    if (data.length == 7 && data[1].equals(doctorId) && data[6].equalsIgnoreCase("AVAILABLE")) {
                        String displayText = data[2] + " " + data[4];
                        slotList.add(new String[]{data[0], displayText});
                        displayTimes.add(displayText);
                    }
                }
                r.close();
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Error loading available slots: " + e.getMessage());
            }
        }
 
        if (displayTimes.isEmpty()) {
            displayTimes.add("No available slots");
        }
        selectNewSlot.setModel(new DefaultComboBoxModel<>(displayTimes.toArray(new String[0])));
    }
    
    
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane2 = new javax.swing.JScrollPane();
        jList1 = new javax.swing.JList<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        selectNewDoc = new javax.swing.JComboBox<>();
        welcomelabel1 = new javax.swing.JLabel();
        welcomelabel = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        selectNewSlot = new javax.swing.JComboBox<>();
        Reschedule = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();

        jList1.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane2.setViewportView(jList1);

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

        selectNewDoc.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        selectNewDoc.addActionListener(this::selectNewDocActionPerformed);

        welcomelabel1.setText("Please choose an appointment to rechedule:");

        welcomelabel.setText("Welcome, ");

        jLabel1.setText("Select New Doctor:");

        jLabel2.setText("New Available Slot: ");

        selectNewSlot.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        selectNewSlot.addActionListener(this::selectNewSlotActionPerformed);

        Reschedule.setText("Reschedule");
        Reschedule.addActionListener(this::RescheduleActionPerformed);

        jButton2.setText("Back");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(0, 80, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(welcomelabel, javax.swing.GroupLayout.PREFERRED_SIZE, 249, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 402, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(welcomelabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 249, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jButton2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(Reschedule, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(93, 93, 93)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(91, 91, 91)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(selectNewDoc, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(selectNewSlot, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(80, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(31, Short.MAX_VALUE)
                .addComponent(welcomelabel, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(welcomelabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(selectNewDoc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addGap(21, 21, 21)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(selectNewSlot, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addGap(29, 29, 29)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Reschedule)
                    .addComponent(jButton2))
                .addGap(33, 33, 33))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void selectNewSlotActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_selectNewSlotActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_selectNewSlotActionPerformed

    private void RescheduleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RescheduleActionPerformed
        int selectedRow = jTable1.getSelectedRow();
        if (selectedRow < 0 || selectedRow >= appointmentList.size()) {
            JOptionPane.showMessageDialog(this, "Please select an appointment to reschedule.");
            return;
        }
        String apptId = appointmentList.get(selectedRow)[0];
        String oldDoctorId = appointmentList.get(selectedRow)[1];
        String oldDateTime = appointmentList.get(selectedRow)[2];
 
        int doctorIndex = selectNewDoc.getSelectedIndex();
        if (doctorIndex < 0 || doctorIndex >= doctorList.size()) {
            JOptionPane.showMessageDialog(this, "Please select a doctor.");
            return;
        }
        String newDoctorId = doctorList.get(doctorIndex)[0];
 
        int slotIndex = selectNewSlot.getSelectedIndex();
        if (slotIndex < 0 || slotIndex >= slotList.size()) {
            JOptionPane.showMessageDialog(this, "No available slot selected for this doctor.");
            return;
        }
        String newSlotId = slotList.get(slotIndex)[0];
        String newDateTime = slotList.get(slotIndex)[1];
 
        int confirm = JOptionPane.showConfirmDialog(this,
                "Reschedule appointment " + apptId + " to " + newDateTime + "?",
                "Confirm Reschedule", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }
 
        //Step 1 and 2: update doctor_schedule.txt
        try {
            List<String> scheduleLines = new ArrayList<>();
            BufferedReader r = new BufferedReader(new FileReader(FileLocation.DOCTOR_SCHEDULE));
            String line;
            boolean newSlotFound = false;
            while ((line = r.readLine()) != null) {
                String[] data = line.split("\\|");
                if (data.length == 7 && data[1].equals(oldDoctorId)) {
                    String rebuiltDisplay = data[2] + " " + data[4];
                    if (rebuiltDisplay.equals(oldDateTime)) {
                        data[6] = "AVAILABLE"; // free the old slot
                        line = String.join("|", data);
                    }
                }

                String[] checkData = line.split("\\|");
                if (checkData.length == 7 && checkData[0].equals(newSlotId) && checkData[1].equals(newDoctorId)) {
                    checkData[6] = "BOOKED"; // book the new slot
                    line = String.join("|", checkData);
                    newSlotFound = true;
                }
                scheduleLines.add(line);
            }
            r.close();
 
            if (!newSlotFound) {
                JOptionPane.showMessageDialog(this, "The selected new slot is no longer available. Please pick another.");
                loadAvailableSlots();
                return;
            }
 
            BufferedWriter w = new BufferedWriter(new FileWriter(FileLocation.DOCTOR_SCHEDULE));
            for (String l : scheduleLines) {
                w.write(l);
                w.newLine();
            }
            w.close();
 
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error updating doctor schedule: " + e.getMessage());
            return;
        }
 
        //Step 3: update appointments.txt
        try {
            List<String> apptLines = new ArrayList<>();
            BufferedReader r = new BufferedReader(new FileReader(FileLocation.APPOINTMENTS));
            String line;
            boolean apptFound = false;
            while ((line = r.readLine()) != null) {
                String[] data = line.split("\\|");
                if (data.length == 5 && data[0].equals(apptId) && data[1].equals(patientId)) {
                    data[2] = newDoctorId;
                    data[3] = newDateTime;
                    line = String.join("|", data);
                    apptFound = true;
                }
                apptLines.add(line);
            }
            r.close();
 
            if (!apptFound) {
                JOptionPane.showMessageDialog(this, "Appointment not found under your account.");
                loadAppointments();
                return;
            }
 
            BufferedWriter w = new BufferedWriter(new FileWriter(FileLocation.APPOINTMENTS));
            for (String l : apptLines) {
                w.write(l);
                w.newLine();
            }
            w.close();
 
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Slots were updated, but the appointment record could not be saved: " + e.getMessage());
            loadAppointments();
            return;
        }
 
        JOptionPane.showMessageDialog(this, "Appointment rescheduled to " + newDateTime + "!");
        loadAppointments();
        loadAvailableSlots();
    }//GEN-LAST:event_RescheduleActionPerformed

    private void selectNewDocActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_selectNewDocActionPerformed
        loadAvailableSlots();
    }//GEN-LAST:event_selectNewDocActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        Appointment appointmentWindow = new Appointment();
        appointmentWindow.setPatientId(patientId);
        appointmentWindow.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton2ActionPerformed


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
        java.awt.EventQueue.invokeLater(() -> new RescheduleAppointment().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Reschedule;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JList<String> jList1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JComboBox<String> selectNewDoc;
    private javax.swing.JComboBox<String> selectNewSlot;
    private javax.swing.JLabel welcomelabel;
    private javax.swing.JLabel welcomelabel1;
    // End of variables declaration//GEN-END:variables
}
