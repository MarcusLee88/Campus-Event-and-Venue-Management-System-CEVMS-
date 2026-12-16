package eventmanager;

/** Edit the layout in NetBeans Design. Keep application logic outside generated blocks. */
public class CapacityAndRefundPolicyForm extends javax.swing.JPanel {
    public CapacityAndRefundPolicyForm() {
        initComponents();
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;
        nameLabel = new javax.swing.JLabel();
        name = new javax.swing.JTextField(25);
        maximumCapacityLabel = new javax.swing.JLabel();
        maximumCapacity = new javax.swing.JTextField(25);
        refundHoursBeforeEventLabel = new javax.swing.JLabel();
        refundHoursBeforeEvent = new javax.swing.JTextField(25);
        setLayout(new java.awt.GridBagLayout());
        nameLabel.setText("Name");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(nameLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(name, gridBagConstraints);
        maximumCapacityLabel.setText("Maximum capacity");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 2, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(14, 0, 0, 0), 0, 0);
        add(maximumCapacityLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 3, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(maximumCapacity, gridBagConstraints);
        refundHoursBeforeEventLabel.setText("Refund hours before event");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 4, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(14, 0, 0, 0), 0, 0);
        add(refundHoursBeforeEventLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 5, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(refundHoursBeforeEvent, gridBagConstraints);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JLabel nameLabel;
    public javax.swing.JTextField name;
    public javax.swing.JLabel maximumCapacityLabel;
    public javax.swing.JTextField maximumCapacity;
    public javax.swing.JLabel refundHoursBeforeEventLabel;
    public javax.swing.JTextField refundHoursBeforeEvent;
    // End of variables declaration//GEN-END:variables
}
