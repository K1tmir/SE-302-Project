package edu.se302.examscheduler.ui;

import javax.swing.JButton;
import javax.swing.JEditorPane;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JToolBar;
import javax.swing.event.HyperlinkEvent;
import java.awt.BorderLayout;
import java.awt.Dialog;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/**
 * Non-modal help window that shows the HTML pages in /help/ inside the JAR with a non-editable
 * JEditorPane, following links; Back, Forward and Contents buttons (design 5.3).
 */
public final class HelpWindow extends JFrame {

    private final JEditorPane pane = new JEditorPane();
    private final JButton backButton = new JButton("Back");
    private final JButton forwardButton = new JButton("Forward");
    private final List<URL> history = new ArrayList<>();
    private int position = -1;

    public HelpWindow() {
        super("Exam Scheduler Help");
        // stays usable while a modal dialog, for example Import Files, is open
        setModalExclusionType(Dialog.ModalExclusionType.APPLICATION_EXCLUDE);
        pane.setEditable(false);
        pane.addHyperlinkListener(e -> {
            if (e.getEventType() == HyperlinkEvent.EventType.ACTIVATED) {
                open(e.getURL());
            }
        });
        backButton.setToolTipText("Show the previous page");
        backButton.setEnabled(false);
        backButton.addActionListener(e -> go(position - 1));
        forwardButton.setToolTipText("Show the next page");
        forwardButton.setEnabled(false);
        forwardButton.addActionListener(e -> go(position + 1));
        JButton contents = new JButton("Contents");
        contents.setToolTipText("Show the list of help pages");
        contents.addActionListener(e -> showPage("index.html"));
        JToolBar toolBar = new JToolBar();
        toolBar.setFloatable(false);
        toolBar.add(backButton);
        toolBar.add(forwardButton);
        toolBar.add(contents);
        add(toolBar, BorderLayout.NORTH);
        add(new JScrollPane(pane), BorderLayout.CENTER);
        setSize(720, 560);
        setLocationByPlatform(true);
    }

    /** Shows a page, for example "index.html" or "file-formats.html". */
    public void showPage(String page) {
        // a resource URL also works inside the JAR, and relative links resolve against it
        URL url = HelpWindow.class.getResource("/help/" + page);
        if (url == null) {
            pane.setText("The help page " + page + " was not found.");
        } else {
            open(url);
        }
    }

    private void open(URL url) {
        if (position >= 0 && history.get(position).toString().equals(url.toString())) {
            return;
        }
        history.subList(position + 1, history.size()).clear();
        history.add(url);
        go(history.size() - 1);
    }

    private void go(int index) {
        position = index;
        try {
            pane.setPage(history.get(index));
        } catch (IOException e) {
            pane.setText("The help page could not be opened: " + e.getMessage());
        }
        backButton.setEnabled(position > 0);
        forwardButton.setEnabled(position < history.size() - 1);
    }
}
