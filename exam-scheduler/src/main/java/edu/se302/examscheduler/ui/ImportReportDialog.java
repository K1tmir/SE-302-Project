package edu.se302.examscheduler.ui;

import edu.se302.examscheduler.io.ImportMessage;
import edu.se302.examscheduler.io.ImportReport;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.KeyStroke;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Toolkit;
import java.awt.Window;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

/**
 * Table of all import messages with the columns Severity, File, Line and Message, and a Copy
 * to Clipboard button (design 5.2).
 */
public final class ImportReportDialog extends JDialog {

    public ImportReportDialog(Window owner, ImportReport report) {
        super(owner, "Import Report", java.awt.Dialog.ModalityType.APPLICATION_MODAL);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        List<ImportMessage> messages = report.getMessages();
        List<Object[]> rows = new ArrayList<>();
        StringBuilder text = new StringBuilder();
        for (ImportMessage m : messages) {
            rows.add(new Object[] {m.severity(), m.fileName(), m.line(), m.text()});
            // "file name, line n: text"; line 0 is about the whole file
            text.append(m.fileName()).append(m.line() > 0 ? ", line " + m.line() : "").append(": ")
                    .append(m.text()).append(System.lineSeparator());
        }
        JTable table = ScheduleView.sortableTable();
        table.setModel(ScheduleView.readOnlyModel(rows, "Severity", "File", "Line", "Message"));
        table.getColumnModel().getColumn(1).setPreferredWidth(150);
        table.getColumnModel().getColumn(3).setPreferredWidth(400);

        JLabel summary = new JLabel("Errors: " + report.getErrorCount() + "   Warnings: " + report.getWarningCount()
                + ".   " + (report.hasErrors() ? "Nothing was imported; the previous data is kept."
                        : "The files were imported."));
        JButton copy = new JButton("Copy to Clipboard");
        copy.setToolTipText("Copy all messages as text");
        copy.addActionListener(e -> Toolkit.getDefaultToolkit().getSystemClipboard()
                .setContents(new StringSelection(text.toString()), null));
        JButton close = new JButton("Close");
        close.addActionListener(e -> dispose());
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        buttons.add(copy);
        buttons.add(close);

        JPanel content = new JPanel(new BorderLayout(0, 8));
        content.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        content.add(summary, BorderLayout.NORTH);
        content.add(new JScrollPane(table), BorderLayout.CENTER);
        content.add(buttons, BorderLayout.SOUTH);
        setContentPane(content);
        getRootPane().setDefaultButton(close);
        getRootPane().registerKeyboardAction(e -> dispose(), KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
                JComponent.WHEN_IN_FOCUSED_WINDOW);
        setSize(800, 400);
        setLocationRelativeTo(owner);
    }
}
