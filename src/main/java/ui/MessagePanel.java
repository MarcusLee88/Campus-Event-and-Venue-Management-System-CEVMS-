package ui;

import ui.Theme;

/** Edit the layout in NetBeans Design. Keep application logic outside generated blocks. */
public class MessagePanel extends javax.swing.JPanel {
    public MessagePanel() {
        initComponents();
        setBackground(Theme.PALE);
        setBorder(javax.swing.BorderFactory.createEmptyBorder(22,24,22,24));
        message.setOpaque(false);
        message.setEditable(false);
        message.setLineWrap(true);
        message.setWrapStyleWord(true);
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;
        heading = new javax.swing.JLabel();
        card = Theme.card();
        message = new javax.swing.JTextArea();
        close = Theme.button("OK");
        setLayout(new java.awt.GridBagLayout());
        heading.setText("Message");
        heading.setFont(Theme.font(20, true));
        heading.setForeground(new java.awt.Color(0x112040));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(heading, gridBagConstraints);
        card.setOpaque(false);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(16, 0, 0, 0), 0, 0);
        add(card, gridBagConstraints);
        card.setLayout(new java.awt.GridBagLayout());
        message.setText("Details");
        message.setFont(Theme.font(14, false));
        message.setForeground(new java.awt.Color(0x1d2b42));
        message.setPreferredSize(new java.awt.Dimension(390, 55));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        card.add(message, gridBagConstraints);
        close.setText("OK");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 2, 1, 1, 1.0, 0.0, 13, 0, new java.awt.Insets(16, 0, 0, 0), 0, 0);
        add(close, gridBagConstraints);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JLabel heading;
    public javax.swing.JPanel card;
    public javax.swing.JTextArea message;
    public javax.swing.JButton close;
    // End of variables declaration//GEN-END:variables
}
