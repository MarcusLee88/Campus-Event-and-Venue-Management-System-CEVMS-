package ui;

import ui.Theme;

/** Edit the layout in NetBeans Design. Keep application logic outside generated blocks. */
public class SummaryPanel extends javax.swing.JPanel {
    public SummaryPanel() {
        initComponents();
        detail.setLineWrap(true);
        detail.setWrapStyleWord(true);
        detail.setEditable(false);
        detail.setOpaque(false);
        setAlignmentX(LEFT_ALIGNMENT);
        setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE,104));
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;
        card = Theme.card();
        heading = new javax.swing.JLabel();
        detail = new javax.swing.JTextArea();
        setLayout(new java.awt.GridBagLayout());
        card.setOpaque(false);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(card, gridBagConstraints);
        card.setLayout(new java.awt.GridBagLayout());
        heading.setText("Summary");
        heading.setFont(Theme.font(14, true));
        heading.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        card.add(heading, gridBagConstraints);
        detail.setText("Details");
        detail.setFont(Theme.font(13, false));
        detail.setForeground(new java.awt.Color(0x64738b));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(7, 0, 0, 0), 0, 0);
        card.add(detail, gridBagConstraints);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JPanel card;
    public javax.swing.JLabel heading;
    public javax.swing.JTextArea detail;
    // End of variables declaration//GEN-END:variables
}
