package ui;

import javax.swing.*;
import java.awt.*;

/** The centred sign-in form. Main attaches the existing account actions. */
public final class LoginPanel extends JPanel {
    private final JTextField email = Theme.field();
    private final JPasswordField password = Theme.passwordField();
    private final JButton signIn = Theme.button("Sign in");
    private final JButton createAccount = Theme.linkButton("Create Participant Account");

    public LoginPanel() {
        super(new GridBagLayout());
        setOpaque(false);

        JLabel brand = new JLabel("APU  /  CEVMS", SwingConstants.CENTER);
        brand.setFont(Theme.font(30, true));
        brand.setForeground(Theme.NAVY);
        addRow(brand, 0, false);

        JLabel subtitle = new JLabel("Campus Event and Venue Management System", SwingConstants.CENTER);
        subtitle.setFont(Theme.font(15, false));
        subtitle.setForeground(Theme.TEXT);
        addRow(subtitle, 8, false);

        addRow(Theme.label("Email"), 28, true);
        addRow(email, 7, true);
        addRow(Theme.label("Password"), 18, true);
        addRow(password, 7, true);
        addRow(signIn, 27, true);
        addRow(createAccount, 14, false);
    }

    /** One grid column keeps the heading, fields, action and link centred together. */
    private void addRow(JComponent component, int top, boolean fullWidth) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.gridy = getComponentCount();
        c.weightx = 1;
        c.fill = fullWidth ? GridBagConstraints.HORIZONTAL : GridBagConstraints.NONE;
        c.anchor = GridBagConstraints.CENTER;
        c.insets = new Insets(top, 0, 0, 0);
        add(component, c);
    }

    public JTextField email() { return email; }
    public JPasswordField password() { return password; }
    public JButton signIn() { return signIn; }
    public JButton createAccount() { return createAccount; }
}
