package ui;

import shared.SharedDataService;
import shared.Record;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.*;
import java.util.List;

/** Shared Swing widgets. Each role supplies its own pages and actions. */
public abstract class RoleDashboard {
    protected static final Color NAVY = new Color(14,34,73);
    protected static final Color RED = new Color(185,33,55);
    protected static final Color PALE = new Color(245,247,251);
    protected final SharedDataService service;
    protected final JFrame window;
    private final Runnable refresh;

    protected RoleDashboard(SharedDataService service, JFrame window, Runnable refresh) {
        this.service=service; this.window=window; this.refresh=refresh;
    }
    public final JComponent show(String section) {
        JPanel page=new JPanel();
        page.setBackground(PALE);
        page.setLayout(new BoxLayout(page,BoxLayout.Y_AXIS));
        JLabel heading=new JLabel(section);
        heading.setFont(new Font("SansSerif",Font.BOLD,23));
        heading.setForeground(NAVY);
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);
        page.add(heading);
        page.add(Box.createVerticalStrut(14));
        if(section.equals("Overview")) overview(page); else render(section,page);
        JScrollPane scroll=new JScrollPane(page);
        scroll.setBorder(null);
        return scroll;
    }
    protected abstract void render(String section,JPanel page);
    protected void overview(JPanel page) {
        note(page,"Welcome, "+service.current().name()+". Signed in as "+service.current().role().label()+".");
        table(page,service.all("event"),"title","start","status","capacity","fee","venue");
    }
    protected JButton button(String label) {
        JButton b=new JButton(label);
        b.setOpaque(true); b.setBackground(RED); b.setForeground(Color.WHITE);
        b.setFont(new Font("SansSerif",Font.BOLD,13)); b.setFocusPainted(false);
        return b;
    }
    // Every role uses the same read-only table layout for its records.
    protected void table(JPanel page,List<Record> rows,String... fields) {
        String[] headers=new String[fields.length+1]; headers[0]="ID";
        System.arraycopy(fields,0,headers,1,fields.length);
        DefaultTableModel model=new DefaultTableModel(headers,0) {
            @Override public boolean isCellEditable(int row,int col) { return false; }
        };
        for(Record record:rows) {
            Object[] cells=new Object[headers.length]; cells[0]=record.id();
            for(int i=0;i<fields.length;i++) cells[i+1]=record.get(fields[i]);
            model.addRow(cells);
        }
        JTable table=new JTable(model); table.setRowHeight(27); table.setAutoCreateRowSorter(true);
        int height=Math.min(350,Math.max(90,rows.size()*28+35));
        JScrollPane scroll=new JScrollPane(table); scroll.setAlignmentX(Component.LEFT_ALIGNMENT);
        scroll.setPreferredSize(new Dimension(900,height));
        scroll.setMaximumSize(new Dimension(Integer.MAX_VALUE,height));
        page.add(scroll); page.add(Box.createVerticalStrut(12));
    }
    protected void note(JPanel page,String text) {
        JLabel label=new JLabel(text); label.setAlignmentX(Component.LEFT_ALIGNMENT);
        label.setBorder(BorderFactory.createEmptyBorder(5,0,8,0)); page.add(label);
    }
    // Run a role action and refresh the current page after a successful save.
    protected void action(JPanel page,String label,Task task) {
        JButton b=button(label); b.setAlignmentX(Component.LEFT_ALIGNMENT);
        page.add(b); page.add(Box.createVerticalStrut(7));
        b.addActionListener(e->{ try { task.run(); refresh.run(); } catch(Exception ex) { error(ex); } });
    }
    @FunctionalInterface protected interface Task { void run() throws Exception; }
    protected void error(Exception e) { JOptionPane.showMessageDialog(window,e.getMessage(),"Action could not be completed",JOptionPane.ERROR_MESSAGE); }
    protected void message(String text) { JOptionPane.showMessageDialog(window,text); }
    protected String ask(String label) { return JOptionPane.showInputDialog(window,label); }
    protected Map<String,String> form(String title,String... labels) {
        JPanel panel=new JPanel(new GridLayout(0,2,8,8));
        Map<String,JTextField> fields=new LinkedHashMap<>();
        for(String label:labels) {
            panel.add(new JLabel(label)); JTextField input=new JTextField(28);
            fields.put(label,input); panel.add(input);
        }
        if(JOptionPane.showConfirmDialog(window,panel,title,JOptionPane.OK_CANCEL_OPTION,JOptionPane.PLAIN_MESSAGE)!=JOptionPane.OK_OPTION) return null;
        Map<String,String> result=new LinkedHashMap<>();
        fields.forEach((key,input)->result.put(key,input.getText().trim()));
        return result;
    }
    protected boolean decision(String text) {
        if(text.equalsIgnoreCase("approve")) return true;
        if(text.equalsIgnoreCase("reject")) return false;
        throw new IllegalArgumentException("Decision must be approve or reject");
    }
    protected List<Record> filter(List<Record> rows,String field,String value) {
        List<Record> result=new ArrayList<>();
        for(Record row:rows) if(row.get(field).equals(value)) result.add(row);
        return result;
    }
    protected List<Record> mine(List<Record> rows,String field) {
        return filter(rows,field,service.current().id());
    }
}
