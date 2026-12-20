package edu.se302.examscheduler.ui;

import edu.se302.examscheduler.model.ExamPeriod;

import javax.swing.Action;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.event.ChangeListener;
import java.awt.Component;
import java.awt.Dimension;
import java.text.ParseException;
import java.util.function.Consumer;

/** Number of days, time slots per day and the Generate Schedule button (design 5). */
public final class PeriodPanel extends JPanel {

    private final JSpinner daysSpinner = new JSpinner(new SpinnerNumberModel(5, 1, 60, 1));
    private final JSpinner slotsSpinner = new JSpinner(new SpinnerNumberModel(4, 1, 10, 1));
    private final JButton generateButton = new JButton("Generate Schedule");
    private boolean updating;

    public PeriodPanel() {
        // MainWindow enables the direct children of this panel, so nothing is nested
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createCompoundBorder(BorderFactory.createEmptyBorder(6, 6, 6, 6),
                BorderFactory.createTitledBorder("Exam Period")));
        JLabel daysLabel = new JLabel("Number of days");
        JLabel slotsLabel = new JLabel("Time slots per day");
        daysLabel.setLabelFor(daysSpinner);
        slotsLabel.setLabelFor(slotsSpinner);
        daysSpinner.setToolTipText("Number of days of the exam period (1-60)");
        slotsSpinner.setToolTipText("Number of time slots in one day (1-10)");
        add(daysLabel);
        add(daysSpinner);
        add(Box.createVerticalStrut(10));
        add(slotsLabel);
        add(slotsSpinner);
        add(Box.createVerticalStrut(10));
        add(generateButton);
        // stack at the top, as wide as the panel
        for (Component component : getComponents()) {
            JComponent c = (JComponent) component;
            c.setAlignmentX(LEFT_ALIGNMENT);
            c.setMaximumSize(new Dimension(Integer.MAX_VALUE, c.getPreferredSize().height));
        }
    }

    /** Lets the button run the Generate action and reports every change of days or slots. */
    void connect(Action generateAction, Consumer<ExamPeriod> onChange) {
        generateButton.setAction(generateAction);
        generateButton.setText("Generate Schedule");
        ChangeListener listener = e -> {
            if (!updating) {
                onChange.accept(new ExamPeriod((int) daysSpinner.getValue(), (int) slotsSpinner.getValue()));
            }
        };
        daysSpinner.addChangeListener(listener);
        slotsSpinner.addChangeListener(listener);
    }

    /** Shows the period without reporting it as a change, for example after Find Minimum Days. */
    void setPeriod(ExamPeriod period) {
        updating = true;
        try {
            daysSpinner.setValue(period.getDays());
            slotsSpinner.setValue(period.getSlotsPerDay());
        } finally {
            updating = false;
        }
    }

    /** The period in the spinners, including a value that was typed but not yet committed. */
    public ExamPeriod getPeriod() {
        for (JSpinner spinner : new JSpinner[] {daysSpinner, slotsSpinner}) {
            try {
                spinner.commitEdit();
            } catch (ParseException e) {
                // not a number in range: show and use the last valid value
                ((JSpinner.DefaultEditor) spinner.getEditor()).getTextField().setValue(spinner.getValue());
            }
        }
        return new ExamPeriod((int) daysSpinner.getValue(), (int) slotsSpinner.getValue());
    }
}
