package eventorganiser;

import ui.Theme;

/** Edit the layout in NetBeans Design. Keep application logic outside generated blocks. */
public class RequestVenueForm extends javax.swing.JPanel {
    public RequestVenueForm() {
        initComponents();
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;
        eventIdLabel = new javax.swing.JLabel();
        eventId = Theme.field();
        venueIdLabel = new javax.swing.JLabel();
        venueId = Theme.field();
        setLayout(new java.awt.GridBagLayout());
        eventIdLabel.setText("Event ID");
        eventIdLabel.setFont(Theme.font(14, true));
        eventIdLabel.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(eventIdLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(eventId, gridBagConstraints);
        venueIdLabel.setText("Venue ID");
        venueIdLabel.setFont(Theme.font(14, true));
        venueIdLabel.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 2, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(14, 0, 0, 0), 0, 0);
        add(venueIdLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 3, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(venueId, gridBagConstraints);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JLabel eventIdLabel;
    public javax.swing.JTextField eventId;
    public javax.swing.JLabel venueIdLabel;
    public javax.swing.JTextField venueId;
    // End of variables declaration//GEN-END:variables
}
