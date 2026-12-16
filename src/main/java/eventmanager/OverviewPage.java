package eventmanager;

/** Edit the layout in NetBeans Design. Keep application logic outside generated blocks. */
public class OverviewPage extends javax.swing.JPanel {
    public OverviewPage() {
        initComponents();
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;
        heading = new javax.swing.JLabel();
        stats = new javax.swing.JPanel();
        card0 = new javax.swing.JPanel();
        caption0 = new javax.swing.JLabel();
        number0 = new javax.swing.JLabel();
        detail0 = new javax.swing.JLabel();
        card1 = new javax.swing.JPanel();
        caption1 = new javax.swing.JLabel();
        number1 = new javax.swing.JLabel();
        detail1 = new javax.swing.JLabel();
        card2 = new javax.swing.JPanel();
        caption2 = new javax.swing.JLabel();
        number2 = new javax.swing.JLabel();
        detail2 = new javax.swing.JLabel();
        card3 = new javax.swing.JPanel();
        caption3 = new javax.swing.JLabel();
        number3 = new javax.swing.JLabel();
        detail3 = new javax.swing.JLabel();
        note1 = new javax.swing.JLabel();
        records1Card = new javax.swing.JPanel();
        records1Scroll = new javax.swing.JScrollPane();
        records1 = new javax.swing.JTable();
        records1.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        records1.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][] {}, new String[] {"ID", "title", "start", "status", "capacity", "fee", "venue"}) {
            @Override public boolean isCellEditable(int row, int column) {
                return false;
            }
        });
        space = new javax.swing.JPanel();
        setLayout(new java.awt.GridBagLayout());
        heading.setText("Overview");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(heading, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(16, 0, 0, 0), 0, 0);
        add(stats, gridBagConstraints);
        stats.setLayout(new java.awt.GridBagLayout());
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        stats.add(card0, gridBagConstraints);
        card0.setLayout(new java.awt.GridBagLayout());
        caption0.setText("TOTAL EVENTS");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        card0.add(caption0, gridBagConstraints);
        number0.setText("0");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(8, 0, 0, 0), 0, 0);
        card0.add(number0, gridBagConstraints);
        detail0.setText("All proposals");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 2, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(5, 0, 0, 0), 0, 0);
        card0.add(detail0, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(1, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 12, 0, 0), 0, 0);
        stats.add(card1, gridBagConstraints);
        card1.setLayout(new java.awt.GridBagLayout());
        caption1.setText("AWAITING REVIEW");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        card1.add(caption1, gridBagConstraints);
        number1.setText("0");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(8, 0, 0, 0), 0, 0);
        card1.add(number1, gridBagConstraints);
        detail1.setText("Submitted events");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 2, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(5, 0, 0, 0), 0, 0);
        card1.add(detail1, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(2, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 12, 0, 0), 0, 0);
        stats.add(card2, gridBagConstraints);
        card2.setLayout(new java.awt.GridBagLayout());
        caption2.setText("OPEN EVENTS");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        card2.add(caption2, gridBagConstraints);
        number2.setText("0");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(8, 0, 0, 0), 0, 0);
        card2.add(number2, gridBagConstraints);
        detail2.setText("Taking registrations");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 2, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(5, 0, 0, 0), 0, 0);
        card2.add(detail2, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(3, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 12, 0, 0), 0, 0);
        stats.add(card3, gridBagConstraints);
        card3.setLayout(new java.awt.GridBagLayout());
        caption3.setText("ATTENDANCE");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        card3.add(caption3, gridBagConstraints);
        number3.setText("0");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 1, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(8, 0, 0, 0), 0, 0);
        card3.add(number3, gridBagConstraints);
        detail3.setText("Marked present");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 2, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(5, 0, 0, 0), 0, 0);
        card3.add(detail3, gridBagConstraints);
        note1.setText("Welcome, ");
        gridBagConstraints = new java.awt.GridBagConstraints(0, 2, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(16, 0, 0, 0), 0, 0);
        add(note1, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints(0, 3, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(14, 0, 0, 0), 0, 0);
        add(records1Card, gridBagConstraints);
        records1Card.setLayout(new java.awt.GridBagLayout());
        records1Scroll.setPreferredSize(new java.awt.Dimension(920, 145));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 0, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        records1Card.add(records1Scroll, gridBagConstraints);
        records1Scroll.setViewportView(records1);
        space.setPreferredSize(new java.awt.Dimension(1, 1));
        gridBagConstraints = new java.awt.GridBagConstraints(0, 4, 1, 1, 1.0, 1.0, 17, 1, new java.awt.Insets(0, 0, 0, 0), 0, 0);
        add(space, gridBagConstraints);
        space.setLayout(new java.awt.GridBagLayout());
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JLabel heading;
    public javax.swing.JPanel stats;
    public javax.swing.JPanel card0;
    public javax.swing.JLabel caption0;
    public javax.swing.JLabel number0;
    public javax.swing.JLabel detail0;
    public javax.swing.JPanel card1;
    public javax.swing.JLabel caption1;
    public javax.swing.JLabel number1;
    public javax.swing.JLabel detail1;
    public javax.swing.JPanel card2;
    public javax.swing.JLabel caption2;
    public javax.swing.JLabel number2;
    public javax.swing.JLabel detail2;
    public javax.swing.JPanel card3;
    public javax.swing.JLabel caption3;
    public javax.swing.JLabel number3;
    public javax.swing.JLabel detail3;
    public javax.swing.JLabel note1;
    public javax.swing.JPanel records1Card;
    public javax.swing.JScrollPane records1Scroll;
    public javax.swing.JTable records1;
    public javax.swing.JPanel space;
    // End of variables declaration//GEN-END:variables
}
