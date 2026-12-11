package ui;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.plaf.basic.BasicButtonUI;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/** APU colours and reusable Swing styling; no external UI library is required. */
public final class Theme {
    public static final Color NAVY = new Color(14, 34, 73);
    public static final Color NAVY_LIGHT = new Color(27, 54, 98);
    public static final Color RED = new Color(185, 33, 55);
    public static final Color RED_HOVER = new Color(157, 24, 45);
    public static final Color PALE = new Color(245, 247, 251);
    public static final Color TEXT = new Color(30, 42, 62);
    public static final Color BORDER = new Color(213, 221, 232);

    private Theme() { }

    public static Font font(int size, boolean bold) {
        return new Font("SansSerif", bold ? Font.BOLD : Font.PLAIN, size);
    }

    public static JButton button(String text) {
        JButton button = new JButton(text);
        button.setUI(new BasicButtonUI());
        button.setFont(font(14, true));
        button.setForeground(Color.WHITE);
        button.setBackground(RED);
        button.setOpaque(true);
        button.setFocusPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createEmptyBorder(11, 18, 11, 18));
        int width = button.getFontMetrics(button.getFont()).stringWidth(text) + 44;
        button.setPreferredSize(new Dimension(Math.max(120, width), 44));
        button.setMinimumSize(button.getPreferredSize());
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        button.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { button.setBackground(RED_HOVER); }
            @Override public void mouseExited(MouseEvent e) { button.setBackground(RED); }
        });
        return button;
    }

    public static JTextField field() {
        JTextField field = new JTextField();
        field.setFont(font(15, false));
        field.setForeground(TEXT);
        field.setBackground(Color.WHITE);
        field.setPreferredSize(new Dimension(470, 42));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        field.setBorder(inputBorder());
        return field;
    }

    public static JPasswordField passwordField() {
        JPasswordField field = new JPasswordField();
        field.setFont(font(15, false));
        field.setPreferredSize(new Dimension(470, 42));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        field.setBorder(inputBorder());
        return field;
    }

    private static Border inputBorder() {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                BorderFactory.createEmptyBorder(8, 12, 8, 12));
    }

    public static JLabel label(String text) {
        JLabel label = new JLabel(text);
        label.setFont(font(14, true));
        label.setForeground(TEXT);
        return label;
    }
}
