package edu.se302.examscheduler.io;

import edu.se302.examscheduler.model.*;
import java.util.*;
public final class DataImporter {
    private final StudentFileParser studentParser = new StudentFileParser();
    private final CourseFileParser courseParser = new CourseFileParser();
    private final AttendanceFileParser attendanceParser = new AttendanceFileParser();
    private final ClassroomFileParser classroomParser = new ClassroomFileParser();
    public ImportOutcome importData(ImportFiles files) {
        if (files==null) files=new ImportFiles(null,null,null,null);
        ImportReport report = new ImportReport();
        List<String> students=studentParser.parse(files.students(),report);
        List<String> courses=courseParser.parse(files.courses(),report);
        Map<String,List<String>> attendance=attendanceParser.parse(files.attendance(),report);
        Map<String,Integer> rooms=classroomParser.parse(files.classrooms(),report);
        crossCheck(students,courses,attendance,files,report);
        return new ImportOutcome(report.hasErrors()?null:buildDataSet(students,courses,attendance,rooms),report);
    }
    private void crossCheck(List<String> students,List<String> courses,Map<String,List<String>> attendance,ImportFiles files,ImportReport report) {
        Set<String> knownStudents=new HashSet<>(students), knownCourses=new HashSet<>(courses);
        String name=ParserSupport.name(files.attendance(),"Attendance");
        for (AttendanceFileParser.Entry entry: attendanceParser.entries()) {
            if (!knownCourses.contains(entry.course())) report.error(name,entry.courseLine(),"C8: Unknown course: "+entry.course());
            for (String id:entry.students()) if (!knownStudents.contains(id)) report.error(name,entry.listLine(),"C10: Unknown student: "+id);
        }
        for (String course:courses) if (attendance.getOrDefault(course,List.of()).isEmpty()) {
            int line=attendanceParser.entries().stream().filter(e->e.course().equals(course)).mapToInt(AttendanceFileParser.Entry::listLine).findFirst().orElse(0);
            report.error(name,line,"C12: Course has no enrolled students or attendance list: "+course);
        }
    }
    private DataSet buildDataSet(List<String> ids,List<String> codes,Map<String,List<String>> attendance,Map<String,Integer> rooms) {
        Map<String,Student> students=new LinkedHashMap<>();
        Map<String,Course> courses=new LinkedHashMap<>();
        Map<String,Classroom> classrooms=new LinkedHashMap<>();
        for(String id:ids) students.put(id,new Student(id));
        for(String code:codes) { Course course=new Course(code); for(String id:attendance.get(code)) course.addStudent(students.get(id)); courses.put(code,course); }
        rooms.forEach((name,capacity)->classrooms.put(name,new Classroom(name,capacity)));
        return new DataSet(students,courses,classrooms);
    }
}
