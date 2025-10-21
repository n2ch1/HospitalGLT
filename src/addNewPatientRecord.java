
import java.awt.Color;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.text.*;
import javax.swing.text.AbstractDocument;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

public class addNewPatientRecord extends javax.swing.JFrame { 
    
    public addNewPatientRecord() {
        initComponents();
        
        ((AbstractDocument)CONTACT.getDocument()).setDocumentFilter(new ContactNumberFilter(warningLabel));
        ((AbstractDocument)AGE.getDocument()).setDocumentFilter(new ContactNumberFilter(null));
        
        setLocationRelativeTo(null);
        setVisible(true);
        
        
        
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        BLOOD = new javax.swing.JComboBox<>();
        NAME = new javax.swing.JTextField();
        warningLabel = new javax.swing.JLabel();
        CONTACT = new javax.swing.JTextField();
        ADDRESS = new javax.swing.JTextField();
        DISEASE = new javax.swing.JTextField();
        AGE = new javax.swing.JTextField();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        ID = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setLocation(new java.awt.Point(280, 150));
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("Patient ID");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 30, 112, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("Name");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 80, 60, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("Contact No.");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 130, 90, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setText("Age");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 180, 37, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(0, 0, 0));
        jLabel5.setText("Gender");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 240, -1, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setText("Blood Type");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 290, 90, -1));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 0, 0));
        jLabel7.setText("Address");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 340, -1, -1));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(0, 0, 0));
        jLabel8.setText("Any Disease Suffered Earlier");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 370, 250, -1));

        jComboBox1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Male", "Female" }));
        jComboBox1.setSelectedIndex(-1);
        jComboBox1.setToolTipText("Select Gender");
        jComboBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox1ActionPerformed(evt);
            }
        });
        getContentPane().add(jComboBox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 230, 225, -1));

        BLOOD.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        BLOOD.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-" }));
        BLOOD.setSelectedIndex(-1);
        BLOOD.setToolTipText("Select Blood Type");
        BLOOD.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BLOODActionPerformed(evt);
            }
        });
        getContentPane().add(BLOOD, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 280, 225, -1));

        NAME.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        getContentPane().add(NAME, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 80, 225, -1));

        warningLabel.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        warningLabel.setForeground(new java.awt.Color(255, 0, 0));
        getContentPane().add(warningLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 150, 340, 30));

        CONTACT.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        getContentPane().add(CONTACT, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 130, 225, -1));

        ADDRESS.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        ADDRESS.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ADDRESSActionPerformed(evt);
            }
        });
        getContentPane().add(ADDRESS, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 330, 225, -1));

        DISEASE.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        getContentPane().add(DISEASE, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 390, 425, -1));

        AGE.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        AGE.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AGEActionPerformed(evt);
            }
        });
        getContentPane().add(AGE, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 180, 225, -1));

        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Close.png"))); // NOI18N
        jButton2.setText("Close");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 440, 102, 33));

        jButton3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/floppy-disk.png"))); // NOI18N
        jButton3.setText("Save");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 440, 102, 33));

        ID.setBackground(new java.awt.Color(255, 255, 255));
        ID.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        ID.setForeground(new java.awt.Color(0, 0, 0));
        ID.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ID.setOpaque(true);
        getContentPane().add(ID, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 30, 220, 20));

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/add new patient background.jpg"))); // NOI18N
        jLabel9.setText("jLabel9");
        getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -20, 780, 540));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void ADDRESSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ADDRESSActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ADDRESSActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
       String name = NAME.getText().trim();
       String contact = CONTACT.getText().trim();
       String age = AGE.getText().trim();
       String address = ADDRESS.getText().trim();
       String disease = DISEASE.getText().trim();
       
       if (!name.isEmpty() || !contact.isEmpty() || !age.isEmpty() ||
           !address.isEmpty() || !disease.isEmpty()) {
           
           int confirm = JOptionPane.showConfirmDialog(this, 
                   "Some fields have data.\nReset this form?",
                   "Confirm Reset", JOptionPane.YES_NO_OPTION);
        
       
            if (confirm == JOptionPane.YES_OPTION) {
           
             NAME.setText("");
            CONTACT.setText("");
             AGE.setText("");
            jComboBox1.setSelectedIndex(-1);
            BLOOD.setSelectedIndex(-1);
            ADDRESS.setText("");
            DISEASE.setText("");
            ID.setText("");
            JOptionPane.showMessageDialog(this, "Form has been reset!");

            }
        
        } else {   
            setVisible(false);
            new home().setVisible(true);
       }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
       int randomNum = (int)(Math.random()*9000)+ 1000;
       String patientId = "PAT" + randomNum;
       ID.setText(patientId);
       
       String name = NAME.getText();
       String contact = CONTACT.getText();
       String age = AGE.getText();
       String gender = (String) jComboBox1.getSelectedItem();
       String blood = (String) BLOOD.getSelectedItem();
       String address = ADDRESS.getText();
       String disease = DISEASE.getText();
       
       
       
       if (name.isEmpty() || age.isEmpty() || contact.isEmpty() || blood.isEmpty() || address.isEmpty() || disease.isEmpty()) {
           JOptionPane.showMessageDialog(this, "Please fill in all fields!");
           return;
       } 
       try (PrintWriter out = new PrintWriter(new BufferedWriter(new FileWriter("patients.txt", true)))) {
           String Address = "\"" + address + "\"";
           out.println(patientId + "," + name + "," + contact + "," + age + "," + gender + "," + blood + "," + Address + "," + disease);
       } catch (IOException ex) {
           JOptionPane.showMessageDialog(this, "Error saving data: " + ex.getMessage());
           return;
       } 
       JOptionPane.showMessageDialog(this, "Patient saved succesfully!\nID: " + patientId);
       
       NAME.setText("");
       CONTACT.setText("");
       AGE.setText("");
       jComboBox1.setSelectedIndex(-1);
       BLOOD.setSelectedIndex(-1);
       ADDRESS.setText("");
       DISEASE.setText("");

      
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed
       
    }//GEN-LAST:event_jComboBox1ActionPerformed

    private void AGEActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AGEActionPerformed
        
    }//GEN-LAST:event_AGEActionPerformed

    private void BLOODActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BLOODActionPerformed
        
    }//GEN-LAST:event_BLOODActionPerformed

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
            java.util.logging.Logger.getLogger(addNewPatientRecord.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(addNewPatientRecord.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(addNewPatientRecord.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(addNewPatientRecord.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new addNewPatientRecord().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField ADDRESS;
    private javax.swing.JTextField AGE;
    private javax.swing.JComboBox<String> BLOOD;
    private javax.swing.JTextField CONTACT;
    private javax.swing.JTextField DISEASE;
    private javax.swing.JLabel ID;
    private javax.swing.JTextField NAME;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel warningLabel;
    // End of variables declaration//GEN-END:variables

    private static class ContactNumberFilter extends DocumentFilter {
        private final JLabel warningLabel;
    
        public ContactNumberFilter(JLabel warningLabel) {
        this.warningLabel = warningLabel;
        }
    
        @Override 
        public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr) throws BadLocationException {
            if (string == null) return;
            String newText = fb.getDocument().getText(0, fb.getDocument().getLength()) + string;
            if (newText.matches("\\d{0,11}")) {
                super.insertString(fb, offset, string, attr);
                if (warningLabel != null) {
                    warningLabel.setText("");
                    warningLabel.setForeground(Color.BLACK);
                }
            } else {
                    if (warningLabel != null) {
                        warningLabel.setText("Only 11-digit numbers allowed.");
                        warningLabel.setForeground(Color.RED);
                    }
                }
            }
        
        @Override
        public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs) throws BadLocationException {
            if (text == null) return;
            
            String currentText = fb.getDocument().getText(0, fb.getDocument().getLength());
            String newText = currentText.substring(0, offset) + text + currentText.substring(offset + length);
            
            if (newText.matches("\\d{0,11}")) {
                super.replace(fb, offset, length, text, attrs);
                
                if (warningLabel != null) {
                    warningLabel.setText("");
                    warningLabel.setForeground(Color.BLACK);
                }
            } else {
                if (warningLabel != null) {
                    warningLabel.setText("Only 11-digit numbers allowed.");
                    warningLabel.setForeground(Color.RED);
                }
            }
        }
    }
    
}
