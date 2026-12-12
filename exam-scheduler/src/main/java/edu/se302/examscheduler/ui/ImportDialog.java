package edu.se302.examscheduler.ui;

import javax.swing.JDialog;

/**
 * One row per input file with a read-only field and a Browse... button (.csv/.txt filter).
 * Import is enabled when all four files are chosen; on errors the dialog stays open (design 5.2).
 */
public final class ImportDialog extends JDialog {

    public ImportDialog(java.awt.Frame owner, AppController controller, edu.se302.examscheduler.io.ImportFiles lastFiles) {
        super(owner, "Import Files", true);
        // TODO: build the dialog
    }
}
