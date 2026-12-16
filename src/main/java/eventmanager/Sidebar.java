package eventmanager;

import ui.Theme;

/** Edit the layout in NetBeans Design. Keep application logic outside generated blocks. */
public class Sidebar extends javax.swing.JPanel {
    public Sidebar() {
        initComponents();
        setBackground(Theme.NAVY);
        setBorder(javax.swing.BorderFactory.createEmptyBorder(16,10,16,10));
    }

    public javax.swing.JButton[] buttons() {
        return new javax.swing.JButton[]{overviewButton, proposalsButton, accountsButton, categoriesButton, policiesButton, trendsButton, profileButton};
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;
        overviewButton = Theme.navButton("Overview");
        proposalsButton = Theme.navButton("Proposals");
        accountsButton = Theme.navButton("Accounts");
        categoriesButton = Theme.navButton("Categories");
        policiesButton = Theme.navButton("Policies");
        trendsButton = Theme.navButton("Trends");
        profileButton = Theme.navButton("Profile");
        setLayout(new java.awt.GridBagLayout());
        overviewButton.setText("Overview");
        overviewButton.setPreferredSize(new java.awt.Dimension(220, 48));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(overviewButton, gridBagConstraints);
        proposalsButton.setText("Proposals");
        proposalsButton.setPreferredSize(new java.awt.Dimension(220, 48));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(5, 0, 0, 0), 0, 0);
        add(proposalsButton, gridBagConstraints);
        accountsButton.setText("Accounts");
        accountsButton.setPreferredSize(new java.awt.Dimension(220, 48));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 2, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(5, 0, 0, 0), 0, 0);
        add(accountsButton, gridBagConstraints);
        categoriesButton.setText("Categories");
        categoriesButton.setPreferredSize(new java.awt.Dimension(220, 48));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 3, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(5, 0, 0, 0), 0, 0);
        add(categoriesButton, gridBagConstraints);
        policiesButton.setText("Policies");
        policiesButton.setPreferredSize(new java.awt.Dimension(220, 48));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 4, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(5, 0, 0, 0), 0, 0);
        add(policiesButton, gridBagConstraints);
        trendsButton.setText("Trends");
        trendsButton.setPreferredSize(new java.awt.Dimension(220, 48));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 5, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(5, 0, 0, 0), 0, 0);
        add(trendsButton, gridBagConstraints);
        profileButton.setText("Profile");
        profileButton.setPreferredSize(new java.awt.Dimension(220, 48));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 6, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(5, 0, 0, 0), 0, 0);
        add(profileButton, gridBagConstraints);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton overviewButton;
    public javax.swing.JButton proposalsButton;
    public javax.swing.JButton accountsButton;
    public javax.swing.JButton categoriesButton;
    public javax.swing.JButton policiesButton;
    public javax.swing.JButton trendsButton;
    public javax.swing.JButton profileButton;
    // End of variables declaration//GEN-END:variables
}
