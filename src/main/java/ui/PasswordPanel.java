package ui;

/** Edit the layout in NetBeans Design. Keep application logic outside generated blocks. */
public class PasswordPanel extends javax.swing.JPanel {
    public PasswordPanel() {
        initComponents();
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;
        currentPasswordLabel = new javax.swing.JLabel();
        currentPassword = new javax.swing.JPasswordField(25);
        newPasswordLabel = new javax.swing.JLabel();
        newPassword = new javax.swing.JPasswordField(25);
        confirmNewPasswordLabel = new javax.swing.JLabel();
        confirmNewPassword = new javax.swing.JPasswordField(25);
        setLayout(new java.awt.GridBagLayout());
        currentPasswordLabel.setText("Current password");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(8, 0, 0, 0), 0, 0);
        add(currentPasswordLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(8, 0, 0, 0), 0, 0);
        add(currentPassword, gridBagConstraints);
        newPasswordLabel.setText("New password (at least 8 characters)");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 2, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(8, 0, 0, 0), 0, 0);
        add(newPasswordLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 3, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(8, 0, 0, 0), 0, 0);
        add(newPassword, gridBagConstraints);
        confirmNewPasswordLabel.setText("Confirm new password");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 4, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(8, 0, 0, 0), 0, 0);
        add(confirmNewPasswordLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 5, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(8, 0, 0, 0), 0, 0);
        add(confirmNewPassword, gridBagConstraints);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JLabel currentPasswordLabel;
    public javax.swing.JPasswordField currentPassword;
    public javax.swing.JLabel newPasswordLabel;
    public javax.swing.JPasswordField newPassword;
    public javax.swing.JLabel confirmNewPasswordLabel;
    public javax.swing.JPasswordField confirmNewPassword;
    // End of variables declaration//GEN-END:variables
}
