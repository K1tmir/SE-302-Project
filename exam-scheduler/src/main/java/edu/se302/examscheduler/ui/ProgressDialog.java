package edu.se302.examscheduler.ui;

import edu.se302.examscheduler.scheduler.SchedulerOptions;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.Timer;
import java.awt.BorderLayout;
import java.awt.Frame;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * Modal dialog with an indeterminate progress bar, the time used so far and a Cancel button
 * (design 4.2).
 */
public final class ProgressDialog extends JDialog {

    private final JButton cancelButton = new JButton("Cancel");
    private final Runnable onCancel;
    private final Timer timer;

    public ProgressDialog(Frame owner, Runnable onCancel) {
        super(owner, "Generating Schedule", true);
        this.onCancel = onCancel;
        // AppController disposes the dialog when the search ends; closing it means Cancel
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                cancel();
            }
        });

        JProgressBar bar = new JProgressBar();
        bar.setIndeterminate(true);
        JLabel elapsed = new JLabel("Time used: 0 s");
        long start = System.nanoTime();
        timer = new Timer(1000, e -> elapsed.setText("Time used: " + (System.nanoTime() - start) / 1_000_000_000 + " s"));
        timer.start();
        cancelButton.setToolTipText("Stop the search");
        cancelButton.addActionListener(e -> cancel());

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.add(elapsed, BorderLayout.WEST);
        bottom.add(cancelButton, BorderLayout.EAST);
        JPanel content = new JPanel(new BorderLayout(0, 10));
        content.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        content.add(new JLabel("Searching for a schedule that follows all the rules (at most "
                + SchedulerOptions.DEFAULT_TIME_LIMIT_SECONDS + " seconds)..."), BorderLayout.NORTH);
        content.add(bar, BorderLayout.CENTER);
        content.add(bottom, BorderLayout.SOUTH);
        setContentPane(content);
        pack();
        setLocationRelativeTo(owner);
    }

    @Override
    public void dispose() {
        timer.stop();
        super.dispose();
    }

    private void cancel() {
        if (cancelButton.isEnabled()) {
            cancelButton.setEnabled(false);
            onCancel.run();
        }
    }
}
