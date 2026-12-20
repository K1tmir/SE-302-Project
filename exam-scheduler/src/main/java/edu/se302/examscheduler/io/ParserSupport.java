package edu.se302.examscheduler.io;

import java.io.IOException;
import java.nio.file.Path;
import java.util.*;
final class ParserSupport {
    private ParserSupport() {}
    static String name(Path path, String fallback) { return path == null ? fallback : path.getFileName().toString(); }
    static List<Line> lines(Path path, String label, boolean header, ImportReport report) {
        String name = name(path,label);
        if (path == null) { report.error(name,0,"C1: No file selected."); return List.of(); }
        List<Line> raw;
        try { raw = TextFileReader.readLines(path); }
        catch (IOException | SecurityException e) { report.error(name,0,"C1: File cannot be read."); return List.of(); }
        List<Line> result = new ArrayList<>();
        for (Line line : raw) {
            if (header && line.number()==1 && line.text().toUpperCase(Locale.ROOT).startsWith("ALL OF THE")) continue;
            if (!line.text().isBlank()) result.add(line);
        }
        if (result.isEmpty()) report.error(name,0,"C2: File contains no data lines.");
        return result;
    }
    static List<String> ids(Path file, String label, String invalid, String duplicate, ImportReport report) {
        Set<String> ids = new LinkedHashSet<>();
        for (Line line : lines(file,label,true,report)) {
            String id = line.text();
            if (id.chars().anyMatch(c -> Character.isWhitespace(c) || ";,\"'[]".indexOf(c)>=0)) {
                report.error(name(file,label),line.number(),invalid+": Invalid identifier: "+id);
            } else if (!ids.add(id)) report.warning(name(file,label),line.number(),duplicate+": Duplicate identifier ignored: "+id);
        }
        return List.copyOf(ids);
    }
}
