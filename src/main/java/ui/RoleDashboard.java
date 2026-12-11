package ui;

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
        stats(page);
        note(page, "Welcome, " + service.current().name() + ". Signed in as "
                + service.current().role().label() + ".");
        table(page, service.all("event"), "title", "start", "status", "capacity", "fee", "venue");
    }

    /** Four live summary cards, selected for the signed-in role. */
    protected void stats(JPanel page) {
        int events=service.all("event").size();
        int registrations=service.all("registration").size();
        int attended=count("registration","attended","true");
        String[][] items=switch(service.current().role()) {
            case EVENT_MANAGER -> new String[][]{
                {"TOTAL EVENTS",String.valueOf(events),"All proposals"},
                {"AWAITING REVIEW",String.valueOf(count("event","status","submitted")),"Submitted events"},
                {"OPEN EVENTS",String.valueOf(count("event","status","open")),"Taking registrations"},
                {"ATTENDANCE",String.valueOf(attended),"Marked present"}};
            case EVENT_ORGANISER -> new String[][]{
                {"MY EVENTS",String.valueOf(count("event","organiser",service.current().id())),"Proposals created"},
                {"OPEN EVENTS",String.valueOf(countOwnedEvents("open")),"Taking registrations"},
                {"VENUE REQUESTS",String.valueOf(count("request","organiser",service.current().id())),"Requests made"},
                {"REGISTRATIONS",String.valueOf(countOwnedRegistrations()),"For my events"}};
            case PARTICIPANT -> new String[][]{
                {"AVAILABLE EVENTS",String.valueOf(count("event","status","open")),"Open now"},
                {"MY REGISTRATIONS",String.valueOf(count("registration","participant",service.current().id())),"Event sign-ups"},
                {"ATTENDED",String.valueOf(countOwnAttendance()),"Events attended"},
                {"MY FEEDBACK",String.valueOf(count("feedback","participant",service.current().id())),"Reviews shared"}};
            case VENUE_OFFICER -> new String[][]{
                {"VENUES",String.valueOf(service.all("venue").size()),"In inventory"},
                {"ACTIVE VENUES",String.valueOf(count("venue","active","true")),"Available to book"},
                {"PENDING",String.valueOf(count("request","status","pending")),"Requests to review"},
                {"CONFIRMED",String.valueOf(count("request","status","approved")),"Approved bookings"}};
            case FINANCE_OFFICER -> new String[][]{
                {"PENDING PAYMENTS",String.valueOf(count("payment","status","pending")),"To verify"},
                {"VERIFIED",String.valueOf(count("payment","status","verified")),"Payment records"},
                {"PENDING REFUNDS",String.valueOf(count("refund","status","pending")),"To process"},
                {"REGISTRATIONS",String.valueOf(registrations),"Across events"}};
        };
        JPanel cards=new JPanel(new GridLayout(1,4,12,0)); cards.setOpaque(false);
        cards.setAlignmentX(Component.LEFT_ALIGNMENT);
        cards.setMaximumSize(new Dimension(Integer.MAX_VALUE,125));
        for(String[] item:items) cards.add(Theme.statCard(item[0],item[1],item[2]));
        page.add(cards); page.add(Box.createVerticalStrut(22));
    }
    private int count(String type,String field,String value) {
        int total=0;
        for(Record row:service.all(type)) if(row.get(field).equals(value)) total++;
        return total;
    }
    private int countOwnedEvents(String status) {
        int total=0;
        for(Record row:service.all("event"))
            if(row.get("organiser").equals(service.current().id())&&row.get("status").equals(status)) total++;
        return total;
    }
    private int countOwnedRegistrations() {
        int total=0;
        for(Record row:service.all("registration"))
            if(service.get("event",row.get("event")).get("organiser").equals(service.current().id())) total++;
        return total;
    }
    private int countOwnAttendance() {
        int total=0;
        for(Record row:service.all("registration"))
            if(row.get("participant").equals(service.current().id())&&row.get("attended").equals("true")) total++;
        return total;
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
        JScrollPane frame = new JScrollPane(table);
        frame.getViewport().setBackground(Color.WHITE);
        frame.setAlignmentX(Component.LEFT_ALIGNMENT);
        frame.setBorder(null);
        int visibleHeight = Math.min(420, Math.max(145, totalHeight));
        frame.setPreferredSize(new Dimension(920, visibleHeight));
        frame.setMaximumSize(new Dimension(Integer.MAX_VALUE, visibleHeight));
        JPanel card=Theme.card(); card.setLayout(new BorderLayout()); card.add(frame,BorderLayout.CENTER);
        card.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.setPreferredSize(new Dimension(920,visibleHeight+42));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE,visibleHeight+42));
        page.add(card);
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

    /** Card used by the manager, venue, and finance summary pages. */
    protected void summary(JPanel page,String title,String detail) {
        JPanel card=Theme.card(); card.setLayout(new BoxLayout(card,BoxLayout.Y_AXIS));
        card.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE,104));
        JLabel heading=Theme.label(title); heading.setFont(Theme.font(15,true));
        JTextArea description=new JTextArea(detail); description.setEditable(false);
        description.setOpaque(false); description.setLineWrap(true); description.setWrapStyleWord(true);
        description.setFont(Theme.font(13,false)); description.setForeground(Theme.MUTED);
        card.add(heading); card.add(Box.createVerticalStrut(7)); card.add(description);
        page.add(card); page.add(Box.createVerticalStrut(10));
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
        Theme.alert(window,"Action could not be completed",e.getMessage(),Theme.RED);
    }

    protected void message(String text) {
        Theme.alert(window,"Success",text,Theme.SUCCESS);
    }

    protected String ask(String label) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(Theme.label(label));
        panel.add(Box.createVerticalStrut(7));
        JTextField field = Theme.field();
        panel.add(field);
        if (!Theme.confirm(window,label,panel)) {
            return null;
        }
        return field.getText().trim();
    }

    // A scrolling form keeps every label and input visible, even for long event forms.
    protected Map<String, String> form(String title, String... labels) {
        JPanel fieldsPanel = new JPanel();
        fieldsPanel.setLayout(new BoxLayout(fieldsPanel, BoxLayout.Y_AXIS));
        fieldsPanel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        Map<String, JComponent> fields = new LinkedHashMap<>();
        for (String label : labels) {
            fieldsPanel.add(Theme.label(label));
            fieldsPanel.add(Box.createVerticalStrut(6));
            JComponent input;
            if(label.startsWith("Decision")) input=Theme.combo(new String[]{"approve","reject"});
            else if(label.contains("(true/false)")) input=Theme.combo(new String[]{"true","false"});
            else if(label.startsWith("Rating")) input=Theme.combo(new String[]{"1","2","3","4","5"});
            else input=Theme.field();
            input.setAlignmentX(Component.LEFT_ALIGNMENT);
            fieldsPanel.add(input);
            fieldsPanel.add(Box.createVerticalStrut(14));
            fields.put(label, input);
        }
        JScrollPane scroll = new JScrollPane(fieldsPanel);
        scroll.setBorder(null);
        scroll.setPreferredSize(new Dimension(550, Math.min(510, labels.length * 72 + 20)));
        scroll.getVerticalScrollBar().setUnitIncrement(18);
        if (!Theme.confirm(window,title,scroll)) {
            return null;
        }
        Map<String, String> result = new LinkedHashMap<>();
        fields.forEach((key, input) -> {
            String value=input instanceof JComboBox<?> box
                    ? String.valueOf(box.getSelectedItem()) : ((JTextField)input).getText().trim();
            result.put(key,value);
        });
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
