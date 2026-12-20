package edu.se302.examscheduler.io;

/**
 * One problem found while importing. {@code line} is 0 when the message is about the whole file.
 * Shown as "file name, line n: text".
 */
public record ImportMessage(Severity severity, String fileName, int line, String text) {
    @Override
public String toString() {
    if (line <= 0) {
        return fileName + ": " + text;
    }

    return fileName + ", line " + line + ": " + text;
}
}
