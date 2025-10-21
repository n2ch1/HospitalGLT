
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class hosInfo extends javax.swing.JFrame {

    public hosInfo() {
        initComponents();
        jBtext.setEditable(false);
        jBtext.setFocusable(false);
        jBtext.setCaretColor(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        closeHosInfo = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jBtext = new javax.swing.JTextArea();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setLocation(new java.awt.Point(280, 150));
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        closeHosInfo.setBackground(new java.awt.Color(102, 102, 102));
        closeHosInfo.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        closeHosInfo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Close.png"))); // NOI18N
        closeHosInfo.setText("Close");
        closeHosInfo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                closeHosInfoActionPerformed(evt);
            }
        });
        getContentPane().add(closeHosInfo, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 460, 102, 33));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Untitled design (2).png"))); // NOI18N
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 20, 490, 280));

        jBtext.setBackground(new java.awt.Color(255, 153, 153));
        jBtext.setColumns(20);
        jBtext.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        jBtext.setForeground(new java.awt.Color(153, 255, 255));
        jBtext.setRows(5);
        jBtext.setText("The GLT Hospital plays a vital role in supporting the health and well-being of the community. It provides \naccessible medical care services such as, free check-ups, emergency care, and laboratory test that help \npeople maintain good health. The GLT Hospital also offers health education programs that raises\nawareness about disease prevention and proper hygiene. Over all the GLT Hospital helps build a healthier\nand stronger community. ");
        jBtext.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jBtextMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jBtext);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 310, 740, 120));

        jLabel1.setBackground(new java.awt.Color(0, 51, 255));
        jLabel1.setForeground(new java.awt.Color(153, 153, 255));
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/add new patient background.jpg"))); // NOI18N
        jLabel1.setOpaque(true);
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void closeHosInfoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_closeHosInfoActionPerformed
        setVisible(false);
    }//GEN-LAST:event_closeHosInfoActionPerformed

    private void jBtextMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jBtextMouseClicked
         
    }//GEN-LAST:event_jBtextMouseClicked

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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(hosInfo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(hosInfo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(hosInfo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(hosInfo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new hosInfo().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton closeHosInfo;
    private javax.swing.JTextArea jBtext;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables

}
