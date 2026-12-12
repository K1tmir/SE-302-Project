package edu.se302.examscheduler.ui;

import javax.swing.JEditorPane;
import javax.swing.JFrame;

/**
 * Non-modal help window that shows the HTML pages in /help/ inside the JAR with a non-editable
 * JEditorPane, following links; Back, Forward and Contents buttons (design 5.3).
 */
public final class HelpWindow extends JFrame {

    private final JEditorPane pane = new JEditorPane();

    public HelpWindow() {
        super("Exam Scheduler Help");
        // TODO: pane.setEditable(false), hyperlink listener, buttons, layout
    }

    /** Shows a page, for example "index.html" or "file-formats.html". */
    public void showPage(String page) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }
}
