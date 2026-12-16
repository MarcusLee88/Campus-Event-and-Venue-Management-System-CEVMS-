package ui;

import ui.Theme;

/** Edit the layout in NetBeans Design. Keep application logic outside generated blocks. */
public class DialogPanel extends javax.swing.JPanel {
    public DialogPanel() {
        initComponents();
        setBackground(Theme.PALE);
        setBorder(javax.swing.BorderFactory.createEmptyBorder(22,24,22,24));
        body.setPreferredSize(null);
        body.setLayout(new java.awt.BorderLayout());
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;
        heading = new javax.swing.JLabel();
        body = new javax.swing.JPanel();
        buttons = new javax.swing.JPanel();
        cancel = Theme.secondaryButton("Cancel");
        accept = Theme.button("Continue");
        setLayout(new java.awt.GridBagLayout());
        heading.setText("Title");
        heading.setFont(Theme.font(21, true));
        heading.setForeground(new java.awt.Color(0x112040));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(heading, gridBagConstraints);
        body.setOpaque(false);
        body.setPreferredSize(new java.awt.Dimension(470, 100));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(16, 0, 0, 0), 0, 0);
        add(body, gridBagConstraints);
        body.setLayout(new java.awt.GridBagLayout());
        buttons.setOpaque(false);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 2, 1, 1, 1.0, 0.0, 13, 0, new java.awt.Insets(16, 0, 0, 0), 0, 0);
        add(buttons, gridBagConstraints);
        buttons.setLayout(new java.awt.GridBagLayout());
        cancel.setText("Cancel");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 0.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        buttons.add(cancel, gridBagConstraints);
        accept.setText("Continue");
        gridBagConstraints = new java.awt.GridBagConstraints(1, 0, 1, 1, 0.0, 0.0, 17, 2, new java.awt.Insets(0, 10, 0, 0), 0, 0);
        buttons.add(accept, gridBagConstraints);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JLabel heading;
    public javax.swing.JPanel body;
    public javax.swing.JPanel buttons;
    public javax.swing.JButton cancel;
    public javax.swing.JButton accept;
    // End of variables declaration//GEN-END:variables
}
