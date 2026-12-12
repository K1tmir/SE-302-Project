package edu.se302.examscheduler.ui;

import javax.swing.table.TableModel;
import java.util.List;

/**
 * By Day view (design 4.5, Table 4). Selector: "All days" or one day. Columns Day, Slot, Course, Students, Classrooms; one row per
 * exam in time order. Built from getExamsOn.
 */
public final class DayView extends ScheduleView {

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
