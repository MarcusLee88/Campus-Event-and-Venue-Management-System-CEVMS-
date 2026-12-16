package app;

import ui.Theme;

/** Edit the layout in NetBeans Design. Keep application logic outside generated blocks. */
public class DashboardPanel extends javax.swing.JPanel {
    public DashboardPanel() {
        initComponents();
        header.setBorder(javax.swing.BorderFactory.createEmptyBorder(15,24,15,24));
        menu.setBorder(javax.swing.BorderFactory.createEmptyBorder(16,10,16,10));
        menu.setLayout(new java.awt.GridLayout(0,1,0,5));
        menuScroll.setBorder(null);
        menuScroll.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        content.setLayout(new java.awt.BorderLayout());
        content.setPreferredSize(null);
        content.setBorder(javax.swing.BorderFactory.createEmptyBorder(20,24,20,24));
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;
        header = new javax.swing.JPanel();
        titles = new javax.swing.JPanel();
        title = new javax.swing.JLabel();
        accountLabel = new javax.swing.JLabel();
        logout = Theme.secondaryButton("Sign out");
        menuScroll = new javax.swing.JScrollPane();
        menu = new javax.swing.JPanel();
        content = new javax.swing.JPanel();
        setLayout(new java.awt.GridBagLayout());
        header.setBackground(new java.awt.Color(0x112040));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 2, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(header, gridBagConstraints);
        header.setLayout(new java.awt.GridBagLayout());
        titles.setOpaque(false);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        header.add(titles, gridBagConstraints);
        titles.setLayout(new java.awt.GridBagLayout());
        title.setText("APU  /  Campus Event and Venue Management System");
        title.setFont(Theme.font(20, true));
        title.setForeground(new java.awt.Color(0xffffff));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        titles.add(title, gridBagConstraints);
        accountLabel.setText("Account");
        accountLabel.setFont(Theme.font(14, false));
        accountLabel.setForeground(new java.awt.Color(0xdee7f4));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        titles.add(accountLabel, gridBagConstraints);
        logout.setText("Sign out");
        gridBagConstraints = new java.awt.GridBagConstraints(1, 0, 1, 1, 0.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        header.add(logout, gridBagConstraints);
        menuScroll.setPreferredSize(new java.awt.Dimension(245, 400));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 0.0, 1.0, 17, 1, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(menuScroll, gridBagConstraints);
        menu.setBackground(new java.awt.Color(0x112040));
        menuScroll.setViewportView(menu);
        content.setBackground(new java.awt.Color(0xf5f7fb));
        content.setPreferredSize(new java.awt.Dimension(820, 540));
        gridBagConstraints = new java.awt.GridBagConstraints(1, 1, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(content, gridBagConstraints);
        content.setLayout(new java.awt.GridBagLayout());
    }// </editor-fold>//GEN-END:initComponents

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
