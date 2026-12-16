package app;

import ui.Theme;

/** Edit the layout in NetBeans Design. Keep application logic outside generated blocks. */
public class MainWindow extends javax.swing.JFrame {
    public MainWindow() {
        initComponents();
        screen.setLayout(new java.awt.BorderLayout());
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;
        screen = new javax.swing.JPanel();
        setDefaultCloseOperation(3);
        setTitle("Campus Event and Venue Management System (CEVMS)");
        getContentPane().setLayout(new java.awt.GridBagLayout());
        screen.setBackground(new java.awt.Color(0x112040));
        screen.setPreferredSize(new java.awt.Dimension(1360, 860));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        getContentPane().add(screen, gridBagConstraints);
        screen.setLayout(new java.awt.GridBagLayout());
        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JPanel screen;
    // End of variables declaration//GEN-END:variables
}
