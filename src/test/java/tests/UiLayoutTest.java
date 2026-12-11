package tests;

import shared.Record;
import shared.SharedDataService;
import ui.RoleDashboard;
import ui.Theme;
import javax.swing.*;
import java.nio.file.Files;
import java.util.List;

/** Checks that long table values and button labels have enough display space. */
public final class UiLayoutTest {
    private static final class Page extends RoleDashboard {
        Page(SharedDataService data) { super(data, null, () -> { }); }
        @Override protected void render(String section, JPanel panel) { }
        JTable makeTable(JPanel panel, Record row) {
            return table(panel, List.of(row), "description");
        }
    }

    public static void main(String[] args) throws Exception {
        System.setProperty("java.awt.headless", "true");
        String longText = "A long event description must wrap across more than one line "
                + "so participants can read all details without hidden or cut-off text.";
        Record row = new Record("event").set("description", longText);
        Page page = new Page(new SharedDataService(Files.createTempFile("cevms-ui-", ".txt")));
        JTable table = page.makeTable(new JPanel(), row);
        if (table.getRowHeight(0) <= 34) {
            throw new AssertionError("Long table text did not gain enough row height");
        }
        JButton button = Theme.button("Submit payment reference");
        int textWidth = button.getFontMetrics(button.getFont()).stringWidth(button.getText());
        if (button.getPreferredSize().width <= textWidth + 24) {
            throw new AssertionError("Button label may be clipped");
        }
        System.out.println("UI text layout checks passed");
    }
}
