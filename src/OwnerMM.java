
import java.awt.Color;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.BorderFactory;
import javax.swing.JOptionPane;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.labels.StandardPieSectionLabelGenerator;
import org.jfree.chart.plot.PiePlot;
import org.jfree.data.general.DefaultPieDataset;

public class OwnerMM extends javax.swing.JFrame {
    
    private int userId;
    private String userNameStr;
    private String displayNameStr;

    /**
     * Creates new form OwnerMM
     */
    public OwnerMM() {
        initComponents();
        setLocationRelativeTo(null);
        setTitle("Owner Dashboard");
        
        // After initComponents(), initialize custom chart
//        showClientStatisticsChart();
    }
    
    
//    private void showClientStatisticsChart() {
//        DefaultPieDataset dataset = new DefaultPieDataset();
//        int activeCount = 0, inactiveCount = 0, total = 0;
//
//        Connection con = null;
//        PreparedStatement pst = null;
//        ResultSet rs = null;
//
//        try {
//            con = DbConnection.getConnection();
//
//            // Active Clients
//            pst = con.prepareStatement("SELECT COUNT(*) FROM users WHERE user_type='client' AND status='Active'");
//            rs = pst.executeQuery();
//            if (rs.next()) activeCount = rs.getInt(1);
//            rs.close();
//            pst.close();
//
//            // Inactive Clients
//            pst = con.prepareStatement("SELECT COUNT(*) FROM users WHERE user_type='client' AND status='Inactive'");
//            rs = pst.executeQuery();
//            if (rs.next()) inactiveCount = rs.getInt(1);
//            rs.close();
//            pst.close();
//
//            // Total Clients
//            total = activeCount + inactiveCount;
//
//            dataset.setValue("Active Clients", activeCount);
//            dataset.setValue("Inactive Clients", inactiveCount);
//            dataset.setValue("Total Clients", total);
//
//        } catch (SQLException e) {
//            JOptionPane.showMessageDialog(this, "DB Error: " + e.getMessage());
//            dataset.setValue("Error", 1);
//        } finally {
//            try {
//                if (rs != null) rs.close();
//                if (pst != null) pst.close();
//                if (con != null) con.close();
//            } catch (SQLException ignored) {}
//        }
//
//        // Create Pie Chart
//        JFreeChart chart = ChartFactory.createPieChart(
//                "Client Distribution", dataset, true, true, false
//        );
//
//        PiePlot plot = (PiePlot) chart.getPlot();
//        plot.setLabelGenerator(new StandardPieSectionLabelGenerator("{0} ({1}) - {2}"));
//
//        // Embed in userPanel
//        ChartPanel chartPanel = new ChartPanel(chart);
//        chartPanel.setPreferredSize(new java.awt.Dimension(300, 300)); // Set fixed size
//        chartPanel.setMouseWheelEnabled(true);
//
//        userPanel.removeAll();
//        userPanel.setLayout(new java.awt.BorderLayout());
//        userPanel.add(chartPanel, java.awt.BorderLayout.CENTER);
//        userPanel.setSize(100, 100); // Fix userPanel size
//        userPanel.validate();
//        userPanel.repaint();
//    }


    
    // Set username and display name on the dashboard
    public void setUserInfo(int userId, String userNameStr, String displayNameStr) {
        userName.setText(userNameStr);
        displayName.setText("Hi! " + displayNameStr);
    }
    
    private void initCustomComponents() {
        // Apply rounded borders to all buttons with radius 10
        styleButton(jButton1, new Color(255, 102, 0)); // Orange buttons
        styleButton(buttonstock, new Color(255, 102, 0)); // Orange buttons
        styleButton(stockStatisticsBtn, new Color(255, 102, 0)); // Orange buttons
        styleButton(clientStatisticsBtn, new Color(255, 102, 0)); // Orange buttons
        styleButton(signOut, new Color(100, 100, 100)); // Gray sign out button
    }

