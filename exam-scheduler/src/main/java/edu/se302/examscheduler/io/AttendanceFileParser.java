package edu.se302.examscheduler.io;

import java.nio.file.Path;
import java.util.*;
public final class AttendanceFileParser implements FileParser<Map<String,List<String>>> {
    // Locations are retained for cross-file validation by DataImporter.
    private final List<Entry> entries = new ArrayList<>();
    record Entry(String course, int courseLine, int listLine, List<String> students) {}
    List<Entry> entries() { return List.copyOf(entries); }
    public Map<String,List<String>> parse(Path file, ImportReport report) {
        entries.clear();
        Map<String,List<String>> result = new LinkedHashMap<>();
        Set<String> seen = new HashSet<>();
        String name = ParserSupport.name(file,"Attendance");
        List<Line> lines = ParserSupport.lines(file,"Attendance",false,report);
        for (int i=0;i<lines.size();) {
            Line course = lines.get(i++);
            if (course.text().startsWith("[")) { report.error(name,course.number(),"C7: List without a course code."); continue; }
            boolean duplicate = !seen.add(course.text());
            if (duplicate) report.error(name,course.number(),"C9: Duplicate attendance list for "+course.text());
            if (i==lines.size() || !lines.get(i).text().startsWith("[")) {
                report.error(name,course.number(),"C7: Missing attendance list.");
                entries.add(new Entry(course.text(),course.number(),course.number(),List.of())); continue;
            }
            Line list = lines.get(i++);
            if (!list.text().endsWith("]")) { report.error(name,list.number(),"C7: List must end with ]."); entries.add(new Entry(course.text(),course.number(),list.number(),List.of())); continue; }
            Set<String> ids = new LinkedHashSet<>();
            for (String part : list.text().substring(1,list.text().length()-1).split(",",-1)) {
                String id=part.trim();
                if (id.length()>=2 && ((id.startsWith("'") && id.endsWith("'")) || (id.startsWith("\"") && id.endsWith("\"")))) id=id.substring(1,id.length()-1);
                if (id.isEmpty()) continue;
                if (!ids.add(id)) report.warning(name,list.number(),"C11: Duplicate student ignored: "+id);
            }
            List<String> students=List.copyOf(ids);
            entries.add(new Entry(course.text(),course.number(),list.number(),students));
            if (!duplicate) result.put(course.text(),students);
        }
        return result;
    }
}
