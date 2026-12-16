package eventmanager;

import ui.Theme;

/** Edit the layout in NetBeans Design. Keep application logic outside generated blocks. */
public class ReviewProposalForm extends javax.swing.JPanel {
    public ReviewProposalForm() {
        initComponents();
        decisionApproveReject.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"approve","reject"}));
        decisionApproveReject.setFont(Theme.font(14,false));
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;
        eventIdLabel = new javax.swing.JLabel();
        eventId = Theme.field();
        decisionApproveRejectLabel = new javax.swing.JLabel();
        decisionApproveReject = new javax.swing.JComboBox<String>();
        remarksLabel = new javax.swing.JLabel();
        remarks = Theme.field();
        setLayout(new java.awt.GridBagLayout());
        eventIdLabel.setText("Event ID");
        eventIdLabel.setFont(Theme.font(14, true));
        eventIdLabel.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(eventIdLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(eventId, gridBagConstraints);
        decisionApproveRejectLabel.setText("Decision (approve/reject)");
        decisionApproveRejectLabel.setFont(Theme.font(14, true));
        decisionApproveRejectLabel.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 2, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(14, 0, 0, 0), 0, 0);
        add(decisionApproveRejectLabel, gridBagConstraints);
        decisionApproveReject.setPreferredSize(new java.awt.Dimension(330, 44));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 3, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(decisionApproveReject, gridBagConstraints);
        remarksLabel.setText("Remarks");
        remarksLabel.setFont(Theme.font(14, true));
        remarksLabel.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 4, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(14, 0, 0, 0), 0, 0);
        add(remarksLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 5, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(remarks, gridBagConstraints);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JLabel eventIdLabel;
    public javax.swing.JTextField eventId;
    public javax.swing.JLabel decisionApproveRejectLabel;
    public javax.swing.JComboBox<String> decisionApproveReject;
    public javax.swing.JLabel remarksLabel;
    public javax.swing.JTextField remarks;
    // End of variables declaration//GEN-END:variables
}
