
import java.awt.Color;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

public class home extends javax.swing.JFrame {
    public static boolean appointmentCompleted = false;
    public int i=0;

    public home() {
        initComponents();
        
        JLabel[] labels = {lbAdd, lbDiagInfo, lbHistory, lbHosInfo, lbAppoint, lbLogOut, lbDoc};
        for (JLabel lb : labels) {
            lb.setOpaque(true);
        lb.setBackground(new Color(255, 255, 255, 128));
        lb.setForeground(Color.WHITE);
        }
        
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lbAdd = new javax.swing.JLabel();
        lbAppoint = new javax.swing.JLabel();
        lbDiagInfo = new javax.swing.JLabel();
        lbDoc = new javax.swing.JLabel();
        lbHistory = new javax.swing.JLabel();
        lbHosInfo = new javax.swing.JLabel();
        lbLogOut = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbAdd.setBackground(new java.awt.Color(255, 255, 255));
        lbAdd.setIcon(new javax.swing.ImageIcon(getClass().getResource("/incorporation.png"))); // NOI18N
        lbAdd.setToolTipText("Add New Patient Record");
        lbAdd.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lbAdd.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbAddMouseClicked(evt);
            }
        });
        getContentPane().add(lbAdd, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 60, -1, -1));

        lbAppoint.setBackground(new java.awt.Color(255, 255, 255));
        lbAppoint.setIcon(new javax.swing.ImageIcon(getClass().getResource("/add-event.png"))); // NOI18N
        lbAppoint.setToolTipText("Appointment");
        lbAppoint.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lbAppoint.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbAppointMouseClicked(evt);
            }
        });
        getContentPane().add(lbAppoint, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 150, -1, -1));

        lbDiagInfo.setBackground(new java.awt.Color(255, 255, 255));
        lbDiagInfo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/diagnosis.png"))); // NOI18N
        lbDiagInfo.setToolTipText("Add Diagnosis Information");
        lbDiagInfo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lbDiagInfo.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbDiagInfoMouseClicked(evt);
            }
        });
        getContentPane().add(lbDiagInfo, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 240, -1, -1));

        lbDoc.setBackground(new java.awt.Color(255, 255, 255));
        lbDoc.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medical-doctor (1).png"))); // NOI18N
        lbDoc.setToolTipText("AssignDoctor");
        lbDoc.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lbDoc.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbDocMouseClicked(evt);
            }
        });
        getContentPane().add(lbDoc, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 340, -1, -1));

        lbHistory.setBackground(new java.awt.Color(255, 255, 255));
        lbHistory.setIcon(new javax.swing.ImageIcon(getClass().getResource("/health-report.png"))); // NOI18N
        lbHistory.setToolTipText("Full History of the Patient ");
        lbHistory.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lbHistory.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbHistoryMouseClicked(evt);
            }
        });
        getContentPane().add(lbHistory, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 430, -1, -1));

        lbHosInfo.setBackground(new java.awt.Color(255, 255, 255));
        lbHosInfo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/hospital.png"))); // NOI18N
        lbHosInfo.setToolTipText("Hospital Information");
        lbHosInfo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lbHosInfo.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbHosInfoMouseClicked(evt);
            }
        });
        getContentPane().add(lbHosInfo, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 520, -1, -1));

        lbLogOut.setBackground(new java.awt.Color(255, 255, 255));
        lbLogOut.setIcon(new javax.swing.ImageIcon(getClass().getResource("/log-out.png"))); // NOI18N
        lbLogOut.setToolTipText("Log out");
        lbLogOut.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lbLogOut.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbLogOutMouseClicked(evt);
            }
        });
        getContentPane().add(lbLogOut, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 610, -1, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/2.jpg"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void lbAddMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbAddMouseClicked
        addNewPatientRecord anp = new addNewPatientRecord();
        anp.setVisible(true);
        anp.pack();
        anp.setLocationRelativeTo(null);
        anp.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }//GEN-LAST:event_lbAddMouseClicked

    private void lbDiagInfoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbDiagInfoMouseClicked
       if (!appointmentCompleted) {
           JOptionPane.showMessageDialog(this, 
                   "Please complete the Appointment first before accessing Diagnosis Info.");
           return;
       }
        
        addDiagInfo adi = new addDiagInfo();
        adi.setVisible(true);
        adi.pack();
        adi.setLocationRelativeTo(null);
        adi.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }//GEN-LAST:event_lbDiagInfoMouseClicked

    private void lbHistoryMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbHistoryMouseClicked
       if (!appointmentCompleted) {
           JOptionPane.showMessageDialog(this, 
                   "Please complete the Appointment first before accessing History.");
           return;
       }
        
        patientHistory ph = new patientHistory();
        ph.setVisible(true);
        ph.pack();
        ph.setLocationRelativeTo(null);
        ph.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }//GEN-LAST:event_lbHistoryMouseClicked

    private void lbAppointMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbAppointMouseClicked
        Appoint pu = new Appoint();
        pu.setVisible(true);
        pu.pack();
        pu.setLocation(180, 70);
        pu.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        int confirm = JOptionPane.showConfirmDialog(null, 
                "Mark appointment as completed?",
                "Appointment",
                JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            appointmentCompleted = true;
            JOptionPane.showMessageDialog(null, 
                    "Appointment completed!");
        }
    }//GEN-LAST:event_lbAppointMouseClicked

    private void lbHosInfoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbHosInfoMouseClicked
        hosInfo hi = new hosInfo();
        hi.setVisible(true);
        hi.pack();
        hi.setLocationRelativeTo(null);
        hi.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }//GEN-LAST:event_lbHosInfoMouseClicked

    private void lbLogOutMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbLogOutMouseClicked
        int a = JOptionPane.showConfirmDialog(null, "Do you really want to log out?", "Select", JOptionPane.YES_NO_OPTION);
        if (a == 0) {
            setVisible(false);
            new Login().setVisible(true);
        }
    }//GEN-LAST:event_lbLogOutMouseClicked

    private void lbDocMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbDocMouseClicked
        if (!appointmentCompleted) {
           JOptionPane.showMessageDialog(this, 
                   "Please complete the Appointment first before accessing History.");
           return;
       }
        
        AssignDoc hii = new AssignDoc();
        hii.setVisible(true);
        hii.pack();
        hii.setLocationRelativeTo(null);
        hii.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }//GEN-LAST:event_lbDocMouseClicked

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
            java.util.logging.Logger.getLogger(home.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(home.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(home.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(home.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new home().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel lbAdd;
    private javax.swing.JLabel lbAppoint;
    private javax.swing.JLabel lbDiagInfo;
    private javax.swing.JLabel lbDoc;
    private javax.swing.JLabel lbHistory;
    private javax.swing.JLabel lbHosInfo;
    private javax.swing.JLabel lbLogOut;
    // End of variables declaration//GEN-END:variables
}
