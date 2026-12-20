package edu.se302.examscheduler;

import edu.se302.examscheduler.io.DataImporter;
import edu.se302.examscheduler.io.ImportFiles;
import edu.se302.examscheduler.io.ImportMessage;
import edu.se302.examscheduler.io.ImportOutcome;
import edu.se302.examscheduler.io.Severity;
import edu.se302.examscheduler.model.Course;
import edu.se302.examscheduler.model.DataSet;
import edu.se302.examscheduler.model.ExamPeriod;
import edu.se302.examscheduler.scheduler.ExamScheduler;
import edu.se302.examscheduler.scheduler.ScheduleResult;
import edu.se302.examscheduler.scheduler.ScheduleValidator;
import edu.se302.examscheduler.scheduler.SchedulerOptions;
import edu.se302.examscheduler.scheduler.Status;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Acceptance checks V1-V4 of the design document (section 8) with the customer's sample files. */
public class AcceptanceTest {

    /** Maven runs the tests in exam-scheduler; an IDE may run them in the repository root. */
    public static final Path SAMPLE = Files.isDirectory(Path.of("sample-data")) ? Path.of("sample-data")
            : Path.of("../sample-data");
    static final String[] FILES = {"AllStudents.csv", "AllCourses.csv", "AllAttendanceLists.csv",
        "AllClassroomsAndTheirCapacities.csv"};

    public static ImportOutcome importFrom(Path dir) {
        return new DataImporter().importData(new ImportFiles(dir.resolve(FILES[0]), dir.resolve(FILES[1]),
                dir.resolve(FILES[2]), dir.resolve(FILES[3])));
    }

    @Test
    void v1ImportsTheSampleFiles() {
        ImportOutcome outcome = importFrom(SAMPLE);

        assertTrue(outcome.isSuccessful());
        assertEquals(List.of(), outcome.getReport().getMessages());
        DataSet data = outcome.getDataSet();
        assertEquals(250, data.getStudents().size());
        assertEquals(20, data.getCourses().size());
        assertEquals(10, data.getClassrooms().size());
        assertEquals(800, data.getCourses().stream().mapToInt(Course::getSize).sum());
    }

    @Test
    void v2ReportsAnUnknownStudentWithFileAndLine(@TempDir Path dir) throws IOException {
        for (String name : FILES) {
            Files.copy(SAMPLE.resolve(name), dir.resolve(name));
        }
        Path attendance = dir.resolve("AllAttendanceLists.csv");
        Files.writeString(attendance, Files.readString(attendance).replaceFirst("Std_ID_170", "Std_ID_999"));

        ImportOutcome outcome = importFrom(dir);

        assertFalse(outcome.isSuccessful());
        assertNull(outcome.getDataSet());
        assertEquals(List.of(new ImportMessage(Severity.ERROR, "AllAttendanceLists.csv", 2,
                "C10: Unknown student: Std_ID_999")), outcome.getReport().getMessages());
    }

    @Test
    void v3FiveDaysAreProvedImpossible() {
        ScheduleResult result = new ExamScheduler(importFrom(SAMPLE).getDataSet(), new ExamPeriod(5, 4),
                new SchedulerOptions()).schedule();

        assertEquals(Status.NO_SOLUTION, result.getStatus());
        assertNull(result.getSchedule());
        assertTrue(result.getMessage().startsWith("20 courses share students with each other"), result.getMessage());
        assertTrue(result.getMessage().contains("at least 10 days are needed"), result.getMessage());
    }

    @Test
    void v4TenDaysGiveAValidScheduleWithAllExams() {
        DataSet data = importFrom(SAMPLE).getDataSet();

        ScheduleResult result = new ExamScheduler(data, new ExamPeriod(10, 4), new SchedulerOptions()).schedule();

        assertEquals(Status.SUCCESS, result.getStatus());
        assertEquals(20, result.getSchedule().getExams().size());
        assertEquals(List.of(), ScheduleValidator.validate(result.getSchedule(), data));
    }
}
