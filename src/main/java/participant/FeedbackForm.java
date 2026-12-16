package participant;

import ui.Theme;

/** Edit the layout in NetBeans Design. Keep application logic outside generated blocks. */
public class FeedbackForm extends javax.swing.JPanel {
    public FeedbackForm() {
        initComponents();
        rating15.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"1","2","3","4","5"}));
        rating15.setFont(Theme.font(14,false));
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;
        eventIdLabel = new javax.swing.JLabel();
        eventId = Theme.field();
        rating15Label = new javax.swing.JLabel();
        rating15 = new javax.swing.JComboBox<String>();
        commentLabel = new javax.swing.JLabel();
        comment = Theme.field();
        setLayout(new java.awt.GridBagLayout());
        eventIdLabel.setText("Event ID");
        eventIdLabel.setFont(Theme.font(14, true));
        eventIdLabel.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(eventIdLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(eventId, gridBagConstraints);
        rating15Label.setText("Rating (1-5)");
        rating15Label.setFont(Theme.font(14, true));
        rating15Label.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 2, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(14, 0, 0, 0), 0, 0);
        add(rating15Label, gridBagConstraints);
        rating15.setPreferredSize(new java.awt.Dimension(330, 44));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 3, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(rating15, gridBagConstraints);
        commentLabel.setText("Comment");
        commentLabel.setFont(Theme.font(14, true));
        commentLabel.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 4, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(14, 0, 0, 0), 0, 0);
        add(commentLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 5, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(comment, gridBagConstraints);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JLabel eventIdLabel;
    public javax.swing.JTextField eventId;
    public javax.swing.JLabel rating15Label;
    public javax.swing.JComboBox<String> rating15;
    public javax.swing.JLabel commentLabel;
    public javax.swing.JTextField comment;
    // End of variables declaration//GEN-END:variables
}
