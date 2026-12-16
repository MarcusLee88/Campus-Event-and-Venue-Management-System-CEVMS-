package participant;

import ui.Theme;

/** Edit the layout in NetBeans Design. Keep application logic outside generated blocks. */
public class Sidebar extends javax.swing.JPanel {
    public Sidebar() {
        initComponents();
        setBackground(Theme.NAVY);
        setBorder(javax.swing.BorderFactory.createEmptyBorder(16,10,16,10));
    }

    public javax.swing.JButton[] buttons() {
        return new javax.swing.JButton[]{overviewButton, findEventsButton, myRegistrationsButton, historyFeedbackButton, profileButton};
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;
        overviewButton = Theme.navButton("Overview");
        findEventsButton = Theme.navButton("Find Events");
        myRegistrationsButton = Theme.navButton("My Registrations");
        historyFeedbackButton = Theme.navButton("History & Feedback");
        profileButton = Theme.navButton("Profile");
        setLayout(new java.awt.GridBagLayout());
        overviewButton.setText("Overview");
        overviewButton.setPreferredSize(new java.awt.Dimension(220, 48));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(overviewButton, gridBagConstraints);
        findEventsButton.setText("Find Events");
        findEventsButton.setPreferredSize(new java.awt.Dimension(220, 48));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(5, 0, 0, 0), 0, 0);
        add(findEventsButton, gridBagConstraints);
        myRegistrationsButton.setText("My Registrations");
        myRegistrationsButton.setPreferredSize(new java.awt.Dimension(220, 48));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 2, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(5, 0, 0, 0), 0, 0);
        add(myRegistrationsButton, gridBagConstraints);
        historyFeedbackButton.setText("History & Feedback");
        historyFeedbackButton.setPreferredSize(new java.awt.Dimension(220, 48));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 3, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(5, 0, 0, 0), 0, 0);
        add(historyFeedbackButton, gridBagConstraints);
        profileButton.setText("Profile");
        profileButton.setPreferredSize(new java.awt.Dimension(220, 48));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 4, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(5, 0, 0, 0), 0, 0);
        add(profileButton, gridBagConstraints);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton overviewButton;
    public javax.swing.JButton findEventsButton;
    public javax.swing.JButton myRegistrationsButton;
    public javax.swing.JButton historyFeedbackButton;
    public javax.swing.JButton profileButton;
    // End of variables declaration//GEN-END:variables
}
