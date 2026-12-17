package participant;

/** Edit the layout in NetBeans Design. Keep application logic outside generated blocks. */
public class FindEventsPage extends javax.swing.JPanel {
    ParticipantDashboard dashboard;

    public FindEventsPage() {
        initComponents();
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;
        heading = new javax.swing.JLabel();
        filters = new javax.swing.JPanel();
        dateLabel = new javax.swing.JLabel();
        date = new javax.swing.JTextField();
        categoryLabel = new javax.swing.JLabel();
        category = new javax.swing.JTextField();
        available = new javax.swing.JCheckBox();
        search = new javax.swing.JButton();
        records1Card = new javax.swing.JPanel();
        records1Scroll = new javax.swing.JScrollPane();
        records1 = new javax.swing.JTable();
        records1.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        records1.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][] {}, new String[] {"ID", "title", "category", "start", "deadline", "capacity", "fee", "venue"}) {
            @Override public boolean isCellEditable(int row, int column) {
                return false;
            }
        });
        registerButton = new javax.swing.JButton();
        note1 = new javax.swing.JLabel();
        records2Card = new javax.swing.JPanel();
        records2Scroll = new javax.swing.JScrollPane();
        records2 = new javax.swing.JTable();
        records2.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        records2.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][] {}, new String[] {"ID", "name"}) {
            @Override public boolean isCellEditable(int row, int column) {
                return false;
            }
        });
        space = new javax.swing.JPanel();
        setLayout(new java.awt.GridBagLayout());
        heading.setText("Find Events");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(heading, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(16, 0, 0, 0), 0, 0);
        add(filters, gridBagConstraints);
        filters.setLayout(new java.awt.GridBagLayout());
        dateLabel.setText("Date (YYYY-MM-DD)");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 0.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        filters.add(dateLabel, gridBagConstraints);
        date.setPreferredSize(new java.awt.Dimension(170, 42));
        gridBagConstraints = new java.awt.GridBagConstraints(1, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 6, 0, 0), 0, 0);
        filters.add(date, gridBagConstraints);
        categoryLabel.setText("Category ID");
        gridBagConstraints = new java.awt.GridBagConstraints(2, 0, 1, 1, 0.0, 0.0, 17, 2, new java.awt.Insets(0, 8, 0, 0), 0, 0);
        filters.add(categoryLabel, gridBagConstraints);
        category.setPreferredSize(new java.awt.Dimension(190, 42));
        gridBagConstraints = new java.awt.GridBagConstraints(3, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 6, 0, 0), 0, 0);
        filters.add(category, gridBagConstraints);
        available.setText("Available places only");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 3, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(8, 0, 0, 0), 0, 0);
        filters.add(available, gridBagConstraints);
        search.setText("Search");
        search.addActionListener(this::searchActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints(3, 1, 1, 1, 1.0, 0.0, 17, 0, new java.awt.Insets(8, 0, 0, 0), 0, 0);
        filters.add(search, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 2, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(14, 0, 0, 0), 0, 0);
        add(records1Card, gridBagConstraints);
        records1Card.setLayout(new java.awt.GridBagLayout());
        records1Scroll.setPreferredSize(new java.awt.Dimension(920, 145));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        records1Card.add(records1Scroll, gridBagConstraints);
        records1Scroll.setViewportView(records1);
        registerButton.setText("Register");
        registerButton.addActionListener(this::registerButtonActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 3, 1, 1, 1.0, 0.0, 17, 0, new java.awt.Insets(12, 0, 0, 0), 0, 0);
        add(registerButton, gridBagConstraints);
        note1.setText("Categories");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 4, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(16, 0, 0, 0), 0, 0);
        add(note1, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 5, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(14, 0, 0, 0), 0, 0);
        add(records2Card, gridBagConstraints);
        records2Card.setLayout(new java.awt.GridBagLayout());
        records2Scroll.setPreferredSize(new java.awt.Dimension(920, 145));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        records2Card.add(records2Scroll, gridBagConstraints);
        records2Scroll.setViewportView(records2);
        space.setPreferredSize(new java.awt.Dimension(1, 1));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 6, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(space, gridBagConstraints);
        space.setLayout(new java.awt.GridBagLayout());
    }// </editor-fold>//GEN-END:initComponents

    private void searchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchActionPerformed
        dashboard.search(this);
    }//GEN-LAST:event_searchActionPerformed

    private void registerButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_registerButtonActionPerformed
        try {
            dashboard.register();
            dashboard.refreshPage();
        } catch (Exception e) {
            dashboard.error(e);
        }
    }//GEN-LAST:event_registerButtonActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JLabel heading;
    public javax.swing.JPanel filters;
    public javax.swing.JLabel dateLabel;
    public javax.swing.JTextField date;
    public javax.swing.JLabel categoryLabel;
    public javax.swing.JTextField category;
    public javax.swing.JCheckBox available;
    public javax.swing.JButton search;
    public javax.swing.JPanel records1Card;
    public javax.swing.JScrollPane records1Scroll;
    public javax.swing.JTable records1;
    public javax.swing.JButton registerButton;
    public javax.swing.JLabel note1;
    public javax.swing.JPanel records2Card;
    public javax.swing.JScrollPane records2Scroll;
    public javax.swing.JTable records2;
    public javax.swing.JPanel space;
    // End of variables declaration//GEN-END:variables
}
