package edu.se302.examscheduler.io;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

/**
 * Reads a text file for the parsers (design 3.2): UTF-8 with a Windows-1252 fallback, removes a
 * UTF-8 byte order mark, splits at \r\n or \n, trims spaces and tabs at both ends of every
 * line, and numbers the lines from 1.
 */
public final class TextFileReader {

    private TextFileReader() {
    }

    /** @throws IOException if the file cannot be opened */
    public static List<Line> readLines(Path file) throws IOException {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }
}
