package participant;

/** Edit the layout in NetBeans Design. Keep application logic outside generated blocks. */
public class Sidebar extends javax.swing.JPanel {
    public Sidebar() {
        initComponents();
    }

    public javax.swing.JButton[] buttons() {
        return new javax.swing.JButton[]{overviewButton, findEventsButton, myRegistrationsButton, historyFeedbackButton, profileButton};
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;
        overviewButton = new javax.swing.JButton();
        findEventsButton = new javax.swing.JButton();
        myRegistrationsButton = new javax.swing.JButton();
        historyFeedbackButton = new javax.swing.JButton();
        profileButton = new javax.swing.JButton();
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
