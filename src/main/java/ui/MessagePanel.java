package ui;

/** Edit the layout in NetBeans Design. Keep application logic outside generated blocks. */
public class MessagePanel extends javax.swing.JPanel {
    public MessagePanel() {
        initComponents();
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;
        heading = new javax.swing.JLabel();
        card = new javax.swing.JPanel();
        message = new javax.swing.JTextArea();
        message.setEditable(false);
        message.setLineWrap(true);
        message.setWrapStyleWord(true);
        close = new javax.swing.JButton();
        setLayout(new java.awt.GridBagLayout());
        heading.setText("Message");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(heading, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(16, 0, 0, 0), 0, 0);
        add(card, gridBagConstraints);
        card.setLayout(new java.awt.GridBagLayout());
        message.setText("Details");
        message.setPreferredSize(new java.awt.Dimension(390, 55));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        card.add(message, gridBagConstraints);
        close.setText("OK");
        close.addActionListener(this::closeActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 2, 1, 1, 1.0, 0.0, 13, 0, new java.awt.Insets(16, 0, 0, 0), 0, 0);
        add(close, gridBagConstraints);
    }// </editor-fold>//GEN-END:initComponents

    private void closeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_closeActionPerformed
        javax.swing.SwingUtilities.getWindowAncestor(this).dispose();
    }//GEN-LAST:event_closeActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JLabel heading;
    public javax.swing.JPanel card;
    public javax.swing.JTextArea message;
    public javax.swing.JButton close;
    // End of variables declaration//GEN-END:variables
}
