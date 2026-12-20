package edu.se302.examscheduler.io;

import java.util.*;
public final class ImportReport {
    private final List<ImportMessage> messages = new ArrayList<>();
    public void error(String file, int line, String text) { messages.add(new ImportMessage(Severity.ERROR,file,line,text)); }
    public void warning(String file, int line, String text) { messages.add(new ImportMessage(Severity.WARNING,file,line,text)); }
    public boolean hasErrors() { return getErrorCount() > 0; }
    public List<ImportMessage> getMessages() { return List.copyOf(messages); }
    public int getErrorCount() { return (int) messages.stream().filter(m -> m.severity()==Severity.ERROR).count(); }
    public int getWarningCount() { return (int) messages.stream().filter(m -> m.severity()==Severity.WARNING).count(); }
}
