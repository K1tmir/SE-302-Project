package edu.se302.examscheduler.ui;

import javax.swing.JDialog;

/**
 * Table of all import messages with the columns Severity, File, Line and Message, and a Copy
 * to Clipboard button (design 5.2).
 */
public final class ImportReportDialog extends JDialog {

    public ImportReportDialog(java.awt.Window owner, edu.se302.examscheduler.io.ImportReport report) {
        super(owner, "Import Report", java.awt.Dialog.ModalityType.APPLICATION_MODAL);
        // TODO: build the dialog
    }
}
