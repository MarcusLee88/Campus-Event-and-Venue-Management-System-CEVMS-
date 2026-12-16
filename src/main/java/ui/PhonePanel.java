package ui;

/** Edit the layout in NetBeans Design. Keep application logic outside generated blocks. */
public class PhonePanel extends javax.swing.JPanel {
    public PhonePanel() {
        initComponents();
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;
        phoneNumberLabel = new javax.swing.JLabel();
        phoneNumber = new javax.swing.JTextField(25);
        setLayout(new java.awt.GridBagLayout());
        phoneNumberLabel.setText("Phone number");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(8, 0, 0, 0), 0, 0);
        add(phoneNumberLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(8, 0, 0, 0), 0, 0);
        add(phoneNumber, gridBagConstraints);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JLabel phoneNumberLabel;
    public javax.swing.JTextField phoneNumber;
    // End of variables declaration//GEN-END:variables
}
