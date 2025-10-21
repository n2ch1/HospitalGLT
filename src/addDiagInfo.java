

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.util.List;
import javax.swing.JCheckBox;

public class addDiagInfo extends javax.swing.JFrame {

    public addDiagInfo() {
        initComponents();
        SAVE.setVisible(true);
        CLOSE.setVisible(true);
        
        jComboBox1.setEnabled(false);
        WARD.addActionListener(e -> {
            if (WARD.isSelected()) {
                jComboBox1.setEnabled(true);
            } else {
                jComboBox1.setEnabled(false);
                jComboBox1.setSelectedIndex(-1);
            }
        });
        
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        SearchID = new javax.swing.JTextField();
        Search1 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        Table = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        SYM = new javax.swing.JTextField();
        DIAG = new javax.swing.JTextField();
        MEDI = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        WARD = new javax.swing.JCheckBox();
        jLabel7 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        SAVE = new javax.swing.JButton();
        CLOSE = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setLocation(new java.awt.Point(280, 150));
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("Patient ID");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(422, 32, -1, -1));

        SearchID.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        SearchID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SearchIDActionPerformed(evt);
            }
        });
        getContentPane().add(SearchID, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 29, 138, -1));

        Search1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        Search1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/search.png"))); // NOI18N
        Search1.setText("Search");
        Search1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Search1ActionPerformed(evt);
            }
        });
        getContentPane().add(Search1, new org.netbeans.lib.awtextra.AbsoluteConstraints(674, 29, -1, -1));

        Table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Patient ID", "Name", "Contact No.", "Age", "Gender", "Blood Type", "Address", "Disease"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(Table);
        if (Table.getColumnModel().getColumnCount() > 0) {
            Table.getColumnModel().getColumn(0).setMinWidth(100);
            Table.getColumnModel().getColumn(0).setMaxWidth(100);
            Table.getColumnModel().getColumn(2).setMinWidth(110);
            Table.getColumnModel().getColumn(2).setMaxWidth(110);
            Table.getColumnModel().getColumn(3).setMinWidth(55);
            Table.getColumnModel().getColumn(3).setMaxWidth(55);
            Table.getColumnModel().getColumn(4).setMinWidth(70);
            Table.getColumnModel().getColumn(4).setMaxWidth(70);
            Table.getColumnModel().getColumn(5).setMinWidth(75);
            Table.getColumnModel().getColumn(5).setMaxWidth(75);
            Table.getColumnModel().getColumn(7).setMinWidth(75);
            Table.getColumnModel().getColumn(7).setMaxWidth(75);
        }

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 92, 768, 48));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("Symptoms");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(21, 205, 90, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setText("Diagnosis");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(21, 278, 69, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(0, 0, 0));
        jLabel5.setText("Medicines");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(21, 350, -1, -1));
        getContentPane().add(SYM, new org.netbeans.lib.awtextra.AbsoluteConstraints(159, 205, 175, -1));

        DIAG.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DIAGActionPerformed(evt);
            }
        });
        getContentPane().add(DIAG, new org.netbeans.lib.awtextra.AbsoluteConstraints(159, 272, 175, -1));

        MEDI.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MEDIActionPerformed(evt);
            }
        });
        getContentPane().add(MEDI, new org.netbeans.lib.awtextra.AbsoluteConstraints(159, 348, 175, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setText("Ward Required?");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(472, 208, -1, -1));

        WARD.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        WARD.setForeground(new java.awt.Color(0, 0, 0));
        WARD.setText("Yes");
        WARD.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                WARDActionPerformed(evt);
            }
        });
        getContentPane().add(WARD, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 206, 50, -1));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 0, 0));
        jLabel7.setText("Type of Ward");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(473, 275, 98, -1));

        jComboBox1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jComboBox1.setForeground(new java.awt.Color(0, 0, 0));
        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "...", "General", "Single", "Dou" }));
        getContentPane().add(jComboBox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(577, 272, 94, -1));

        SAVE.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        SAVE.setIcon(new javax.swing.ImageIcon(getClass().getResource("/floppy-disk.png"))); // NOI18N
        SAVE.setText("SAVE");
        SAVE.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SAVEActionPerformed(evt);
            }
        });
        getContentPane().add(SAVE, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 420, 130, 40));

        CLOSE.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        CLOSE.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Close.png"))); // NOI18N
        CLOSE.setText("CLOSE");
        CLOSE.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CLOSEActionPerformed(evt);
            }
        });
        getContentPane().add(CLOSE, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 420, 130, 40));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/add new patient background.jpg"))); // NOI18N
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void DIAGActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DIAGActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_DIAGActionPerformed

    private void WARDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_WARDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_WARDActionPerformed

    private void MEDIActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MEDIActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_MEDIActionPerformed

    private void SearchIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SearchIDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_SearchIDActionPerformed

    private void Search1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Search1ActionPerformed
        String searchID = SearchID.getText().trim();
        DefaultTableModel model = (DefaultTableModel) Table.getModel();
        model.setRowCount(0);
        
        try (BufferedReader br = new BufferedReader(new FileReader("patients.txt"))) {
            String line;
            boolean found = false;
            
            while ((line = br.readLine()) != null) {
            String[] data = line.split(",(?=([^\"]*\"[^\"]*\")*[^\"]*$)");
                if (data[0].equalsIgnoreCase(searchID)) {
                    for (int i = 0; i < data.length; i++) {
                        data[i] = data[i].replace("\"", "").trim();
                    }
                    model.addRow(data);
                    found = true;
                    break;
                }
            }
            
            if (!found) {
                JOptionPane.showMessageDialog(this, "No patient found with ID: " + searchID);
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error reading file" + e.getMessage());
        }
    }//GEN-LAST:event_Search1ActionPerformed

    private void SAVEActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SAVEActionPerformed
       String patientId = SearchID.getText().trim();
       String symptoms = SYM.getText().trim();
       String diagnosis = DIAG.getText().trim();
       String medicines = MEDI.getText().trim();
       String wardType = (String) jComboBox1.getSelectedItem();
       String ward = WARD.isSelected() ? "YES" : "NO";
      
       
       if (patientId.isEmpty()) {
           JOptionPane.showMessageDialog(this, "Please search and select a Patient ID first!");
           return;
       }
       if (symptoms.isEmpty() || diagnosis.isEmpty() || medicines.isEmpty()) {
           JOptionPane.showMessageDialog(this, "Please fill in all fields before saving!");
           return;
       }

        try  (PrintWriter out = new PrintWriter(new BufferedWriter(new FileWriter("patientss.txt", true)))) {
          out.println(patientId + "," + symptoms + "," + diagnosis + "," + medicines + "," + ward + "," + wardType);
        } catch (IOException ex) {
           JOptionPane.showMessageDialog(this, "Error saving data: " + ex.getMessage());
           return;
        } 
          JOptionPane.showMessageDialog(this, "Patient medical record saved successfully!");
          
          SYM.setText("");
          DIAG.setText("");
          MEDI.setText("");
          WARD.setSelected(false);
          jComboBox1.setSelectedIndex(0);
      
    }//GEN-LAST:event_SAVEActionPerformed

    private void CLOSEActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CLOSEActionPerformed
        setVisible(false);
    }//GEN-LAST:event_CLOSEActionPerformed

    public static void main(String args[]) {
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Windows".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(addDiagInfo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(addDiagInfo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(addDiagInfo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(addDiagInfo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new addDiagInfo().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton CLOSE;
    private javax.swing.JTextField DIAG;
    private javax.swing.JTextField MEDI;
    private javax.swing.JButton SAVE;
    private javax.swing.JTextField SYM;
    private javax.swing.JButton Search1;
    private javax.swing.JTextField SearchID;
    private javax.swing.JTable Table;
    private javax.swing.JCheckBox WARD;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
