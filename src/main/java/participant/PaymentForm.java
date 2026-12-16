package participant;

import ui.Theme;

/** Edit the layout in NetBeans Design. Keep application logic outside generated blocks. */
public class PaymentForm extends javax.swing.JPanel {
    public PaymentForm() {
        initComponents();
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;
        registrationIdLabel = new javax.swing.JLabel();
        registrationId = Theme.field();
        amountLabel = new javax.swing.JLabel();
        amount = Theme.field();
        referenceLabel = new javax.swing.JLabel();
        reference = Theme.field();
        setLayout(new java.awt.GridBagLayout());
        registrationIdLabel.setText("Registration ID");
        registrationIdLabel.setFont(Theme.font(14, true));
        registrationIdLabel.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(registrationIdLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(registrationId, gridBagConstraints);
        amountLabel.setText("Amount");
        amountLabel.setFont(Theme.font(14, true));
        amountLabel.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 2, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(14, 0, 0, 0), 0, 0);
        add(amountLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 3, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(amount, gridBagConstraints);
        referenceLabel.setText("Reference");
        referenceLabel.setFont(Theme.font(14, true));
        referenceLabel.setForeground(new java.awt.Color(0x1d2b42));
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
