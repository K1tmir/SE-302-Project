package edu.se302.examscheduler.io;

import java.nio.file.Path;

/**
 * Reads one input file. Every problem is written to the report with its line number and the
 * parser continues, so all mistakes in a file are reported in one go (design 3.2).
 *
 * @param <T> the parsed content of the file
 */
public interface FileParser<T> {

    T parse(Path file, ImportReport report);
}