    /**
     * Style a button with rounded corners and radius 10
     */
    private void styleButton(javax.swing.JButton button, Color baseColor) {
        // Create rounded border with radius 10
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(baseColor.darker(), 2, true),
            BorderFactory.createEmptyBorder(10, 20, 10, 20) // Padding for better appearance
        ));
        button.setContentAreaFilled(false);
        button.setOpaque(true);
        button.setBackground(baseColor);
        button.setForeground(Color.WHITE);
        
        // Hover effect - lighter background on hover
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(baseColor.brighter());
            }
            
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(baseColor);
            }
        });
    }


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        buttonstock = new javax.swing.JButton();
        stockStatisticsBtn = new javax.swing.JButton();
        clientStatisticsBtn = new javax.swing.JButton();
        orderDetailsBtn = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        userName = new javax.swing.JLabel();
        signOut = new javax.swing.JButton();
        displayName = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel2.setBackground(new java.awt.Color(255, 102, 0));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 4));

        jButton1.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 102, 0));
        jButton1.setText("Client details");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        buttonstock.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        buttonstock.setForeground(new java.awt.Color(255, 102, 0));
        buttonstock.setText("Stock details");
        buttonstock.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buttonstockActionPerformed(evt);
            }
        });

        stockStatisticsBtn.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        stockStatisticsBtn.setForeground(new java.awt.Color(255, 102, 0));
        stockStatisticsBtn.setText("Stock statistics");
        stockStatisticsBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                stockStatisticsBtnActionPerformed(evt);
            }
        });

        clientStatisticsBtn.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        clientStatisticsBtn.setForeground(new java.awt.Color(255, 102, 0));
        clientStatisticsBtn.setText("Client statistics");
        clientStatisticsBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clientStatisticsBtnActionPerformed(evt);
            }
        });

        orderDetailsBtn.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        orderDetailsBtn.setForeground(new java.awt.Color(255, 102, 0));
        orderDetailsBtn.setText("Order details");
        orderDetailsBtn.setPreferredSize(new java.awt.Dimension(160, 36));
        orderDetailsBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                orderDetailsBtnActionPerformed(evt);
            }
        });

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/upload.png"))); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(83, 83, 83)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(orderDetailsBtn, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(buttonstock, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(stockStatisticsBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 280, Short.MAX_VALUE))
                    .addComponent(clientStatisticsBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel2)
                .addGap(91, 91, 91))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(38, 38, 38)
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(buttonstock, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(orderDetailsBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(stockStatisticsBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(clientStatisticsBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(71, 71, 71)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 241, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(49, Short.MAX_VALUE))
        );

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 48)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Main Menu");

        userName.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        userName.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        userName.setText("admin");
        userName.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);

        signOut.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        signOut.setText("Sign Out");
        signOut.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                signOutActionPerformed(evt);
            }
        });

        displayName.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        displayName.setForeground(new java.awt.Color(255, 255, 255));
        displayName.setText("Hi! Admin");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel3.setText("Owner Dashboard");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(65, 65, 65)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(displayName, javax.swing.GroupLayout.PREFERRED_SIZE, 358, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 204, Short.MAX_VALUE)
                .addComponent(userName, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(119, 119, 119)
                .addComponent(signOut, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(displayName)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 7, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(userName)
                    .addComponent(jLabel3))
                .addGap(24, 24, 24)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(signOut, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        new ClientList().setVisible(true);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void buttonstockActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonstockActionPerformed
        new StockList().setVisible(true);
    }//GEN-LAST:event_buttonstockActionPerformed

    private void stockStatisticsBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_stockStatisticsBtnActionPerformed
       new StockStatistics().setVisible(true);
    }//GEN-LAST:event_stockStatisticsBtnActionPerformed

    private void clientStatisticsBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clientStatisticsBtnActionPerformed
        new ClientStatistics().setVisible(true);
    }//GEN-LAST:event_clientStatisticsBtnActionPerformed

    private void signOutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_signOutActionPerformed
        UserSession.getInstance().clearSession();
        new OwnerMM().setVisible(false);
        new Login_UI().setVisible(true);
        this.dispose(); 
    }//GEN-LAST:event_signOutActionPerformed

    private void orderDetailsBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_orderDetailsBtnActionPerformed
        new OrderDetails().setVisible(true);
    }//GEN-LAST:event_orderDetailsBtnActionPerformed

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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(OwnerMM.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(OwnerMM.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(OwnerMM.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(OwnerMM.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new OwnerMM().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton buttonstock;
    private javax.swing.JButton clientStatisticsBtn;
    private javax.swing.JLabel displayName;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JButton orderDetailsBtn;
    private javax.swing.JButton signOut;
    private javax.swing.JButton stockStatisticsBtn;
    private javax.swing.JLabel userName;
    // End of variables declaration//GEN-END:variables
}
