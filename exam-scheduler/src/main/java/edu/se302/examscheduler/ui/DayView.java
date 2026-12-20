package edu.se302.examscheduler.ui;

import edu.se302.examscheduler.model.Exam;

import javax.swing.table.TableModel;
import java.util.ArrayList;
import java.util.List;

/**
 * By Day view (design 4.5, Table 4). Selector: "All days" or one day. Columns Day, Slot, Course, Students, Classrooms; one row per
 * exam in time order. Built from getExamsOn.
 */
public final class DayView extends ScheduleView {

    public DayView() {
        super("Day:", "There are no exams on this day.");
    }

    @Override
    protected List<?> selectorItems() {
        List<DayItem> items = new ArrayList<>();
        for (int day = -1; day < schedule.getPeriod().getDays(); day++) {
            items.add(new DayItem(day));
        }
        return items;
    }

    @Override
    protected TableModel tableModel(Object item) {
        int selected = ((DayItem) item).day();
        List<Object[]> rows = new ArrayList<>();
        for (int day = 0; day < schedule.getPeriod().getDays(); day++) {
            if (selected == -1 || selected == day) {
                for (Exam exam : schedule.getExamsOn(day)) {
                    rows.add(new Object[] {day + 1, exam.getTimeSlot().getSlot() + 1, exam.getCourse().getCode(),
                            exam.getCourse().getSize(), roomNames(exam)});
                }
            }
        }
        return readOnlyModel(rows, "Day", "Slot", "Course", "Students", "Classrooms");
    }

    /** A selector item: one day (from 0), or all days when day is -1. */
    private record DayItem(int day) {
        @Override
        public String toString() {
            return day == -1 ? "All days" : "Day " + (day + 1);
        }
    }
}
