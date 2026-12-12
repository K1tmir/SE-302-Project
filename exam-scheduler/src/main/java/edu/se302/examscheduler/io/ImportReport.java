package edu.se302.examscheduler.io;

import java.util.ArrayList;
import java.util.List;

/** Collects every error and warning found while importing the files (design 3.2). */
public final class ImportReport {

    private final List<ImportMessage> messages = new ArrayList<>();

    public void error(String file, int line, String text) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    public void warning(String file, int line, String text) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    public boolean hasErrors() {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    public List<ImportMessage> getMessages() {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    public int getErrorCount() {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    public int getWarningCount() {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }
}
