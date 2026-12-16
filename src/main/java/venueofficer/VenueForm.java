package venueofficer;

import ui.Theme;

/** Edit the layout in NetBeans Design. Keep application logic outside generated blocks. */
public class VenueForm extends javax.swing.JPanel {
    public VenueForm() {
        initComponents();
        activeTrueFalse.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"true","false"}));
        activeTrueFalse.setFont(Theme.font(14,false));
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;
        nameLabel = new javax.swing.JLabel();
        name = Theme.field();
        capacityLabel = new javax.swing.JLabel();
        capacity = Theme.field();
        locationLabel = new javax.swing.JLabel();
        location = Theme.field();
        facilitiesLabel = new javax.swing.JLabel();
        facilities = Theme.field();
        activeTrueFalseLabel = new javax.swing.JLabel();
        activeTrueFalse = new javax.swing.JComboBox<String>();
        setLayout(new java.awt.GridBagLayout());
        nameLabel.setText("Name");
        nameLabel.setFont(Theme.font(14, true));
        nameLabel.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(nameLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(name, gridBagConstraints);
        capacityLabel.setText("Capacity");
        capacityLabel.setFont(Theme.font(14, true));
        capacityLabel.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 2, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(14, 0, 0, 0), 0, 0);
        add(capacityLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 3, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(capacity, gridBagConstraints);
        locationLabel.setText("Location");
        locationLabel.setFont(Theme.font(14, true));
        locationLabel.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 4, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(14, 0, 0, 0), 0, 0);
        add(locationLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 5, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(location, gridBagConstraints);
        facilitiesLabel.setText("Facilities");
        facilitiesLabel.setFont(Theme.font(14, true));
        facilitiesLabel.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 6, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(14, 0, 0, 0), 0, 0);
        add(facilitiesLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 7, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(facilities, gridBagConstraints);
        activeTrueFalseLabel.setText("Active (true/false)");
        activeTrueFalseLabel.setFont(Theme.font(14, true));
        activeTrueFalseLabel.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 8, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(14, 0, 0, 0), 0, 0);
        add(activeTrueFalseLabel, gridBagConstraints);
        activeTrueFalse.setPreferredSize(new java.awt.Dimension(330, 44));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 9, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(activeTrueFalse, gridBagConstraints);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JLabel nameLabel;
    public javax.swing.JTextField name;
    public javax.swing.JLabel capacityLabel;
    public javax.swing.JTextField capacity;
    public javax.swing.JLabel locationLabel;
    public javax.swing.JTextField location;
    public javax.swing.JLabel facilitiesLabel;
    public javax.swing.JTextField facilities;
    public javax.swing.JLabel activeTrueFalseLabel;
    public javax.swing.JComboBox<String> activeTrueFalse;
    // End of variables declaration//GEN-END:variables
}
