package edu.se302.examscheduler.io;

import java.nio.file.Path;
import java.util.List;
public final class StudentFileParser implements FileParser<List<String>> {
    public List<String> parse(Path file, ImportReport report) { return ParserSupport.ids(file,"Students","C3","C4",report); }
}
