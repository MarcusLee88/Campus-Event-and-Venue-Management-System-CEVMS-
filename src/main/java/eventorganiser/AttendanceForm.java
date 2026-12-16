package eventorganiser;

import ui.Theme;

/** Edit the layout in NetBeans Design. Keep application logic outside generated blocks. */
public class AttendanceForm extends javax.swing.JPanel {
    public AttendanceForm() {
        initComponents();
        attendedTrueFalse.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"true","false"}));
        attendedTrueFalse.setFont(Theme.font(14,false));
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;
        registrationIdLabel = new javax.swing.JLabel();
        registrationId = Theme.field();
        attendedTrueFalseLabel = new javax.swing.JLabel();
        attendedTrueFalse = new javax.swing.JComboBox<String>();
        setLayout(new java.awt.GridBagLayout());
        registrationIdLabel.setText("Registration ID");
        registrationIdLabel.setFont(Theme.font(14, true));
        registrationIdLabel.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(registrationIdLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(registrationId, gridBagConstraints);
        attendedTrueFalseLabel.setText("Attended (true/false)");
        attendedTrueFalseLabel.setFont(Theme.font(14, true));
        attendedTrueFalseLabel.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 2, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(14, 0, 0, 0), 0, 0);
        add(attendedTrueFalseLabel, gridBagConstraints);
        attendedTrueFalse.setPreferredSize(new java.awt.Dimension(330, 44));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 3, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(attendedTrueFalse, gridBagConstraints);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JLabel registrationIdLabel;
    public javax.swing.JTextField registrationId;
    public javax.swing.JLabel attendedTrueFalseLabel;
    public javax.swing.JComboBox<String> attendedTrueFalse;
    // End of variables declaration//GEN-END:variables
}
