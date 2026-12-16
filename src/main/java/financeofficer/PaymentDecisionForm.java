package financeofficer;

/** Edit the layout in NetBeans Design. Keep application logic outside generated blocks. */
public class PaymentDecisionForm extends javax.swing.JPanel {
    public PaymentDecisionForm() {
        initComponents();
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;
        paymentIdLabel = new javax.swing.JLabel();
        paymentId = new javax.swing.JTextField(25);
        decisionApproveRejectLabel = new javax.swing.JLabel();
        decisionApproveReject = new javax.swing.JComboBox<String>();
        decisionApproveReject.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"approve", "reject"}));
        reasonLabel = new javax.swing.JLabel();
        reason = new javax.swing.JTextField(25);
        setLayout(new java.awt.GridBagLayout());
        paymentIdLabel.setText("Payment ID");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(paymentIdLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(paymentId, gridBagConstraints);
        decisionApproveRejectLabel.setText("Decision (approve/reject)");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 2, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(14, 0, 0, 0), 0, 0);
        add(decisionApproveRejectLabel, gridBagConstraints);
        decisionApproveReject.setPreferredSize(new java.awt.Dimension(330, 44));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 3, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(decisionApproveReject, gridBagConstraints);
        reasonLabel.setText("Reason");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 4, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(14, 0, 0, 0), 0, 0);
        add(reasonLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 5, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(reason, gridBagConstraints);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JLabel paymentIdLabel;
    public javax.swing.JTextField paymentId;
    public javax.swing.JLabel decisionApproveRejectLabel;
    public javax.swing.JComboBox<String> decisionApproveReject;
    public javax.swing.JLabel reasonLabel;
    public javax.swing.JTextField reason;
    // End of variables declaration//GEN-END:variables
}
