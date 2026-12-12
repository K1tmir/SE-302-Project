package edu.se302.examscheduler.ui;

import javax.swing.table.TableModel;
import java.util.List;

/**
 * By Classroom view (design 4.5, Table 4). Selector: a classroom. A grid with one row per day and one column per slot; each cell shows
 * the course and the number of its students seated there, for example "CourseCode_07 (40)".
 * Built from getExamsIn.
 */
public final class ClassroomView extends ScheduleView {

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
