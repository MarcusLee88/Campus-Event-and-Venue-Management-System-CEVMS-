package ui;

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
        email = new javax.swing.JTextField(25);
        passwordLabel = new javax.swing.JLabel();
        password = new javax.swing.JPasswordField(25);
        signIn = new javax.swing.JButton();
        createAccount = new javax.swing.JButton();
        setLayout(new java.awt.GridBagLayout());
        brand.setText("APU  /  CEVMS");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 0.0, 10, 0, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(brand, gridBagConstraints);
        subtitle.setText("Campus Event and Venue Management System");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 1.0, 0.0, 10, 0, new java.awt.Insets(8, 0, 0, 0), 0, 0);
        add(subtitle, gridBagConstraints);
        emailLabel.setText("Email");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 2, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(28, 0, 0, 0), 0, 0);
        add(emailLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 3, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(7, 0, 0, 0), 0, 0);
        add(email, gridBagConstraints);
        passwordLabel.setText("Password");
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
