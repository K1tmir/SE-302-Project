package edu.se302.examscheduler.ui;

import edu.se302.examscheduler.model.ExamPeriod;
import edu.se302.examscheduler.scheduler.ScheduleResult;
import edu.se302.examscheduler.scheduler.SchedulerOptions;
import edu.se302.examscheduler.scheduler.Status;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.UIManager;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.event.KeyEvent;

/**
 * Different text for NO_SOLUTION and TIME_LIMIT (none is shown for CANCELLED), the reason of
 * the failed check, and the buttons Find Minimum Days and Close (design 4.4).
 */
public final class NoSolutionDialog extends JDialog {

    public NoSolutionDialog(Frame owner, ScheduleResult result, ExamPeriod period, AppController controller) {
        super(owner, "No schedule could be created", true);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        String text;
        if (result.getStatus() == Status.TIME_LIMIT) {
            text = "No schedule was found within " + SchedulerOptions.DEFAULT_TIME_LIMIT_SECONDS + " seconds."
                    + " A schedule may still exist, but more days or more slots per day make it easier to find one.";
        } else {
            text = "There is no exam schedule for " + count(period.getDays(), "day") + " with "
                    + count(period.getSlotsPerDay(), "time slot") + " per day that follows all the rules.";
            if (result.getMessage() != null) {
                text += "\n\n" + result.getMessage();
            }
        }
        JLabel message = new JLabel("<html><body style='width: 340px'>" + text.replace("&", "&amp;")
                .replace("<", "&lt;").replace(">", "&gt;").replace("\n", "<br>") + "</body></html>");
        message.setIcon(UIManager.getIcon("OptionPane.warningIcon"));
        message.setIconTextGap(12);

        JButton find = new JButton("Find Minimum Days");
        find.setToolTipText("Try more days with the same number of time slots per day");
        find.addActionListener(e -> {
            dispose();
            controller.findMinimumDays();
        });
        JButton help = new JButton("Help");
        help.setToolTipText("What to do when there is no schedule");
        help.addActionListener(e -> controller.openHelp("generating.html"));
        JButton close = new JButton("Close");
        close.addActionListener(e -> dispose());
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        buttons.add(find);
        buttons.add(help);
        buttons.add(close);

        JPanel content = new JPanel(new BorderLayout(0, 12));
        content.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        content.add(message, BorderLayout.CENTER);
        content.add(buttons, BorderLayout.SOUTH);
        setContentPane(content);
        getRootPane().setDefaultButton(close);
        getRootPane().registerKeyboardAction(e -> dispose(), KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
                JComponent.WHEN_IN_FOCUSED_WINDOW);
        pack();
        setLocationRelativeTo(owner);
    }

    private static String count(int n, String word) {
        return n + " " + (n == 1 ? word : word + "s");
    }
}
