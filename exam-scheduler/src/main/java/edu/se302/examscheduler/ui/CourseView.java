package edu.se302.examscheduler.ui;

import javax.swing.table.TableModel;
import java.util.List;

/**
 * By Course view (design 4.5, Table 4). No selector (all courses). Columns Course, Students, Day, Slot, Classrooms; one row per
 * course.
 */
public final class CourseView extends ScheduleView {

    @Override
    protected List<?> selectorItems() {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    @Override
    protected TableModel tableModel(Object item) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }
}
