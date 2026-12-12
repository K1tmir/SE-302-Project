package edu.se302.examscheduler.io;

import java.nio.file.Path;
import java.util.Map;

/**
 * "name;capacity" per line, split at the last semicolon; capacity is a whole number from 1
 * to 10000. A first line starting with "ALL OF THE" is a title and is skipped. Checks C1, C2,
 * C13-C15. (design 3.2.1, 3.2.2)
 */
public final class ClassroomFileParser implements FileParser<Map<String, Integer>> {

    @Override
    public Map<String, Integer> parse(Path file, ImportReport report) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }
}
