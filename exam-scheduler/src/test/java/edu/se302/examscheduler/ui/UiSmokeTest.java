package edu.se302.examscheduler.ui;

import edu.se302.examscheduler.io.DataImporter;
import edu.se302.examscheduler.io.ImportFiles;
import edu.se302.examscheduler.io.ImportReport;
import edu.se302.examscheduler.model.DataSet;
import edu.se302.examscheduler.model.ExamPeriod;
import edu.se302.examscheduler.model.Schedule;
import edu.se302.examscheduler.scheduler.ExamScheduler;
import edu.se302.examscheduler.scheduler.ScheduleResult;
import edu.se302.examscheduler.scheduler.SchedulerOptions;
import edu.se302.examscheduler.scheduler.Status;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import javax.swing.SwingUtilities;
import java.awt.GraphicsEnvironment;
import java.awt.Window;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assumptions.assumeFalse;

/**
 * The four views with the 10 x 4 schedule of the sample data (V9). Panels work without a screen;
 * the windows are only built when there is one.
 */
class UiSmokeTest {

    private static DataSet data;
    private static Schedule schedule;

    @BeforeAll
    static void scheduleSampleData() {
        Path d = Path.of("../sample-data");
        data = new DataImporter().importData(new ImportFiles(d.resolve("AllStudents.csv"),
                d.resolve("AllCourses.csv"), d.resolve("AllAttendanceLists.csv"),
                d.resolve("AllClassroomsAndTheirCapacities.csv"))).getDataSet();
        schedule = new ExamScheduler(data, new ExamPeriod(10, 4), new SchedulerOptions()).schedule().getSchedule();
    }

    @Test
    void everyViewShowsAllEnrolments() throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            ClassroomView classrooms = new ClassroomView();
            classrooms.refresh(schedule, data);
            int seated = 0;
            for (int i = 0; i < classrooms.selector.getItemCount(); i++) {
                classrooms.selector.setSelectedIndex(i);
                assertEquals(10, classrooms.table.getRowCount());
                assertEquals(5, classrooms.table.getColumnCount());
                for (int row = 0; row < 10; row++) {
                    for (int column = 1; column < 5; column++) {
                        String cell = (String) classrooms.table.getValueAt(row, column);
                        if (!cell.isEmpty()) {
                            seated += Integer.parseInt(cell.replaceAll(".*\\((\\d+)\\)", "$1"));
                        }
                    }
                }
            }
            assertEquals(800, seated);

            StudentView students = new StudentView();
            students.refresh(schedule, data);
            assertEquals(250, students.selector.getItemCount());
            int exams = 0;
            int withoutExams = 0;
            for (int i = 0; i < students.selector.getItemCount(); i++) {
                students.selector.setSelectedIndex(i);
                exams += students.table.getRowCount();
                if (students.table.getRowCount() == 0) {
                    withoutExams++;
                    assertTrue(students.emptyLabel.isVisible());
                    assertEquals("This student has no exams.", students.emptyLabel.getText());
                }
            }
            assertEquals(800, exams);
            assertEquals(11, withoutExams);

            CourseView courses = new CourseView();
            courses.refresh(schedule, data);
            assertEquals(20, courses.table.getRowCount());
            int enrolments = 0;
            for (int row = 0; row < 20; row++) {
                enrolments += (Integer) courses.table.getValueAt(row, 1);
            }
            assertEquals(800, enrolments);

            DayView days = new DayView();
            days.refresh(schedule, data);
            assertEquals(11, days.selector.getItemCount());
            assertEquals("All days", days.selector.getSelectedItem().toString());
            assertEquals(20, days.table.getRowCount());
            days.refresh(null, data);
            assertTrue(days.emptyLabel.isVisible());
            assertEquals("No schedule has been generated yet.", days.emptyLabel.getText());
        });
    }

    @Test
    void periodPanelStartsWithFiveDaysAndFourSlots() throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            ExamPeriod period = new PeriodPanel().getPeriod();
            assertEquals(5, period.getDays());
            assertEquals(4, period.getSlotsPerDay());
        });
    }

    @Test
    void windowsCanBeBuilt() throws Exception {
        assumeFalse(GraphicsEnvironment.isHeadless());
        SwingUtilities.invokeAndWait(() -> {
            AppState state = new AppState();
            AppController controller = new AppController(state);
            MainWindow window = new MainWindow(state, controller);
            controller.setMainWindow(window);
            List<Window> windows = List.of(window, new ImportDialog(window, controller, null),
                    new ProgressDialog(window, () -> { }),
                    new NoSolutionDialog(window, new ScheduleResult(Status.TIME_LIMIT, null, null, 0),
                            new ExamPeriod(5, 4), controller),
                    new ImportReportDialog(window, new ImportReport()), new AboutDialog(window), new HelpWindow());
            windows.forEach(Window::dispose);
        });
    }
}
