package edu.se302.examscheduler.io;

import edu.se302.examscheduler.model.DataSet;

import java.util.List;
import java.util.Map;

/**
 * Runs the four parsers, cross-checks the files (C8-C10, C12) and builds a DataSet. If there is
 * at least one error, no DataSet is built and the previous data stays in use (design 3.2.2).
 */
public final class DataImporter {

    private final StudentFileParser studentParser = new StudentFileParser();
    private final CourseFileParser courseParser = new CourseFileParser();
    private final AttendanceFileParser attendanceParser = new AttendanceFileParser();
    private final ClassroomFileParser classroomParser = new ClassroomFileParser();

    public ImportOutcome importData(ImportFiles files) {
        // TODO: parse all four files, crossCheck, then buildDataSet if there are no errors
        throw new UnsupportedOperationException("TODO");
    }

    private void crossCheck(List<String> studentIds, List<String> courseCodes,
                            Map<String, List<String>> attendance, ImportReport report) {
        // TODO: C8 unknown course, C9 two lists for one course, C10 unknown student,
        //       C12 course without a list or with an empty list (error)
        throw new UnsupportedOperationException("TODO");
    }

    private DataSet buildDataSet(List<String> studentIds, List<String> courseCodes,
                                 Map<String, List<String>> attendance,
                                 Map<String, Integer> classrooms) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }
}
