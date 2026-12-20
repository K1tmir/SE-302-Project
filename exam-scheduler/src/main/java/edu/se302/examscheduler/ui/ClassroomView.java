package edu.se302.examscheduler.ui;

import edu.se302.examscheduler.model.Classroom;
import edu.se302.examscheduler.model.Exam;
import edu.se302.examscheduler.model.ExamPeriod;
import edu.se302.examscheduler.model.RoomAllocation;
import edu.se302.examscheduler.model.TimeSlot;

import javax.swing.table.TableModel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * By Classroom view (design 4.5, Table 4). Selector: a classroom. A grid with one row per day and one column per slot; each cell shows
 * the course and the number of its students seated there, for example "CourseCode_07 (40)".
 * Built from getExamsIn.
 */
public final class ClassroomView extends ScheduleView {

    public ClassroomView() {
        super("Classroom:", "There are no exams.");
    }

    @Override
    protected List<?> selectorItems() {
        return data.getClassrooms();
    }

    @Override
    protected TableModel tableModel(Object item) {
        Classroom room = (Classroom) item;
        ExamPeriod period = schedule.getPeriod();
        String[] columns = new String[period.getSlotsPerDay() + 1];
        columns[0] = "Day";
        for (int slot = 1; slot < columns.length; slot++) {
            columns[slot] = "Slot " + slot;
        }
        List<Object[]> rows = new ArrayList<>();
        for (int day = 0; day < period.getDays(); day++) {
            Object[] row = new Object[columns.length];
            Arrays.fill(row, "");
            row[0] = day + 1;
            rows.add(row);
        }
        for (Exam exam : schedule.getExamsIn(room)) {
            TimeSlot time = exam.getTimeSlot();
            for (RoomAllocation allocation : exam.getAllocations()) {
                if (allocation.getClassroom() == room) {
                    rows.get(time.getDay())[time.getSlot() + 1] =
                            exam.getCourse().getCode() + " (" + allocation.getStudents().size() + ")";
                }
            }
        }
        return readOnlyModel(rows, columns);
    }
}
