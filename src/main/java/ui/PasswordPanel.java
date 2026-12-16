package ui;

import ui.Theme;

/** Edit the layout in NetBeans Design. Keep application logic outside generated blocks. */
public class PasswordPanel extends javax.swing.JPanel {
    public PasswordPanel() {
        initComponents();
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;
        currentPasswordLabel = new javax.swing.JLabel();
        currentPassword = Theme.passwordField();
        newPasswordLabel = new javax.swing.JLabel();
        newPassword = Theme.passwordField();
        confirmNewPasswordLabel = new javax.swing.JLabel();
        confirmNewPassword = Theme.passwordField();
        setLayout(new java.awt.GridBagLayout());
        currentPasswordLabel.setText("Current password");
        currentPasswordLabel.setFont(Theme.font(14, true));
        currentPasswordLabel.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(8, 0, 0, 0), 0, 0);
        add(currentPasswordLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(8, 0, 0, 0), 0, 0);
        add(currentPassword, gridBagConstraints);
        newPasswordLabel.setText("New password (at least 8 characters)");
        newPasswordLabel.setFont(Theme.font(14, true));
        newPasswordLabel.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 2, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(8, 0, 0, 0), 0, 0);
        add(newPasswordLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 3, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(8, 0, 0, 0), 0, 0);
        add(newPassword, gridBagConstraints);
        confirmNewPasswordLabel.setText("Confirm new password");
        confirmNewPasswordLabel.setFont(Theme.font(14, true));
        confirmNewPasswordLabel.setForeground(new java.awt.Color(0x1d2b42));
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
