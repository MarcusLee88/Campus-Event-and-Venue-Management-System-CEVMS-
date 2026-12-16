package ui;

import javax.swing.*;
import javax.swing.border.AbstractBorder;
import javax.swing.plaf.basic.BasicButtonUI;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/** All Version 2.0 colours, typography, spacing, and painted Swing controls. */
public final class Theme {
    public static final Color NAVY = new Color(17, 32, 64);
    public static final Color NAVY_LIGHT = new Color(33, 54, 93);
    public static final Color RED = new Color(190, 36, 61);
    public static final Color RED_HOVER = new Color(164, 26, 49);
    public static final Color PALE = new Color(245, 247, 251);
    public static final Color TEXT = new Color(29, 43, 66);
    public static final Color MUTED = new Color(100, 115, 139);
    public static final Color BORDER = new Color(220, 227, 237);
    public static final Color SUCCESS = new Color(26, 139, 97);
    public static final Color WARNING = new Color(197, 130, 34);
    public static final int RADIUS = 18;
    private Theme() { }

    public static Font font(int size, boolean bold) {
        return new Font("SansSerif", bold ? Font.BOLD : Font.PLAIN, size);
    }

    public static JButton button(String text) { return new RoundedButton(text, RED, RED_HOVER, false); }
    public static JButton secondaryButton(String text) { return new RoundedButton(text, NAVY_LIGHT, NAVY, false); }
    public static JButton navButton(String text) { return new RoundedButton(text, NAVY, NAVY_LIGHT, true); }
    public static JButton linkButton(String text) { return new LinkButton(text); }

    /** A keyboard-accessible text link for secondary actions such as sign-up. */
    private static final class LinkButton extends JButton {
        private boolean hovered;
        LinkButton(String text) {
            super(text);
            setUI(new BasicButtonUI());
            setFont(font(14,true));
            setForeground(NAVY_LIGHT);
            setOpaque(false); setContentAreaFilled(false); setBorderPainted(false);
            setFocusPainted(false);
            setHorizontalAlignment(SwingConstants.CENTER);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            setBorder(BorderFactory.createEmptyBorder(4,0,4,0));
            int width=getFontMetrics(getFont()).stringWidth(text)+32;
            setPreferredSize(new Dimension(width,34));
            setMinimumSize(getPreferredSize());
            setMaximumSize(getPreferredSize());
            addMouseListener(new MouseAdapter() {
                @Override public void mouseEntered(MouseEvent e) { hovered=true; repaint(); }
                @Override public void mouseExited(MouseEvent e) { hovered=false; repaint(); }
            });
        }
        @Override protected void paintComponent(Graphics graphics) {
            setForeground(hovered ? RED : NAVY_LIGHT);
            super.paintComponent(graphics);
            Graphics2D g=(Graphics2D)graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
            g.setColor(getForeground());
            FontMetrics metrics=g.getFontMetrics(getFont());
            int width=metrics.stringWidth(getText());
            int baseline=(getHeight()-metrics.getHeight())/2+metrics.getAscent();
            int start=(getWidth()-width)/2;
            g.drawLine(start,baseline+2,start+width,baseline+2);
            g.dispose();
        }
    }

    private static final class RoundedButton extends JButton {
        private final Color normal, hover;
        private final boolean navigation;
        private boolean hovered;
        RoundedButton(String text, Color normal, Color hover, boolean navigation) {
            super(text);
            this.normal=normal; this.hover=hover; this.navigation=navigation;
            setUI(new BasicButtonUI());
            setFont(font(14,true)); setForeground(Color.WHITE);
            setOpaque(false); setContentAreaFilled(false); setBorderPainted(false);
            setFocusPainted(false); setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            setHorizontalAlignment(navigation ? SwingConstants.LEFT : SwingConstants.CENTER);
            setBorder(BorderFactory.createEmptyBorder(11, navigation ? 18 : 20, 11, 20));
            int width=getFontMetrics(getFont()).stringWidth(text)+48;
            setPreferredSize(new Dimension(Math.max(navigation ? 210 : 120,width),46));
            setMinimumSize(getPreferredSize());
            setMaximumSize(new Dimension(Integer.MAX_VALUE,46));
            addMouseListener(new MouseAdapter() {
                @Override public void mouseEntered(MouseEvent e) { hovered=true; repaint(); }
                @Override public void mouseExited(MouseEvent e) { hovered=false; repaint(); }
            });
        }
        @Override protected void paintComponent(Graphics graphics) {
            Graphics2D g=(Graphics2D)graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
            Color fill=navigation && isSelected() ? RED : hovered ? hover : normal;
            if(getModel().isPressed()) fill=fill.darker();
            g.setColor(fill); g.fillRoundRect(0,0,getWidth()-1,getHeight()-1,13,13);
            g.dispose(); super.paintComponent(graphics);
        }
    }

