package ui;

import login.AuthenticationService;
import shared.Record;
import shared.SharedDataService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.DefaultTableCellRenderer;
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
        JPanel page;
        if (section.equals("Profile")) page = profile();
        else page = render(section);
        page.setBackground(Theme.PALE);
        page.setBorder(BorderFactory.createEmptyBorder(4,4,28,4));
        JScrollPane scroll = new JScrollPane(page);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(18);
        return scroll;
    }

    protected abstract JPanel render(String section);

    // The form supplies the four editable cards. Only their numbers change on refresh.
    protected void stats(JLabel... numbers) {
        int[] counts = summaryCounts();
        for (int i = 0; i < numbers.length; i++) numbers[i].setText(String.valueOf(counts[i]));
    }

    protected abstract int[] summaryCounts();

    protected int count(String type,String field,String value) {
        int total=0;
        for(Record row:service.all(type)) if(row.get(field).equals(value)) total++;
        return total;
    }

    // Read-only cells wrap their text. Wide tables scroll horizontally instead of clipping values.
    protected JTable table(JTable table, List<Record> rows, String... fields) {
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
        table.setModel(model);
        table.setFont(Theme.font(13, false));
        table.setBackground(Color.WHITE);
        table.setFillsViewportHeight(true);
        table.setForeground(Theme.TEXT);
        table.setGridColor(Theme.BORDER);
        table.setSelectionBackground(new Color(228, 236, 249));
        table.setSelectionForeground(Theme.TEXT);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0,1));
        // Fixed row heights stay matched to their wrapped content.
        table.setAutoCreateRowSorter(false);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        table.setDefaultRenderer(Object.class, new WrappedCell());
        table.getTableHeader().setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override public Component getTableCellRendererComponent(JTable owner,Object value,
                    boolean selected,boolean focus,int row,int column) {
                JLabel label=(JLabel)super.getTableCellRendererComponent(owner,value,selected,focus,row,column);
                label.setOpaque(true); label.setBackground(Theme.NAVY_LIGHT); label.setForeground(Color.WHITE);
                label.setFont(Theme.font(12,true));
                label.setBorder(BorderFactory.createEmptyBorder(0,10,0,10));
                return label;
            }
        });

        FontMetrics metrics = table.getFontMetrics(table.getFont());
        for (int column = 0; column < headers.length; column++) {
            int width = column == 0 ? 280 : Math.max(130, metrics.stringWidth(headers[column]) + 30);
            for (int row = 0; row < model.getRowCount(); row++) {
                String value = String.valueOf(model.getValueAt(row, column));
                width = Math.max(width, Math.min(320, metrics.stringWidth(value) + 24));
            }
            table.getColumnModel().getColumn(column).setPreferredWidth(Math.min(320, width));
        }
        table.getTableHeader().setPreferredSize(
                new Dimension(table.getColumnModel().getTotalColumnWidth(),38));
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
        JScrollPane frame = (JScrollPane) SwingUtilities.getAncestorOfClass(JScrollPane.class, table);
        frame.getViewport().setBackground(Color.WHITE);
        frame.setAlignmentX(Component.LEFT_ALIGNMENT);
        frame.setBorder(null);
        int visibleHeight = Math.min(420, Math.max(145, totalHeight));
        frame.setPreferredSize(new Dimension(920, visibleHeight));
        frame.setMaximumSize(new Dimension(Integer.MAX_VALUE, visibleHeight));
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
            Color ink=Theme.TEXT;
            String field=table.getColumnName(column).toLowerCase();
            if(field.equals("status") || field.equals("payment") || field.equals("active")) {
                String state=getText().toLowerCase();
                if(state.equals("approved")||state.equals("verified")||state.equals("paid")
                        ||state.equals("open")||state.equals("true")) ink=Theme.SUCCESS;
                if(state.equals("rejected")||state.equals("cancelled")||state.equals("false")) ink=Theme.RED;
                if(state.equals("pending")||state.equals("submitted")) ink=Theme.WARNING;
            }
            setForeground(selected ? Theme.TEXT : ink);
            setBackground(selected ? table.getSelectionBackground()
                    : row % 2 == 0 ? Color.WHITE : Theme.PALE);
            return this;
        }
    }

    /** Card used by the manager, venue, and finance summary pages. */
    protected void summary(JPanel page,String title,String detail) {
        SummaryPanel summary = new SummaryPanel();
        summary.heading.setText(title);
        summary.detail.setText(detail);
        page.add(summary);
        page.add(Box.createVerticalStrut(10));
    }

    public abstract JPanel sidebar();

    // Keep navigation independent of captions edited in Design.
    private String selectedSection = "Overview";

    public String selectedSection() {
        return selectedSection;
    }

    protected void connectMenu(JButton[] buttons) {
        String[] sections = service.current().sections();
        for (int i = 0; i < buttons.length; i++) {
            JButton button = buttons[i];
            String item = sections[i];
            button.setSelected(item.equals(selectedSection));
            button.addActionListener(e -> {
                selectedSection = item;
                for (JButton choice : buttons) choice.setSelected(choice == button);
                refresh.run();
            });
        }
    }

    // Every action refreshes the current page after its service saves a change.
    protected void action(JButton button, Task task) {
        button.addActionListener(e -> {
            try {
                task.run();
                refresh.run();
            } catch (Exception ex) {
                error(ex);
            }
        });
    }

    // Each button runs one task and displays an error if the task fails.
    protected interface Task { void run() throws Exception; }

    protected void error(Exception e) {
        Theme.alert(window,"Action could not be completed",e.getMessage(),Theme.RED);
    }

    protected void message(String text) {
        Theme.alert(window,"Success",text,Theme.SUCCESS);
    }

    protected String ask(String label) {
        IdPanel panel = new IdPanel();
        panel.prompt.setText(label);
        if (!Theme.confirm(window, label, panel)) return null;
        return panel.value.getText().trim();
    }

    protected Map<String,String> form(String title, JPanel panel, String[] labels, JComponent... inputs) {
        panel.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));
        JScrollPane scroll = new JScrollPane(panel);
        scroll.setBorder(null);
        scroll.setPreferredSize(new Dimension(550, Math.min(510, labels.length * 72 + 20)));
        scroll.getVerticalScrollBar().setUnitIncrement(18);
        if (!Theme.confirm(window, title, scroll)) return null;
        Map<String,String> result = new LinkedHashMap<>();
        for (int i = 0; i < labels.length; i++) {
            JComponent input = inputs[i];
            if (input instanceof JComboBox) {
                result.put(labels[i], String.valueOf(((JComboBox<?>)input).getSelectedItem()));
            } else {
                result.put(labels[i], ((JTextField)input).getText().trim());
            }
        }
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
    private JPanel profile() {
        ProfilePage page = new ProfilePage();
        table(page.records1,List.of(service.current().data()),"name","email","phone","role","roleId");
        AuthenticationService auth = new AuthenticationService(service);
        action(page.editNameButton,  () -> {
            NamePanel panel = new NamePanel();
            JTextField name = panel.name;
            name.setText(service.current().data().get("name"));
            if (Theme.confirm(window, "Edit name", panel)) {
                auth.changeName(name.getText());
                message("Name updated.");
            }
        });
        action(page.editPhoneNumberButton,  () -> {
            PhonePanel panel = new PhonePanel();
            JTextField phone = panel.phoneNumber;
            phone.setText(service.current().data().get("phone"));
            if (Theme.confirm(window, "Edit phone number", panel)) {
                auth.changePhone(phone.getText());
                message("Phone number updated.");
            }
        });
        action(page.changePasswordButton,  () -> {
            PasswordPanel panel = new PasswordPanel();
            JPasswordField currentPassword = panel.currentPassword;
            JPasswordField newPassword = panel.newPassword;
            JPasswordField confirmPassword = panel.confirmNewPassword;
            if (Theme.confirm(window, "Change password", panel)) {
                auth.changePassword(currentPassword.getPassword(), newPassword.getPassword(),
                        confirmPassword.getPassword());
                message("Password updated.");
            }
        });

        return page;
    }
}
