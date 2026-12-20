package edu.se302.examscheduler.ui;

import edu.se302.examscheduler.model.Exam;
import edu.se302.examscheduler.model.Student;
import edu.se302.examscheduler.model.TimeSlot;

import javax.swing.table.TableModel;
import java.util.ArrayList;
import java.util.List;

/**
 * By Student view (design 4.5, Table 4). Selector: a student. Columns Day, Slot, Course, Classroom
 * in time order; "This student has no exams." if empty. Built from getExamsOf.
 * Simplification: the design asks for an editable combo box that filters by the typed text; this
 * one is not editable, sorted by ID, and typing an ID quickly jumps to it.
 */
public final class StudentView extends ScheduleView {

    public StudentView() {
        super("Student:", "This student has no exams.");
    }

    @Override
    protected List<?> selectorItems() {
        return data.getStudents().stream().sorted().toList();
    }

    @Override
    protected TableModel tableModel(Object item) {
        Student student = (Student) item;
        List<Object[]> rows = new ArrayList<>();
        for (Exam exam : schedule.getExamsOf(student)) {
            TimeSlot time = exam.getTimeSlot();
            rows.add(new Object[] {time.getDay() + 1, time.getSlot() + 1, exam.getCourse().getCode(),
                    String.valueOf(exam.getClassroomOf(student))});
        }
        return readOnlyModel(rows, "Day", "Slot", "Course", "Classroom");
    }
}
