package edu.se302.examscheduler.ui;

import edu.se302.examscheduler.model.ExamPeriod;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;

/** Number of days, time slots per day and the Generate Schedule button (design 5). */
public final class PeriodPanel extends JPanel {

    private final JSpinner daysSpinner = new JSpinner(new SpinnerNumberModel(5, 1, 60, 1));
    private final JSpinner slotsSpinner = new JSpinner(new SpinnerNumberModel(4, 1, 10, 1));
    private final JButton generateButton = new JButton("Generate Schedule");

    public PeriodPanel() {
        // TODO: labels and layout; generateButton calls AppController.generate(getPeriod())
    }

    public ExamPeriod getPeriod() {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }
}
