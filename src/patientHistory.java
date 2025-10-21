
import java.awt.Component;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumn;
import javax.swing.table.TableModel;

public class patientHistory extends javax.swing.JFrame {
    
    DefaultTableModel model;
    JTable table;
    

    public patientHistory() {
        initComponents();
        
        jScrollPane1.setVerticalScrollBarPolicy(javax.swing.JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        TAB.setRowHeight(25);
        TAB.setFillsViewportHeight(true);
        TAB.getTableHeader().setReorderingAllowed(false);
        TAB.getTableHeader().setResizingAllowed(true);
        TAB.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        adjustColumnWidths(TAB);
    }
    
    private void adjustColumnWidths(javax.swing.JTable table) {
        TableModel model = table.getModel();
        for (int col = 0; col < table.getColumnCount(); col++) {
            TableColumn column = table.getColumnModel().getColumn(col);
            int width = 100;
            for (int row = 0; row < table.getRowCount(); row++) {
                TableCellRenderer renderer = table.getCellRenderer(row, col);
                Component comp = table.prepareRenderer(renderer, row, col);
                width = Math.max(comp.getPreferredSize().width + 20, width);
            }
            column.setPreferredWidth(width);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane2 = new javax.swing.JScrollPane();
        jScrollPane1 = new javax.swing.JScrollPane();
        TAB = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();
        SEA = new javax.swing.JButton();
        PI = new javax.swing.JTextField();

        jScrollPane2.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_ALWAYS);
        jScrollPane2.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setLocation(new java.awt.Point(280, 150));
        setUndecorated(true);

        TAB.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Patient ID", "Name", "Contact", "Age", "Gender", "Blood Type", "Address", "Disease", "Symptoms", "Diagnosis", "Medicines", "Ward", "Ward Type", "Doctor", "Admit Date", "Patient Type", "Room"
            }
        ));
        TAB.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TABMouseClicked(evt);
            }
        });
        TAB.addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentShown(java.awt.event.ComponentEvent evt) {
                TABComponentShown(evt);
            }
        });
        jScrollPane1.setViewportView(TAB);

        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Close.png"))); // NOI18N
        jButton1.setText("CLOSE");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        SEA.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        SEA.setIcon(new javax.swing.ImageIcon(getClass().getResource("/search.png"))); // NOI18N
        SEA.setText("Search");
        SEA.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SEAActionPerformed(evt);
            }
        });

        PI.setBackground(new java.awt.Color(255, 255, 255));
        PI.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        PI.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PIActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 768, Short.MAX_VALUE)
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(50, 50, 50))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(PI, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(SEA, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(59, 59, 59))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(SEA, javax.swing.GroupLayout.DEFAULT_SIZE, 40, Short.MAX_VALUE)
                    .addComponent(PI, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 326, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents
    
    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        setVisible(false);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void TABMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TABMouseClicked
        
    }//GEN-LAST:event_TABMouseClicked

    private void SEAActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SEAActionPerformed
       String patientId = PI.getText().trim();
       
       if (patientId.isEmpty()) {
           JOptionPane.showMessageDialog(this, "Please enter a Patient ID!");
           return;
       }
       File file1 = new File("patients.txt");
       File file2 = new File("patientss.txt");
       File file3 = new File("patientsss.txt");
       
       try {
           if (!file1.exists()) file1.createNewFile();
           if (!file2.exists()) file2.createNewFile();
           if (!file3.exists()) file3.createNewFile();
       } catch (IOException e) {
           JOptionPane.showMessageDialog(this, "Error creating files: " + e.getMessage());
           return;
       }
       
       DefaultTableModel model = (DefaultTableModel) TAB.getModel();
       model.setRowCount(0);
       boolean found = false;
       
       try (BufferedReader br1 = new BufferedReader(new FileReader(file1))) {
           String line1;
           
           while ((line1 = br1.readLine()) != null) {
               String[] parts1 = line1.split(",(?=([^\"]*\"[^\"]*\")*[^\"]*$)");
               if (parts1.length < 8) continue; 
               
               String id = parts1[0].trim();
               if (id.equalsIgnoreCase(patientId)) {
                   found = true;
                   
                   String name = parts1[1].trim();
                   String contact = parts1[2].trim();
                   String age = parts1[3].trim();
                   String gender = parts1[4].trim();
                   String blood = parts1[5].trim();
                   String address = parts1[6].replace("\"", "").trim();
                   String disease = parts1[7].trim();
                   
                   String[] diag = null;
                   
                   try (BufferedReader br2 = new BufferedReader(new FileReader(file2))) {
                       String line2;
                       while ((line2 = br2.readLine()) != null) {
                            String[] parts2 = line2.split(",(?=([^\"]*\"[^\"]*\")*[^\"]*$)");
                            if (parts2.length < 6) continue; 
                            if (parts2[0].trim().equalsIgnoreCase(patientId)) {
                                diag = parts2;
                                break;
                            }
                       }
                   }
                   
                   String [] diag1 = null;
                
                   try (BufferedReader br3 = new BufferedReader(new FileReader(file3))) {
                       String line3;
                       while ((line3 = br3.readLine()) != null) {
                            String[] parts3 = line3.split(",(?=([^\"]*\"[^\"]*\")*[^\"]*$)");
                            if (parts3.length < 4) continue; 
                            if (parts3[0].trim().equalsIgnoreCase(patientId)) {
                              diag1 = parts3;
                                break;
                            }
                       }
                   }
                   
                   model.addRow(new Object[]{id, name, contact, age, gender, blood, address, disease, 
                      (diag != null ? diag[1] : ""), 
                      (diag != null ? diag[2] : ""), 
                      (diag != null ? diag[3] : ""), 
                      (diag != null ? diag[4] : ""), 
                      (diag != null ? diag[5] : ""),
                      (diag1 != null ? diag1[1] : ""),
                      (diag1 != null ? diag1[2] : ""),
                      (diag1 != null ? diag1[3] : ""),
                      (diag1 != null ? diag1[4] : ""),
                     
                   });
                   break;
                }
            }

            if (!found) {
               JOptionPane.showMessageDialog(this, "Patient ID not found!");
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error reading patient files: " + ex.getMessage());
        }  
    }//GEN-LAST:event_SEAActionPerformed

    private void PIActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PIActionPerformed
        
    }//GEN-LAST:event_PIActionPerformed

    private void TABComponentShown(java.awt.event.ComponentEvent evt) {//GEN-FIRST:event_TABComponentShown
      
    }//GEN-LAST:event_TABComponentShown

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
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
            java.util.logging.Logger.getLogger(patientHistory.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(patientHistory.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(patientHistory.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(patientHistory.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new patientHistory().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField PI;
    private javax.swing.JButton SEA;
    private javax.swing.JTable TAB;
    private javax.swing.JButton jButton1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    // End of variables declaration//GEN-END:variables
}
