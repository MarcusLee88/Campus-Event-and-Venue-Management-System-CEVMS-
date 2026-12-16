package eventmanager;

import ui.Theme;

/** Edit the layout in NetBeans Design. Keep application logic outside generated blocks. */
public class ManageAccountPanel extends javax.swing.JPanel {
    public ManageAccountPanel() {
        initComponents();
        roles.setModel(new javax.swing.DefaultComboBoxModel<>(shared.Role.values()));
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;
        accountIdLabel = new javax.swing.JLabel();
        accountId = new javax.swing.JLabel();
        nameLabel = new javax.swing.JLabel();
        name = Theme.field();
        emailLabel = new javax.swing.JLabel();
        email = Theme.field();
        rolesLabel = new javax.swing.JLabel();
        roles = new javax.swing.JComboBox<shared.Role>();
        roleIdLabel = new javax.swing.JLabel();
        roleId = Theme.field();
        activeLabel = new javax.swing.JLabel();
        active = new javax.swing.JCheckBox();
        resetLabel = new javax.swing.JLabel();
        reset = Theme.secondaryButton("Reset Password");
        setLayout(new java.awt.GridBagLayout());
        accountIdLabel.setText("Account ID");
        accountIdLabel.setFont(Theme.font(14, true));
        accountIdLabel.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 0.0, 0.0, 17, 2, new java.awt.Insets(8, 0, 0, 0), 0, 0);
        add(accountIdLabel, gridBagConstraints);
        accountId.setText("US01");
        accountId.setFont(Theme.font(14, true));
        accountId.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(1, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(8, 8, 0, 0), 0, 0);
        add(accountId, gridBagConstraints);
        nameLabel.setText("Name");
        nameLabel.setFont(Theme.font(14, true));
        nameLabel.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 0.0, 0.0, 17, 2, new java.awt.Insets(8, 0, 0, 0), 0, 0);
        add(nameLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(1, 1, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(8, 8, 0, 0), 0, 0);
        add(name, gridBagConstraints);
        emailLabel.setText("Email");
        emailLabel.setFont(Theme.font(14, true));
        emailLabel.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 2, 1, 1, 0.0, 0.0, 17, 2, new java.awt.Insets(8, 0, 0, 0), 0, 0);
        add(emailLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(1, 2, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(8, 8, 0, 0), 0, 0);
        add(email, gridBagConstraints);
        rolesLabel.setText("Role");
        rolesLabel.setFont(Theme.font(14, true));
        rolesLabel.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 3, 1, 1, 0.0, 0.0, 17, 2, new java.awt.Insets(8, 0, 0, 0), 0, 0);
        add(rolesLabel, gridBagConstraints);
        roles.setPreferredSize(new java.awt.Dimension(330, 44));
        gridBagConstraints = new java.awt.GridBagConstraints(1, 3, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(8, 8, 0, 0), 0, 0);
        add(roles, gridBagConstraints);
        roleIdLabel.setText("Role ID (leave blank to generate)");
        roleIdLabel.setFont(Theme.font(14, true));
        roleIdLabel.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 4, 1, 1, 0.0, 0.0, 17, 2, new java.awt.Insets(8, 0, 0, 0), 0, 0);
        add(roleIdLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(1, 4, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(8, 8, 0, 0), 0, 0);
        add(roleId, gridBagConstraints);
        activeLabel.setText("Status");
        activeLabel.setFont(Theme.font(14, true));
        activeLabel.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 5, 1, 1, 0.0, 0.0, 17, 2, new java.awt.Insets(8, 0, 0, 0), 0, 0);
        add(activeLabel, gridBagConstraints);
        active.setText("Account active");
        active.setOpaque(false);
        gridBagConstraints = new java.awt.GridBagConstraints(1, 5, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(8, 8, 0, 0), 0, 0);
        add(active, gridBagConstraints);
        resetLabel.setText("Password");
        resetLabel.setFont(Theme.font(14, true));
        resetLabel.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 6, 1, 1, 0.0, 0.0, 17, 2, new java.awt.Insets(8, 0, 0, 0), 0, 0);
        add(resetLabel, gridBagConstraints);
        reset.setText("Reset Password");
        gridBagConstraints = new java.awt.GridBagConstraints(1, 6, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(8, 8, 0, 0), 0, 0);
        add(reset, gridBagConstraints);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JLabel accountIdLabel;
    public javax.swing.JLabel accountId;
    public javax.swing.JLabel nameLabel;
    public javax.swing.JTextField name;
    public javax.swing.JLabel emailLabel;
    public javax.swing.JTextField email;
    public javax.swing.JLabel rolesLabel;
    public javax.swing.JComboBox<shared.Role> roles;
    public javax.swing.JLabel roleIdLabel;
    public javax.swing.JTextField roleId;
    public javax.swing.JLabel activeLabel;
    public javax.swing.JCheckBox active;
    public javax.swing.JLabel resetLabel;
    public javax.swing.JButton reset;
    // End of variables declaration//GEN-END:variables
}
