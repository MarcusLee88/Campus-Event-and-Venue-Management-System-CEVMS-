package venueofficer;

/** Edit the layout in NetBeans Design. Keep application logic outside generated blocks. */
public class VenueForm extends javax.swing.JPanel {
    public VenueForm() {
        initComponents();
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;
        nameLabel = new javax.swing.JLabel();
        name = new javax.swing.JTextField(25);
        capacityLabel = new javax.swing.JLabel();
        capacity = new javax.swing.JTextField(25);
        locationLabel = new javax.swing.JLabel();
        location = new javax.swing.JTextField(25);
        facilitiesLabel = new javax.swing.JLabel();
        facilities = new javax.swing.JTextField(25);
        activeTrueFalseLabel = new javax.swing.JLabel();
        activeTrueFalse = new javax.swing.JComboBox<String>();
        activeTrueFalse.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"true", "false"}));
        setLayout(new java.awt.GridBagLayout());
        nameLabel.setText("Name");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(nameLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(name, gridBagConstraints);
        capacityLabel.setText("Capacity");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 2, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(14, 0, 0, 0), 0, 0);
        add(capacityLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 3, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(capacity, gridBagConstraints);
        locationLabel.setText("Location");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 4, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(14, 0, 0, 0), 0, 0);
        add(locationLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 5, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(location, gridBagConstraints);
        facilitiesLabel.setText("Facilities");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 6, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(14, 0, 0, 0), 0, 0);
        add(facilitiesLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 7, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(facilities, gridBagConstraints);
        activeTrueFalseLabel.setText("Active (true/false)");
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
