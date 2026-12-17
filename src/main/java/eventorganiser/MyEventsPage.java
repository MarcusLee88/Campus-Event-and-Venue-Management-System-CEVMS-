package eventorganiser;

/** Edit the layout in NetBeans Design. Keep application logic outside generated blocks. */
public class MyEventsPage extends javax.swing.JPanel {
    EventOrganiserDashboard dashboard;

    public MyEventsPage() {
        initComponents();
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;
        heading = new javax.swing.JLabel();
        note1 = new javax.swing.JLabel();
        records1Card = new javax.swing.JPanel();
        records1Scroll = new javax.swing.JScrollPane();
        records1 = new javax.swing.JTable();
        records1.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        records1.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][] {}, new String[] {"ID", "title", "start", "end", "deadline", "status", "capacity", "fee", "venue", "remarks"}) {
            @Override public boolean isCellEditable(int row, int column) {
                return false;
            }
        });
        createProposalButton = new javax.swing.JButton();
        editDraftRejectedButton = new javax.swing.JButton();
        submitProposalButton = new javax.swing.JButton();
        openRegistrationButton = new javax.swing.JButton();
        closeRegistrationButton = new javax.swing.JButton();
        note2 = new javax.swing.JLabel();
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
        note3 = new javax.swing.JLabel();
        records3Card = new javax.swing.JPanel();
        records3Scroll = new javax.swing.JScrollPane();
        records3 = new javax.swing.JTable();
        records3.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        records3.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][] {}, new String[] {"ID", "name", "capacity", "refundHours"}) {
            @Override public boolean isCellEditable(int row, int column) {
                return false;
            }
        });
        space = new javax.swing.JPanel();
        setLayout(new java.awt.GridBagLayout());
        heading.setText("My Events");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(heading, gridBagConstraints);
        note1.setText("Use the Categories and Policies IDs below. Times use local Malaysia time.");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(16, 0, 0, 0), 0, 0);
        add(note1, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 2, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(14, 0, 0, 0), 0, 0);
        add(records1Card, gridBagConstraints);
        records1Card.setLayout(new java.awt.GridBagLayout());
        records1Scroll.setPreferredSize(new java.awt.Dimension(920, 145));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        records1Card.add(records1Scroll, gridBagConstraints);
        records1Scroll.setViewportView(records1);
        createProposalButton.setText("Create proposal");
        createProposalButton.addActionListener(this::createProposalButtonActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 3, 1, 1, 1.0, 0.0, 17, 0, new java.awt.Insets(12, 0, 0, 0), 0, 0);
        add(createProposalButton, gridBagConstraints);
        editDraftRejectedButton.setText("Edit draft / rejected");
        editDraftRejectedButton.addActionListener(this::editDraftRejectedButtonActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 4, 1, 1, 1.0, 0.0, 17, 0, new java.awt.Insets(12, 0, 0, 0), 0, 0);
        add(editDraftRejectedButton, gridBagConstraints);
        submitProposalButton.setText("Submit proposal");
        submitProposalButton.addActionListener(this::submitProposalButtonActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 5, 1, 1, 1.0, 0.0, 17, 0, new java.awt.Insets(12, 0, 0, 0), 0, 0);
        add(submitProposalButton, gridBagConstraints);
        openRegistrationButton.setText("Open registration");
        openRegistrationButton.addActionListener(this::openRegistrationButtonActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 6, 1, 1, 1.0, 0.0, 17, 0, new java.awt.Insets(12, 0, 0, 0), 0, 0);
        add(openRegistrationButton, gridBagConstraints);
        closeRegistrationButton.setText("Close registration");
        closeRegistrationButton.addActionListener(this::closeRegistrationButtonActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 7, 1, 1, 1.0, 0.0, 17, 0, new java.awt.Insets(12, 0, 0, 0), 0, 0);
        add(closeRegistrationButton, gridBagConstraints);
        note2.setText("Categories");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 8, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(16, 0, 0, 0), 0, 0);
        add(note2, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 9, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(14, 0, 0, 0), 0, 0);
        add(records2Card, gridBagConstraints);
        records2Card.setLayout(new java.awt.GridBagLayout());
        records2Scroll.setPreferredSize(new java.awt.Dimension(920, 145));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        records2Card.add(records2Scroll, gridBagConstraints);
        records2Scroll.setViewportView(records2);
        note3.setText("Policies");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 10, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(16, 0, 0, 0), 0, 0);
        add(note3, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 11, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(14, 0, 0, 0), 0, 0);
        add(records3Card, gridBagConstraints);
        records3Card.setLayout(new java.awt.GridBagLayout());
        records3Scroll.setPreferredSize(new java.awt.Dimension(920, 145));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        records3Card.add(records3Scroll, gridBagConstraints);
        records3Scroll.setViewportView(records3);
        space.setPreferredSize(new java.awt.Dimension(1, 1));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 12, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(space, gridBagConstraints);
        space.setLayout(new java.awt.GridBagLayout());
    }// </editor-fold>//GEN-END:initComponents

    private void closeRegistrationButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_closeRegistrationButtonActionPerformed
        try {
            dashboard.closeRegistration();
            dashboard.refreshPage();
        } catch (Exception e) {
            dashboard.error(e);
        }
    }//GEN-LAST:event_closeRegistrationButtonActionPerformed

    private void openRegistrationButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_openRegistrationButtonActionPerformed
        try {
            dashboard.openRegistration();
            dashboard.refreshPage();
        } catch (Exception e) {
            dashboard.error(e);
        }
    }//GEN-LAST:event_openRegistrationButtonActionPerformed

    private void submitProposalButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_submitProposalButtonActionPerformed
        try {
            dashboard.submitProposal();
            dashboard.refreshPage();
        } catch (Exception e) {
            dashboard.error(e);
        }
    }//GEN-LAST:event_submitProposalButtonActionPerformed

    private void editDraftRejectedButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editDraftRejectedButtonActionPerformed
        try {
            dashboard.editDraftRejected();
            dashboard.refreshPage();
        } catch (Exception e) {
            dashboard.error(e);
        }
    }//GEN-LAST:event_editDraftRejectedButtonActionPerformed

    private void createProposalButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_createProposalButtonActionPerformed
        try {
            dashboard.createProposal();
            dashboard.refreshPage();
        } catch (Exception e) {
            dashboard.error(e);
        }
    }//GEN-LAST:event_createProposalButtonActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JLabel heading;
    public javax.swing.JLabel note1;
    public javax.swing.JPanel records1Card;
    public javax.swing.JScrollPane records1Scroll;
    public javax.swing.JTable records1;
    public javax.swing.JButton createProposalButton;
    public javax.swing.JButton editDraftRejectedButton;
    public javax.swing.JButton submitProposalButton;
    public javax.swing.JButton openRegistrationButton;
    public javax.swing.JButton closeRegistrationButton;
    public javax.swing.JLabel note2;
    public javax.swing.JPanel records2Card;
    public javax.swing.JScrollPane records2Scroll;
    public javax.swing.JTable records2;
    public javax.swing.JLabel note3;
    public javax.swing.JPanel records3Card;
    public javax.swing.JScrollPane records3Scroll;
    public javax.swing.JTable records3;
    public javax.swing.JPanel space;
    // End of variables declaration//GEN-END:variables
}
