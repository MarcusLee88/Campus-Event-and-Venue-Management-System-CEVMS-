package ui;

import shared.Record;
import shared.SharedDataService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import java.awt.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Shared Swing controls. Each role class supplies its own pages and actions. */
public abstract class RoleDashboard {
    protected final SharedDataService service;
    protected final JFrame window;
    private final Runnable refresh;

    protected RoleDashboard(SharedDataService service, JFrame window, Runnable refresh) {
        this.service = service;
        this.window = window;
        this.refresh = refresh;
    }

    public final JComponent show(String section) {
        JPanel page = new JPanel();
        page.setBackground(Theme.PALE);
        page.setLayout(new BoxLayout(page, BoxLayout.Y_AXIS));
        page.setBorder(BorderFactory.createEmptyBorder(4, 4, 28, 4));
        JLabel heading = new JLabel(section);
        heading.setFont(Theme.font(25, true));
        heading.setForeground(Theme.NAVY);
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);
        page.add(heading);
        page.add(Box.createVerticalStrut(16));
        if (section.equals("Overview")) overview(page);
        else render(section, page);
        JScrollPane scroll = new JScrollPane(page);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(18);
        return scroll;
    }

    protected abstract void render(String section, JPanel page);

    protected void overview(JPanel page) {
        note(page, "Welcome, " + service.current().name() + ". Signed in as "
                + service.current().role().label() + ".");
        table(page, service.all("event"), "title", "start", "status", "capacity", "fee", "venue");
    }

    protected JButton button(String label) {
        return Theme.button(label);
    }

    // Read-only cells wrap their text. Wide tables scroll horizontally instead of clipping values.
    protected JTable table(JPanel page, List<Record> rows, String... fields) {
        String[] headers = new String[fields.length + 1];
        headers[0] = "ID";
        System.arraycopy(fields, 0, headers, 1, fields.length);
        DefaultTableModel model = new DefaultTableModel(headers, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        for (Record record : rows) {
            Object[] cells = new Object[headers.length];
            cells[0] = record.id();
            for (int i = 0; i < fields.length; i++) cells[i + 1] = record.get(fields[i]);
            model.addRow(cells);
        }
        JTable table = new JTable(model);
        table.setFont(Theme.font(13, false));
        table.setForeground(Theme.TEXT);
        table.setGridColor(Theme.BORDER);
        table.setSelectionBackground(new Color(228, 236, 249));
        table.setSelectionForeground(Theme.TEXT);
        // Fixed row heights stay matched to their wrapped content.
        table.setAutoCreateRowSorter(false);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        table.setDefaultRenderer(Object.class, new WrappedCell());
        table.getTableHeader().setFont(Theme.font(13, true));
        table.getTableHeader().setBackground(Theme.NAVY);
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setPreferredSize(new Dimension(0, 38));

        FontMetrics metrics = table.getFontMetrics(table.getFont());
        for (int column = 0; column < headers.length; column++) {
            int width = column == 0 ? 280 : Math.max(130, metrics.stringWidth(headers[column]) + 30);
            for (int row = 0; row < model.getRowCount(); row++) {
                String value = String.valueOf(model.getValueAt(row, column));
                width = Math.max(width, Math.min(320, metrics.stringWidth(value) + 24));
            }
            table.getColumnModel().getColumn(column).setPreferredWidth(Math.min(320, width));
        }
        int totalHeight = 38;
        for (int row = 0; row < model.getRowCount(); row++) {
            int height = 34;
            for (int column = 0; column < headers.length; column++) {
                int width = table.getColumnModel().getColumn(column).getPreferredWidth();
                JTextArea measure = new JTextArea(String.valueOf(model.getValueAt(row, column)));
                measure.setFont(table.getFont());
                measure.setLineWrap(true);
                measure.setWrapStyleWord(true);
                measure.setSize(width - 16, Short.MAX_VALUE);
                height = Math.max(height, measure.getPreferredSize().height + 12);
            }
            table.setRowHeight(row, height);
            totalHeight += height;
        }
        JScrollPane frame = new JScrollPane(table);
        frame.setAlignmentX(Component.LEFT_ALIGNMENT);
        frame.setBorder(BorderFactory.createLineBorder(Theme.BORDER));
        int visibleHeight = Math.min(420, Math.max(145, totalHeight));
        frame.setPreferredSize(new Dimension(920, visibleHeight));
        frame.setMaximumSize(new Dimension(Integer.MAX_VALUE, visibleHeight));
        page.add(frame);
        page.add(Box.createVerticalStrut(14));
        return table;
    }

    private static final class WrappedCell extends JTextArea implements TableCellRenderer {
        WrappedCell() {
            setLineWrap(true);
            setWrapStyleWord(true);
            setEditable(false);
            setBorder(BorderFactory.createEmptyBorder(6, 8, 6, 8));
        }

        @Override public Component getTableCellRendererComponent(JTable table, Object value,
                boolean selected, boolean focus, int row, int column) {
            setText(value == null ? "" : value.toString());
            setFont(table.getFont());
            setForeground(Theme.TEXT);
            setBackground(selected ? table.getSelectionBackground()
                    : row % 2 == 0 ? Color.WHITE : Theme.PALE);
            return this;
        }
    }

    protected void note(JPanel page, String text) {
        JTextArea label = new JTextArea(text);
        label.setEditable(false);
        label.setLineWrap(true);
        label.setWrapStyleWord(true);
        label.setOpaque(false);
        label.setFont(Theme.font(14, false));
        label.setForeground(Theme.TEXT);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        int lines = Math.max(1, (text.length() + 59) / 60);
        label.setRows(lines);
        label.setPreferredSize(new Dimension(850, lines * 22 + 8));
        label.setMaximumSize(new Dimension(Integer.MAX_VALUE, lines * 22 + 8));
        page.add(label);
        page.add(Box.createVerticalStrut(8));
    }

    // Every action refreshes the current page after its service saves a change.
    protected void action(JPanel page, String label, Task task) {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        row.setOpaque(false);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 52));
        JButton button = Theme.button(label);
        row.add(button);
        page.add(row);
        page.add(Box.createVerticalStrut(6));
        button.addActionListener(e -> {
            try {
                task.run();
                refresh.run();
            } catch (Exception ex) {
                error(ex);
            }
        });
    }

    @FunctionalInterface protected interface Task { void run() throws Exception; }

    protected void error(Exception e) {
        JOptionPane.showMessageDialog(window, e.getMessage(),
                "Action could not be completed", JOptionPane.ERROR_MESSAGE);
    }

    protected void message(String text) {
        JOptionPane.showMessageDialog(window, text);
    }

    protected String ask(String label) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(Theme.label(label));
        panel.add(Box.createVerticalStrut(7));
        JTextField field = Theme.field();
        panel.add(field);
        if (JOptionPane.showConfirmDialog(window, panel, label,
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE) != JOptionPane.OK_OPTION) {
            return null;
        }
        return field.getText().trim();
    }

    // A scrolling form keeps every label and input visible, even for long event forms.
    protected Map<String, String> form(String title, String... labels) {
        JPanel fieldsPanel = new JPanel();
        fieldsPanel.setLayout(new BoxLayout(fieldsPanel, BoxLayout.Y_AXIS));
        fieldsPanel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        Map<String, JTextField> fields = new LinkedHashMap<>();
        for (String label : labels) {
            fieldsPanel.add(Theme.label(label));
            fieldsPanel.add(Box.createVerticalStrut(6));
            JTextField input = Theme.field();
            fieldsPanel.add(input);
            fieldsPanel.add(Box.createVerticalStrut(14));
            fields.put(label, input);
        }
        JScrollPane scroll = new JScrollPane(fieldsPanel);
        scroll.setBorder(null);
        scroll.setPreferredSize(new Dimension(550, Math.min(510, labels.length * 72 + 20)));
        scroll.getVerticalScrollBar().setUnitIncrement(18);
        if (JOptionPane.showConfirmDialog(window, scroll, title,
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE) != JOptionPane.OK_OPTION) {
            return null;
        }
        Map<String, String> result = new LinkedHashMap<>();
        fields.forEach((key, input) -> result.put(key, input.getText().trim()));
        return result;
    }

    protected boolean decision(String text) {
        if (text.equalsIgnoreCase("approve")) return true;
        if (text.equalsIgnoreCase("reject")) return false;
        throw new IllegalArgumentException("Decision must be approve or reject");
    }

    protected List<Record> filter(List<Record> rows, String field, String value) {
        List<Record> result = new ArrayList<>();
        for (Record row : rows) if (row.get(field).equals(value)) result.add(row);
        return result;
    }

    protected List<Record> mine(List<Record> rows, String field) {
        return filter(rows, field, service.current().id());
    }
}
