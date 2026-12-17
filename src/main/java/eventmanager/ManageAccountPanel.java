package eventmanager;

/** Edit the layout in NetBeans Design. Keep application logic outside generated blocks. */
public class ManageAccountPanel extends javax.swing.JPanel {
    EventManagerDashboard dashboard;
    shared.Record user;
    String originalRole;
    String originalId;

    public ManageAccountPanel() {
        initComponents();
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;
        accountIdLabel = new javax.swing.JLabel();
        accountId = new javax.swing.JLabel();
        nameLabel = new javax.swing.JLabel();
        name = new javax.swing.JTextField(25);
        emailLabel = new javax.swing.JLabel();
        email = new javax.swing.JTextField(25);
        rolesLabel = new javax.swing.JLabel();
        roles = new javax.swing.JComboBox<String>();
        roles.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"Event Manager", "Event Organiser", "Participant", "Venue Officer", "Finance Officer"}));
        roles.addActionListener(this::rolesActionPerformed);
        roleIdLabel = new javax.swing.JLabel();
        roleId = new javax.swing.JTextField(25);
        activeLabel = new javax.swing.JLabel();
        active = new javax.swing.JCheckBox();
        resetLabel = new javax.swing.JLabel();
        reset = new javax.swing.JButton();
        setLayout(new java.awt.GridBagLayout());
        accountIdLabel.setText("Account ID");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 0.0, 0.0, 17, 2, new java.awt.Insets(8, 0, 0, 0), 0, 0);
        add(accountIdLabel, gridBagConstraints);
        accountId.setText("US01");
        gridBagConstraints = new java.awt.GridBagConstraints(1, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(8, 8, 0, 0), 0, 0);
        add(accountId, gridBagConstraints);
        nameLabel.setText("Name");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 0.0, 0.0, 17, 2, new java.awt.Insets(8, 0, 0, 0), 0, 0);
        add(nameLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(1, 1, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(8, 8, 0, 0), 0, 0);
        add(name, gridBagConstraints);
        emailLabel.setText("Email");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 2, 1, 1, 0.0, 0.0, 17, 2, new java.awt.Insets(8, 0, 0, 0), 0, 0);
        add(emailLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(1, 2, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(8, 8, 0, 0), 0, 0);
        add(email, gridBagConstraints);
        rolesLabel.setText("Role");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 3, 1, 1, 0.0, 0.0, 17, 2, new java.awt.Insets(8, 0, 0, 0), 0, 0);
        add(rolesLabel, gridBagConstraints);
        roles.setPreferredSize(new java.awt.Dimension(330, 44));
        gridBagConstraints = new java.awt.GridBagConstraints(1, 3, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(8, 8, 0, 0), 0, 0);
        add(roles, gridBagConstraints);
        roleIdLabel.setText("Role ID (leave blank to generate)");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 4, 1, 1, 0.0, 0.0, 17, 2, new java.awt.Insets(8, 0, 0, 0), 0, 0);
        add(roleIdLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(1, 4, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(8, 8, 0, 0), 0, 0);
        add(roleId, gridBagConstraints);
        activeLabel.setText("Status");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 5, 1, 1, 0.0, 0.0, 17, 2, new java.awt.Insets(8, 0, 0, 0), 0, 0);
        add(activeLabel, gridBagConstraints);
        active.setText("Account active");
        gridBagConstraints = new java.awt.GridBagConstraints(1, 5, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(8, 8, 0, 0), 0, 0);
        add(active, gridBagConstraints);
        resetLabel.setText("Password");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 6, 1, 1, 0.0, 0.0, 17, 2, new java.awt.Insets(8, 0, 0, 0), 0, 0);
        add(resetLabel, gridBagConstraints);
        reset.setText("Reset Password");
        reset.addActionListener(this::resetActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints(1, 6, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(8, 8, 0, 0), 0, 0);
        add(reset, gridBagConstraints);
    }// </editor-fold>//GEN-END:initComponents

    private void rolesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rolesActionPerformed
        if (originalRole == null) return;
        if (originalRole.equals(roles.getSelectedItem())) {
            roleId.setText(originalId);
        } else {
            roleId.setText("");
        }
    }//GEN-LAST:event_rolesActionPerformed

    private void resetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_resetActionPerformed
        dashboard.resetPassword(javax.swing.SwingUtilities.getWindowAncestor(this), user);
    }//GEN-LAST:event_resetActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JLabel accountIdLabel;
    public javax.swing.JLabel accountId;
    public javax.swing.JLabel nameLabel;
    public javax.swing.JTextField name;
    public javax.swing.JLabel emailLabel;
    public javax.swing.JTextField email;
    public javax.swing.JLabel rolesLabel;
    public javax.swing.JComboBox<String> roles;
    public javax.swing.JLabel roleIdLabel;
    public javax.swing.JTextField roleId;
    public javax.swing.JLabel activeLabel;
    public javax.swing.JCheckBox active;
    public javax.swing.JLabel resetLabel;
    public javax.swing.JButton reset;
    // End of variables declaration//GEN-END:variables
}