    /** Rounded white surface with a small painted shadow. */
    public static JPanel card() {
        JPanel panel=new JPanel() {
            @Override protected void paintComponent(Graphics graphics) {
                Graphics2D g=(Graphics2D)graphics.create();
                g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
                g.setColor(new Color(20,35,65,13));
                g.fillRoundRect(3,5,getWidth()-6,getHeight()-7,RADIUS,RADIUS);
                g.setColor(Color.WHITE);
                g.fillRoundRect(0,0,getWidth()-5,getHeight()-7,RADIUS,RADIUS);
                g.setColor(BORDER);
                g.drawRoundRect(0,0,getWidth()-6,getHeight()-8,RADIUS,RADIUS);
                g.dispose(); super.paintComponent(graphics);
            }
        };
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(18,20,23,25));
        return panel;
    }

    private static final class RoundedInputBorder extends AbstractBorder {
        private final JComponent owner;
        RoundedInputBorder(JComponent owner) { this.owner=owner; }
        @Override public Insets getBorderInsets(Component c) { return new Insets(9,13,9,13); }
        @Override public void paintBorder(Component c,Graphics graphics,int x,int y,int width,int height) {
            Graphics2D g=(Graphics2D)graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
            g.setColor(owner.hasFocus()?RED:BORDER);
            g.setStroke(new BasicStroke(owner.hasFocus()?2f:1f));
            g.drawRoundRect(x+1,y+1,width-3,height-3,12,12); g.dispose();
        }
    }
    private static void styleField(JTextField field) {
        field.setFont(font(15,false)); field.setForeground(TEXT); field.setOpaque(false);
        field.setPreferredSize(new Dimension(470,44));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE,44));
        field.setBorder(new RoundedInputBorder(field));
        field.addFocusListener(new FocusAdapter() {
            @Override public void focusGained(FocusEvent e) { field.repaint(); }
            @Override public void focusLost(FocusEvent e) { field.repaint(); }
        });
    }
    private static void paintField(Graphics graphics,JComponent component) {
        Graphics2D g=(Graphics2D)graphics.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(Color.WHITE); g.fillRoundRect(0,0,component.getWidth()-1,component.getHeight()-1,12,12);
        g.dispose();
    }
    public static JTextField field() {
        JTextField field=new JTextField() {
            @Override protected void paintComponent(Graphics g) { paintField(g,this); super.paintComponent(g); }
        };
        styleField(field); return field;
    }
    public static JPasswordField passwordField() {
        JPasswordField field=new JPasswordField() {
            @Override protected void paintComponent(Graphics g) { paintField(g,this); super.paintComponent(g); }
        };
        styleField(field); return field;
    }
    public static JLabel label(String text) {
        JLabel label=new JLabel(text); label.setFont(font(14,true)); label.setForeground(TEXT); return label;
    }
    public static <T> JComboBox<T> combo(T[] values) {
        JComboBox<T> combo=new JComboBox<>(values);
        combo.setFont(font(14,false)); combo.setBackground(Color.WHITE);
        combo.setBorder(new RoundedInputBorder(combo));
        combo.setPreferredSize(new Dimension(330,44)); return combo;
    }

    /** Shared styled confirmation form, also used for role changes. */
    public static boolean confirm(Window parent,String title,JComponent body) {
        JDialog dialog=new JDialog(parent,title,Dialog.ModalityType.APPLICATION_MODAL);
        DialogPanel root = new DialogPanel();
        root.heading.setText(title);
        root.body.add(body);
        JButton cancel = root.cancel;
        JButton accept = root.accept;
        final boolean[] approved={false};
        cancel.addActionListener(e->dialog.dispose());
        accept.addActionListener(e->{ approved[0]=true; dialog.dispose(); });
        dialog.setContentPane(root); dialog.getRootPane().setDefaultButton(accept);
        dialog.pack(); dialog.setMinimumSize(new Dimension(430,220));
        dialog.setLocationRelativeTo(parent); dialog.setVisible(true);
        return approved[0];
    }
    public static void alert(Window parent,String title,String message,Color accent) {
        MessagePanel root = new MessagePanel();
        root.heading.setText(title);
        root.heading.setForeground(accent);
        root.message.setText(message);
        root.message.setPreferredSize(new Dimension(390,Math.max(55,((message==null?0:message.length())/50+1)*24)));
        JDialog dialog=new JDialog(parent,title,Dialog.ModalityType.APPLICATION_MODAL);
        JButton close=root.close;
        close.addActionListener(e->dialog.dispose());
        dialog.setContentPane(root); dialog.getRootPane().setDefaultButton(close);
        dialog.pack(); dialog.setMinimumSize(new Dimension(470,230));
        dialog.setLocationRelativeTo(parent); dialog.setVisible(true);
    }
}
