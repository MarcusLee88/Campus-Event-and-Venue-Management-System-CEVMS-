package ui;

/** Edit the layout in NetBeans Design. Keep application logic outside generated blocks. */
public class DialogPanel extends javax.swing.JPanel {
    boolean approved;

    public DialogPanel() {
        initComponents();
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;
        heading = new javax.swing.JLabel();
        body = new javax.swing.JPanel();
        buttons = new javax.swing.JPanel();
        cancel = new javax.swing.JButton();
        accept = new javax.swing.JButton();
        setLayout(new java.awt.GridBagLayout());
        heading.setText("Title");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(heading, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(16, 0, 0, 0), 0, 0);
        add(body, gridBagConstraints);
        body.setLayout(new java.awt.BorderLayout());
        gridBagConstraints = new java.awt.GridBagConstraints(0, 2, 1, 1, 1.0, 0.0, 13, 0, new java.awt.Insets(16, 0, 0, 0), 0, 0);
        add(buttons, gridBagConstraints);
        buttons.setLayout(new java.awt.GridBagLayout());
        cancel.setText("Cancel");
        cancel.addActionListener(this::cancelActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 0.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        buttons.add(cancel, gridBagConstraints);
        accept.setText("Continue");
        accept.addActionListener(this::acceptActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints(1, 0, 1, 1, 0.0, 0.0, 17, 2, new java.awt.Insets(0, 10, 0, 0), 0, 0);
        buttons.add(accept, gridBagConstraints);
    }// </editor-fold>//GEN-END:initComponents

    private void acceptActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_acceptActionPerformed
        approved = true;
        javax.swing.SwingUtilities.getWindowAncestor(this).dispose();
    }//GEN-LAST:event_acceptActionPerformed

    private void cancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cancelActionPerformed
        javax.swing.SwingUtilities.getWindowAncestor(this).dispose();
    }//GEN-LAST:event_cancelActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JLabel heading;
    public javax.swing.JPanel body;
    public javax.swing.JPanel buttons;
    public javax.swing.JButton cancel;
    public javax.swing.JButton accept;
    // End of variables declaration//GEN-END:variables
}
