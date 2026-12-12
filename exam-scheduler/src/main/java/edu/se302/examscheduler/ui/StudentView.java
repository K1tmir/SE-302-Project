package edu.se302.examscheduler.ui;

import javax.swing.table.TableModel;
import java.util.List;

/**
 * By Student view (design 4.5, Table 4). Selector: a student; editable combo box that filters by the typed text. Columns Day, Slot,
 * Course, Classroom in time order; "This student has no exams." if empty. Built from getExamsOf.
 */
public final class StudentView extends ScheduleView {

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
