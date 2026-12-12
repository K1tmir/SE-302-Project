package edu.se302.examscheduler.io;

import java.nio.file.Path;
import java.util.List;

/**
 * One course code per line. A first line starting with "ALL OF THE" (any case) is a title
 * and is skipped. Checks C1, C2, C5, C6. (design 3.2.1, 3.2.2)
 */
public final class CourseFileParser implements FileParser<List<String>> {

    @Override
    public List<String> parse(Path file, ImportReport report) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }
}
