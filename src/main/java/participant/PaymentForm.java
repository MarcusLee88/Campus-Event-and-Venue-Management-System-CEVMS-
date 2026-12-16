package participant;

/** Edit the layout in NetBeans Design. Keep application logic outside generated blocks. */
public class PaymentForm extends javax.swing.JPanel {
    public PaymentForm() {
        initComponents();
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;
        registrationIdLabel = new javax.swing.JLabel();
        registrationId = new javax.swing.JTextField(25);
        amountLabel = new javax.swing.JLabel();
        amount = new javax.swing.JTextField(25);
        referenceLabel = new javax.swing.JLabel();
        reference = new javax.swing.JTextField(25);
        setLayout(new java.awt.GridBagLayout());
        registrationIdLabel.setText("Registration ID");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(registrationIdLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(registrationId, gridBagConstraints);
        amountLabel.setText("Amount");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 2, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(14, 0, 0, 0), 0, 0);
        add(amountLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 3, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(amount, gridBagConstraints);
        referenceLabel.setText("Reference");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 4, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(14, 0, 0, 0), 0, 0);
        add(referenceLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 5, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(reference, gridBagConstraints);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JLabel registrationIdLabel;
    public javax.swing.JTextField registrationId;
    public javax.swing.JLabel amountLabel;
    public javax.swing.JTextField amount;
    public javax.swing.JLabel referenceLabel;
    public javax.swing.JTextField reference;
    // End of variables declaration//GEN-END:variables
}
