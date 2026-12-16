package eventorganiser;

import ui.Theme;

/** Edit the layout in NetBeans Design. Keep application logic outside generated blocks. */
public class UpdatesFeedbackPage extends javax.swing.JPanel {
    public UpdatesFeedbackPage() {
        initComponents();
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;
        heading = new javax.swing.JLabel();
        note1 = new javax.swing.JLabel();
        records1Card = Theme.card();
        records1Scroll = new javax.swing.JScrollPane();
        records1 = new javax.swing.JTable();
        note2 = new javax.swing.JLabel();
        records2Card = Theme.card();
        records2Scroll = new javax.swing.JScrollPane();
        records2 = new javax.swing.JTable();
        publishUpdateButton = Theme.button("Publish update");
        space = new javax.swing.JPanel();
        setLayout(new java.awt.GridBagLayout());
        heading.setText("Updates & Feedback");
        heading.setFont(Theme.font(25, true));
        heading.setForeground(new java.awt.Color(0x112040));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(heading, gridBagConstraints);
        note1.setText("Updates");
        note1.setFont(Theme.font(14, false));
        note1.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(16, 0, 0, 0), 0, 0);
        add(note1, gridBagConstraints);
        records1Card.setOpaque(false);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 2, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(14, 0, 0, 0), 0, 0);
        add(records1Card, gridBagConstraints);
        records1Card.setLayout(new java.awt.GridBagLayout());
        records1Scroll.setPreferredSize(new java.awt.Dimension(920, 145));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        records1Card.add(records1Scroll, gridBagConstraints);
        records1Scroll.setViewportView(records1);
        note2.setText("Feedback");
        note2.setFont(Theme.font(14, false));
        note2.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 3, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(16, 0, 0, 0), 0, 0);
        add(note2, gridBagConstraints);
        records2Card.setOpaque(false);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 4, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(14, 0, 0, 0), 0, 0);
        add(records2Card, gridBagConstraints);
        records2Card.setLayout(new java.awt.GridBagLayout());
        records2Scroll.setPreferredSize(new java.awt.Dimension(920, 145));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        records2Card.add(records2Scroll, gridBagConstraints);
        records2Scroll.setViewportView(records2);
        publishUpdateButton.setText("Publish update");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 5, 1, 1, 1.0, 0.0, 17, 0, new java.awt.Insets(12, 0, 0, 0), 0, 0);
        add(publishUpdateButton, gridBagConstraints);
        space.setOpaque(false);
        space.setPreferredSize(new java.awt.Dimension(1, 1));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 6, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(space, gridBagConstraints);
        space.setLayout(new java.awt.GridBagLayout());
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JLabel heading;
    public javax.swing.JLabel note1;
    public javax.swing.JPanel records1Card;
    public javax.swing.JScrollPane records1Scroll;
    public javax.swing.JTable records1;
    public javax.swing.JLabel note2;
    public javax.swing.JPanel records2Card;
    public javax.swing.JScrollPane records2Scroll;
    public javax.swing.JTable records2;
    public javax.swing.JButton publishUpdateButton;
    public javax.swing.JPanel space;
    // End of variables declaration//GEN-END:variables
}
