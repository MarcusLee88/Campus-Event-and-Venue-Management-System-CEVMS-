package venueofficer;

import ui.Theme;

/** Edit the layout in NetBeans Design. Keep application logic outside generated blocks. */
public class Sidebar extends javax.swing.JPanel {
    public Sidebar() {
        initComponents();
        setBackground(Theme.NAVY);
        setBorder(javax.swing.BorderFactory.createEmptyBorder(16,10,16,10));
    }

    public javax.swing.JButton[] buttons() {
        return new javax.swing.JButton[]{overviewButton, venuesButton, bookingRequestsButton, scheduleButton, utilisationButton, profileButton};
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;
        overviewButton = Theme.navButton("Overview");
        venuesButton = Theme.navButton("Venues");
        bookingRequestsButton = Theme.navButton("Booking Requests");
        scheduleButton = Theme.navButton("Schedule");
        utilisationButton = Theme.navButton("Utilisation");
        profileButton = Theme.navButton("Profile");
        setLayout(new java.awt.GridBagLayout());
        overviewButton.setText("Overview");
        overviewButton.setPreferredSize(new java.awt.Dimension(220, 48));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(overviewButton, gridBagConstraints);
        venuesButton.setText("Venues");
        venuesButton.setPreferredSize(new java.awt.Dimension(220, 48));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(5, 0, 0, 0), 0, 0);
        add(venuesButton, gridBagConstraints);
        bookingRequestsButton.setText("Booking Requests");
        bookingRequestsButton.setPreferredSize(new java.awt.Dimension(220, 48));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 2, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(5, 0, 0, 0), 0, 0);
        add(bookingRequestsButton, gridBagConstraints);
        scheduleButton.setText("Schedule");
        scheduleButton.setPreferredSize(new java.awt.Dimension(220, 48));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 3, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(5, 0, 0, 0), 0, 0);
        add(scheduleButton, gridBagConstraints);
        utilisationButton.setText("Utilisation");
        utilisationButton.setPreferredSize(new java.awt.Dimension(220, 48));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 4, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(5, 0, 0, 0), 0, 0);
        add(utilisationButton, gridBagConstraints);
        profileButton.setText("Profile");
        profileButton.setPreferredSize(new java.awt.Dimension(220, 48));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 5, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(5, 0, 0, 0), 0, 0);
        add(profileButton, gridBagConstraints);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton overviewButton;
    public javax.swing.JButton venuesButton;
    public javax.swing.JButton bookingRequestsButton;
    public javax.swing.JButton scheduleButton;
    public javax.swing.JButton utilisationButton;
    public javax.swing.JButton profileButton;
    // End of variables declaration//GEN-END:variables
}
