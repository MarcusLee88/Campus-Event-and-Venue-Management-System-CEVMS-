package eventorganiser;

import ui.Theme;

/** Edit the layout in NetBeans Design. Keep application logic outside generated blocks. */
public class EventForm extends javax.swing.JPanel {
    public EventForm() {
        initComponents();
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;
        titleLabel = new javax.swing.JLabel();
        title = Theme.field();
        descriptionLabel = new javax.swing.JLabel();
        description = Theme.field();
        categoryIdLabel = new javax.swing.JLabel();
        categoryId = Theme.field();
        policyIdLabel = new javax.swing.JLabel();
        policyId = Theme.field();
        startLabel = new javax.swing.JLabel();
        start = Theme.field();
        endLabel = new javax.swing.JLabel();
        end = Theme.field();
        registrationDeadlineLabel = new javax.swing.JLabel();
        registrationDeadline = Theme.field();
        capacityLabel = new javax.swing.JLabel();
        capacity = Theme.field();
        feeMyrLabel = new javax.swing.JLabel();
        feeMyr = Theme.field();
        setLayout(new java.awt.GridBagLayout());
        titleLabel.setText("Title");
        titleLabel.setFont(Theme.font(14, true));
        titleLabel.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(titleLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(title, gridBagConstraints);
        descriptionLabel.setText("Description");
        descriptionLabel.setFont(Theme.font(14, true));
        descriptionLabel.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 2, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(14, 0, 0, 0), 0, 0);
        add(descriptionLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 3, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(description, gridBagConstraints);
        categoryIdLabel.setText("Category ID");
        categoryIdLabel.setFont(Theme.font(14, true));
        categoryIdLabel.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 4, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(14, 0, 0, 0), 0, 0);
        add(categoryIdLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 5, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(categoryId, gridBagConstraints);
        policyIdLabel.setText("Policy ID");
        policyIdLabel.setFont(Theme.font(14, true));
        policyIdLabel.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 6, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(14, 0, 0, 0), 0, 0);
        add(policyIdLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 7, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(policyId, gridBagConstraints);
        startLabel.setText("Start");
        startLabel.setFont(Theme.font(14, true));
        startLabel.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 8, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(14, 0, 0, 0), 0, 0);
        add(startLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 9, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(start, gridBagConstraints);
        endLabel.setText("End");
        endLabel.setFont(Theme.font(14, true));
        endLabel.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 10, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(14, 0, 0, 0), 0, 0);
        add(endLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 11, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(end, gridBagConstraints);
        registrationDeadlineLabel.setText("Registration deadline");
        registrationDeadlineLabel.setFont(Theme.font(14, true));
        registrationDeadlineLabel.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 12, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(14, 0, 0, 0), 0, 0);
        add(registrationDeadlineLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 13, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(registrationDeadline, gridBagConstraints);
        capacityLabel.setText("Capacity");
        capacityLabel.setFont(Theme.font(14, true));
        capacityLabel.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 14, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(14, 0, 0, 0), 0, 0);
        add(capacityLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 15, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(capacity, gridBagConstraints);
        feeMyrLabel.setText("Fee (MYR)");
        feeMyrLabel.setFont(Theme.font(14, true));
        feeMyrLabel.setForeground(new java.awt.Color(0x1d2b42));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 16, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(14, 0, 0, 0), 0, 0);
        add(feeMyrLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 17, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(6, 0, 0, 0), 0, 0);
        add(feeMyr, gridBagConstraints);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JLabel titleLabel;
    public javax.swing.JTextField title;
    public javax.swing.JLabel descriptionLabel;
    public javax.swing.JTextField description;
    public javax.swing.JLabel categoryIdLabel;
    public javax.swing.JTextField categoryId;
    public javax.swing.JLabel policyIdLabel;
    public javax.swing.JTextField policyId;
    public javax.swing.JLabel startLabel;
    public javax.swing.JTextField start;
    public javax.swing.JLabel endLabel;
    public javax.swing.JTextField end;
    public javax.swing.JLabel registrationDeadlineLabel;
    public javax.swing.JTextField registrationDeadline;
    public javax.swing.JLabel capacityLabel;
    public javax.swing.JTextField capacity;
    public javax.swing.JLabel feeMyrLabel;
    public javax.swing.JTextField feeMyr;
    // End of variables declaration//GEN-END:variables
}
