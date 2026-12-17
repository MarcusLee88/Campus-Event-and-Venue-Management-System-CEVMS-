package venueofficer;

/** Edit the layout in NetBeans Design. Keep application logic outside generated blocks. */
public class BookingRequestsPage extends javax.swing.JPanel {
    VenueOfficerDashboard dashboard;

    public BookingRequestsPage() {
        initComponents();
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;
        heading = new javax.swing.JLabel();
        records1Card = new javax.swing.JPanel();
        records1Scroll = new javax.swing.JScrollPane();
        records1 = new javax.swing.JTable();
        records1.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        records1.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][] {}, new String[] {"ID", "event", "venue", "status", "reason"}) {
            @Override public boolean isCellEditable(int row, int column) {
                return false;
            }
        });
        approveRejectRequestButton = new javax.swing.JButton();
        space = new javax.swing.JPanel();
        setLayout(new java.awt.GridBagLayout());
        heading.setText("Booking Requests");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(heading, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(14, 0, 0, 0), 0, 0);
        add(records1Card, gridBagConstraints);
        records1Card.setLayout(new java.awt.GridBagLayout());
        records1Scroll.setPreferredSize(new java.awt.Dimension(920, 145));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        records1Card.add(records1Scroll, gridBagConstraints);
        records1Scroll.setViewportView(records1);
        approveRejectRequestButton.setText("Approve / reject request");
        approveRejectRequestButton.addActionListener(this::approveRejectRequestButtonActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 2, 1, 1, 1.0, 0.0, 17, 0, new java.awt.Insets(12, 0, 0, 0), 0, 0);
        add(approveRejectRequestButton, gridBagConstraints);
        space.setPreferredSize(new java.awt.Dimension(1, 1));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 3, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(space, gridBagConstraints);
        space.setLayout(new java.awt.GridBagLayout());
    }// </editor-fold>//GEN-END:initComponents

    private void approveRejectRequestButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_approveRejectRequestButtonActionPerformed
        try {
            dashboard.approveRejectRequest();
            dashboard.refreshPage();
        } catch (Exception e) {
            dashboard.error(e);
        }
    }//GEN-LAST:event_approveRejectRequestButtonActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JLabel heading;
    public javax.swing.JPanel records1Card;
    public javax.swing.JScrollPane records1Scroll;
    public javax.swing.JTable records1;
    public javax.swing.JButton approveRejectRequestButton;
    public javax.swing.JPanel space;
    // End of variables declaration//GEN-END:variables
}
