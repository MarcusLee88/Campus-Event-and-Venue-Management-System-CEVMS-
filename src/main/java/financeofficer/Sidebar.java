package financeofficer;

import ui.Theme;

/** Edit the layout in NetBeans Design. Keep application logic outside generated blocks. */
public class Sidebar extends javax.swing.JPanel {
    public Sidebar() {
        initComponents();
        setBackground(Theme.NAVY);
        setBorder(javax.swing.BorderFactory.createEmptyBorder(16,10,16,10));
    }

    public javax.swing.JButton[] buttons() {
        return new javax.swing.JButton[]{overviewButton, paymentsButton, refundsButton, balancesButton, eventFeesButton, profileButton};
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;
        overviewButton = Theme.navButton("Overview");
        paymentsButton = Theme.navButton("Payments");
        refundsButton = Theme.navButton("Refunds");
        balancesButton = Theme.navButton("Balances");
        eventFeesButton = Theme.navButton("Event Fees");
        profileButton = Theme.navButton("Profile");
        setLayout(new java.awt.GridBagLayout());
        overviewButton.setText("Overview");
        overviewButton.setPreferredSize(new java.awt.Dimension(220, 48));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(overviewButton, gridBagConstraints);
        paymentsButton.setText("Payments");
        paymentsButton.setPreferredSize(new java.awt.Dimension(220, 48));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(5, 0, 0, 0), 0, 0);
        add(paymentsButton, gridBagConstraints);
        refundsButton.setText("Refunds");
        refundsButton.setPreferredSize(new java.awt.Dimension(220, 48));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 2, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(5, 0, 0, 0), 0, 0);
        add(refundsButton, gridBagConstraints);
        balancesButton.setText("Balances");
        balancesButton.setPreferredSize(new java.awt.Dimension(220, 48));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 3, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(5, 0, 0, 0), 0, 0);
        add(balancesButton, gridBagConstraints);
        eventFeesButton.setText("Event Fees");
        eventFeesButton.setPreferredSize(new java.awt.Dimension(220, 48));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 4, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(5, 0, 0, 0), 0, 0);
        add(eventFeesButton, gridBagConstraints);
        profileButton.setText("Profile");
        profileButton.setPreferredSize(new java.awt.Dimension(220, 48));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 5, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(5, 0, 0, 0), 0, 0);
        add(profileButton, gridBagConstraints);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton overviewButton;
    public javax.swing.JButton paymentsButton;
    public javax.swing.JButton refundsButton;
    public javax.swing.JButton balancesButton;
    public javax.swing.JButton eventFeesButton;
    public javax.swing.JButton profileButton;
    // End of variables declaration//GEN-END:variables
}
