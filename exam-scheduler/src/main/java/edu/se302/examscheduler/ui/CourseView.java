package edu.se302.examscheduler.ui;

import edu.se302.examscheduler.model.Exam;
import edu.se302.examscheduler.model.TimeSlot;

import javax.swing.table.TableModel;
import java.util.ArrayList;
import java.util.List;

/**
 * By Course view (design 4.5, Table 4). No selector (all courses). Columns Course, Students, Day, Slot, Classrooms; one row per
 * course.
 */
public final class CourseView extends ScheduleView {

    public CourseView() {
        super(null, "There are no exams.");
    }

    @Override
    protected List<?> selectorItems() {
        return List.of();
    }

    @Override
    protected TableModel tableModel(Object item) {
        List<Object[]> rows = new ArrayList<>();
        for (Exam exam : schedule.getExams()) {
            TimeSlot time = exam.getTimeSlot();
            rows.add(new Object[] {exam.getCourse().getCode(), exam.getCourse().getSize(),
                    time.getDay() + 1, time.getSlot() + 1, roomNames(exam)});
        }
        return readOnlyModel(rows, "Course", "Students", "Day", "Slot", "Classrooms");
    }
}
