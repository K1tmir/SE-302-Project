package edu.se302.examscheduler.ui;

import javax.swing.JDialog;

/**
 * Modal dialog with an indeterminate progress bar, the time used so far and a Cancel button
 * (design 4.2).
 */
public final class ProgressDialog extends JDialog {

    public ProgressDialog(java.awt.Frame owner, Runnable onCancel) {
        super(owner, "Generating Schedule", true);
        // TODO: build the dialog
    }
}
