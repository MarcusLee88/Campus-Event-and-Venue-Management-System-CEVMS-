package eventmanager;

import ui.Theme;

/** Edit the layout in NetBeans Design. Keep application logic outside generated blocks. */
public class CancelEventForm extends javax.swing.JPanel {
    public CancelEventForm() {
        initComponents();
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;
        eventIdLabel = new javax.swing.JLabel();
        eventId = Theme.field();
        reasonLabel = new javax.swing.JLabel();
        reason = Theme.field();
        setLayout(new java.awt.GridBagLayout());
        eventIdLabel.setText("Event ID");
        eventIdLabel.setFont(Theme.font(14, true));
        eventIdLabel.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(eventIdLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(eventId, gridBagConstraints);
        reasonLabel.setText("Reason");
        reasonLabel.setFont(Theme.font(14, true));
        reasonLabel.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 2, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(14, 0, 0, 0), 0, 0);
        add(reasonLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 3, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(reason, gridBagConstraints);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JLabel eventIdLabel;
    public javax.swing.JTextField eventId;
    public javax.swing.JLabel reasonLabel;
    public javax.swing.JTextField reason;
    // End of variables declaration//GEN-END:variables
}
