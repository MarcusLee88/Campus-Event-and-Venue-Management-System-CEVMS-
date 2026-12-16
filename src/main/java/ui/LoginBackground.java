package ui;

/** Edit the layout in NetBeans Design. Keep application logic outside generated blocks. */
public class LoginBackground extends javax.swing.JPanel {
    public LoginBackground() {
        initComponents();
        setBackground(Theme.NAVY);
        card.setBorder(javax.swing.BorderFactory.createEmptyBorder(40,45,45,45));
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;
        card = Theme.card();
        setLayout(new java.awt.GridBagLayout());
        card.setOpaque(false);
        card.setPreferredSize(new java.awt.Dimension(560, 470));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 0.0, 0.0, 10, 0, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(card, gridBagConstraints);
        card.setLayout(new java.awt.GridBagLayout());
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JPanel card;
    // End of variables declaration//GEN-END:variables
}
