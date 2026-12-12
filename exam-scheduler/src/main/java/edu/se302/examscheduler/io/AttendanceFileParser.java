package edu.se302.examscheduler.io;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;

/**
 * Two lines per course: the course code, then the list of its students in square brackets,
 * separated by commas, each ID in single or double quotes. No title line. Returns course code to
 * student IDs. Checks C1, C2, C7, C11. (design 3.2.1, 3.2.2)
 */
public final class AttendanceFileParser implements FileParser<Map<String, List<String>>> {

    @Override
    public Map<String, List<String>> parse(Path file, ImportReport report) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }
}
