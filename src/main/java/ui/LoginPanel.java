package ui;

import ui.Theme;

/** Edit the layout in NetBeans Design. Keep application logic outside generated blocks. */
public class LoginPanel extends javax.swing.JPanel {
    public LoginPanel() {
        initComponents();
    }

    public javax.swing.JTextField email() { return email; }
    public javax.swing.JPasswordField password() { return password; }
    public javax.swing.JButton signIn() { return signIn; }
    public javax.swing.JButton createAccount() { return createAccount; }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;
        brand = new javax.swing.JLabel();
        subtitle = new javax.swing.JLabel();
        emailLabel = new javax.swing.JLabel();
        email = Theme.field();
        passwordLabel = new javax.swing.JLabel();
        password = Theme.passwordField();
        signIn = Theme.button("Sign in");
        createAccount = Theme.linkButton("Create Participant Account");
        setLayout(new java.awt.GridBagLayout());
        brand.setText("APU  /  CEVMS");
        brand.setFont(Theme.font(30, true));
        brand.setForeground(new java.awt.Color(0x112040));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 0.0, 10, 0, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(brand, gridBagConstraints);
        subtitle.setText("Campus Event and Venue Management System");
        subtitle.setFont(Theme.font(15, false));
        subtitle.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 1.0, 0.0, 10, 0, new java.awt.Insets(8, 0, 0, 0), 0, 0);
        add(subtitle, gridBagConstraints);
        emailLabel.setText("Email");
        emailLabel.setFont(Theme.font(14, true));
        emailLabel.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 2, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(28, 0, 0, 0), 0, 0);
        add(emailLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 3, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(7, 0, 0, 0), 0, 0);
        add(email, gridBagConstraints);
        passwordLabel.setText("Password");
        passwordLabel.setFont(Theme.font(14, true));
        passwordLabel.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 4, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(18, 0, 0, 0), 0, 0);
        add(passwordLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 5, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(7, 0, 0, 0), 0, 0);
        add(password, gridBagConstraints);
        signIn.setText("Sign in");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 6, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(27, 0, 0, 0), 0, 0);
        add(signIn, gridBagConstraints);
        createAccount.setText("Create Participant Account");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 7, 1, 1, 1.0, 0.0, 10, 0, new java.awt.Insets(14, 0, 0, 0), 0, 0);
        add(createAccount, gridBagConstraints);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JLabel brand;
    public javax.swing.JLabel subtitle;
    public javax.swing.JLabel emailLabel;
    public javax.swing.JTextField email;
    public javax.swing.JLabel passwordLabel;
    public javax.swing.JPasswordField password;
    public javax.swing.JButton signIn;
    public javax.swing.JButton createAccount;
    // End of variables declaration//GEN-END:variables
}
