package app;

/** Edit the layout in NetBeans Design. Keep application logic outside generated blocks. */
public class DashboardPanel extends javax.swing.JPanel {
    app.Main application;

    public DashboardPanel() {
        initComponents();
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;
        header = new javax.swing.JPanel();
        titles = new javax.swing.JPanel();
        title = new javax.swing.JLabel();
        accountLabel = new javax.swing.JLabel();
        logout = new javax.swing.JButton();
        menuScroll = new javax.swing.JScrollPane();
        menuScroll.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        menu = new javax.swing.JPanel();
        content = new javax.swing.JPanel();
        setLayout(new java.awt.GridBagLayout());
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 2, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(header, gridBagConstraints);
        header.setLayout(new java.awt.GridBagLayout());
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        header.add(titles, gridBagConstraints);
        titles.setLayout(new java.awt.GridBagLayout());
        title.setText("APU  /  Campus Event and Venue Management System");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        titles.add(title, gridBagConstraints);
        accountLabel.setText("Account");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        titles.add(accountLabel, gridBagConstraints);
        logout.setText("Sign out");
        logout.addActionListener(this::logoutActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints(1, 0, 1, 1, 0.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        header.add(logout, gridBagConstraints);
        menuScroll.setPreferredSize(new java.awt.Dimension(245, 400));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 0.0, 1.0, 17, 1, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(menuScroll, gridBagConstraints);
        menuScroll.setViewportView(menu);
        gridBagConstraints = new java.awt.GridBagConstraints(1, 1, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(content, gridBagConstraints);
        content.setLayout(new java.awt.BorderLayout());
    }// </editor-fold>//GEN-END:initComponents

    private void logoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_logoutActionPerformed
        application.logout();
    }//GEN-LAST:event_logoutActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JPanel header;
    public javax.swing.JPanel titles;
    public javax.swing.JLabel title;
    public javax.swing.JLabel accountLabel;
    public javax.swing.JButton logout;
    public javax.swing.JScrollPane menuScroll;
    public javax.swing.JPanel menu;
    public javax.swing.JPanel content;
    // End of variables declaration//GEN-END:variables
}
