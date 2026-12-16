package ui;

import javax.swing.*;
import java.awt.*;

/** Opens the GUI Builder panels as modal dialogs. */
public final class Dialogs {
    private Dialogs() { }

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
    public static void alert(Window parent,String title,String message) {
        MessagePanel root = new MessagePanel();
        root.heading.setText(title);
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
