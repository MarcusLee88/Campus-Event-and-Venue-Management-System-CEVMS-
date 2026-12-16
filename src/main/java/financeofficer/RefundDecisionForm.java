package financeofficer;

import ui.Theme;

/** Edit the layout in NetBeans Design. Keep application logic outside generated blocks. */
public class RefundDecisionForm extends javax.swing.JPanel {
    public RefundDecisionForm() {
        initComponents();
        decisionApproveReject.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"approve","reject"}));
        decisionApproveReject.setFont(Theme.font(14,false));
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;
        refundIdLabel = new javax.swing.JLabel();
        refundId = Theme.field();
        decisionApproveRejectLabel = new javax.swing.JLabel();
        decisionApproveReject = new javax.swing.JComboBox<String>();
        reasonLabel = new javax.swing.JLabel();
        reason = Theme.field();
        setLayout(new java.awt.GridBagLayout());
        refundIdLabel.setText("Refund ID");
        refundIdLabel.setFont(Theme.font(14, true));
        refundIdLabel.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(refundIdLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(refundId, gridBagConstraints);
        decisionApproveRejectLabel.setText("Decision (approve/reject)");
        decisionApproveRejectLabel.setFont(Theme.font(14, true));
        decisionApproveRejectLabel.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 2, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(14, 0, 0, 0), 0, 0);
        add(decisionApproveRejectLabel, gridBagConstraints);
        decisionApproveReject.setPreferredSize(new java.awt.Dimension(330, 44));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 3, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(decisionApproveReject, gridBagConstraints);
        reasonLabel.setText("Reason");
        reasonLabel.setFont(Theme.font(14, true));
        reasonLabel.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 4, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(14, 0, 0, 0), 0, 0);
        add(reasonLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 5, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(reason, gridBagConstraints);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JLabel refundIdLabel;
    public javax.swing.JTextField refundId;
    public javax.swing.JLabel decisionApproveRejectLabel;
    public javax.swing.JComboBox<String> decisionApproveReject;
    public javax.swing.JLabel reasonLabel;
    public javax.swing.JTextField reason;
    // End of variables declaration//GEN-END:variables
}
