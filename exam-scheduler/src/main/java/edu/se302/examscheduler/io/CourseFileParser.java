package edu.se302.examscheduler.io;

import java.nio.file.Path;
import java.util.List;
public final class CourseFileParser implements FileParser<List<String>> {
    public List<String> parse(Path file, ImportReport report) { return ParserSupport.ids(file,"Courses","C5","C6",report); }
}
