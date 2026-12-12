package edu.se302.examscheduler.io;

import java.nio.file.Path;
import java.util.List;

/**
 * One student ID per line. A first line starting with "ALL OF THE" (any case) is a title
 * and is skipped. Checks C1-C4. (design 3.2.1, 3.2.2)
 */
public final class StudentFileParser implements FileParser<List<String>> {

    @Override
    public List<String> parse(Path file, ImportReport report) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }
}
