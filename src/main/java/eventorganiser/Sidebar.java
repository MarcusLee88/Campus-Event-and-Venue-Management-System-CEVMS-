package eventorganiser;

import ui.Theme;

/** Edit the layout in NetBeans Design. Keep application logic outside generated blocks. */
public class Sidebar extends javax.swing.JPanel {
    public Sidebar() {
        initComponents();
        setBackground(Theme.NAVY);
        setBorder(javax.swing.BorderFactory.createEmptyBorder(16,10,16,10));
    }

    public javax.swing.JButton[] buttons() {
        return new javax.swing.JButton[]{overviewButton, myEventsButton, venueRequestsButton, registrationsButton, updatesFeedbackButton, profileButton};
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;
        overviewButton = Theme.navButton("Overview");
        myEventsButton = Theme.navButton("My Events");
        venueRequestsButton = Theme.navButton("Venue Requests");
        registrationsButton = Theme.navButton("Registrations");
        updatesFeedbackButton = Theme.navButton("Updates & Feedback");
        profileButton = Theme.navButton("Profile");
        setLayout(new java.awt.GridBagLayout());
        overviewButton.setText("Overview");
        overviewButton.setPreferredSize(new java.awt.Dimension(220, 48));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(overviewButton, gridBagConstraints);
        myEventsButton.setText("My Events");
        myEventsButton.setPreferredSize(new java.awt.Dimension(220, 48));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(5, 0, 0, 0), 0, 0);
        add(myEventsButton, gridBagConstraints);
        venueRequestsButton.setText("Venue Requests");
        venueRequestsButton.setPreferredSize(new java.awt.Dimension(220, 48));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 2, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(5, 0, 0, 0), 0, 0);
        add(venueRequestsButton, gridBagConstraints);
        registrationsButton.setText("Registrations");
        registrationsButton.setPreferredSize(new java.awt.Dimension(220, 48));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 3, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(5, 0, 0, 0), 0, 0);
        add(registrationsButton, gridBagConstraints);
        updatesFeedbackButton.setText("Updates & Feedback");
        updatesFeedbackButton.setPreferredSize(new java.awt.Dimension(220, 48));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 4, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(5, 0, 0, 0), 0, 0);
        add(updatesFeedbackButton, gridBagConstraints);
        profileButton.setText("Profile");
        profileButton.setPreferredSize(new java.awt.Dimension(220, 48));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 5, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(5, 0, 0, 0), 0, 0);
        add(profileButton, gridBagConstraints);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton overviewButton;
    public javax.swing.JButton myEventsButton;
    public javax.swing.JButton venueRequestsButton;
    public javax.swing.JButton registrationsButton;
    public javax.swing.JButton updatesFeedbackButton;
    public javax.swing.JButton profileButton;
    // End of variables declaration//GEN-END:variables
}
