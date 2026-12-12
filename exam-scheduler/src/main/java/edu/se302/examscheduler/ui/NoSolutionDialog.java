package edu.se302.examscheduler.ui;

import javax.swing.JDialog;

/**
 * Different text for NO_SOLUTION and TIME_LIMIT (none is shown for CANCELLED), the reason of
 * the failed check, and the buttons Find Minimum Days and Close (design 4.4).
 */
public final class NoSolutionDialog extends JDialog {

    public NoSolutionDialog(java.awt.Frame owner, edu.se302.examscheduler.scheduler.ScheduleResult result, edu.se302.examscheduler.model.ExamPeriod period, AppController controller) {
        super(owner, "No schedule could be created", true);
        // TODO: build the dialog
    }
}
