package edu.se302.examscheduler.io;

import java.nio.file.Path;
import java.util.*;
public final class ClassroomFileParser implements FileParser<Map<String,Integer>> {
    public Map<String,Integer> parse(Path file, ImportReport report) {
        Map<String,Integer> rooms = new LinkedHashMap<>();
        Set<String> seen = new HashSet<>();
        String name = ParserSupport.name(file,"Classrooms");
        for (Line line : ParserSupport.lines(file,"Classrooms",true,report)) {
            int split = line.text().lastIndexOf(';');
            if (split < 0) { report.error(name,line.number(),"C13: Missing semicolon."); continue; }
            String room = line.text().substring(0,split).trim();
            String value = line.text().substring(split+1).trim();
            boolean valid = true;
            if (room.isEmpty()) { report.error(name,line.number(),"C13: Empty classroom name."); valid=false; }
            else if (!seen.add(room)) { report.error(name,line.number(),"C15: Duplicate classroom: "+room); valid=false; }
            int capacity=0;
            try { capacity=Integer.parseInt(value); if (capacity<1 || capacity>10000) throw new NumberFormatException(); }
            catch (NumberFormatException e) { report.error(name,line.number(),"C14: Capacity must be an integer from 1 to 10000."); valid=false; }
            if (valid) rooms.put(room,capacity);
        }
        return rooms;
    }
}
