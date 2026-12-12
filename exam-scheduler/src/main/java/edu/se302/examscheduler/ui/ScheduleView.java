package edu.se302.examscheduler.ui;

import edu.se302.examscheduler.model.DataSet;
import edu.se302.examscheduler.model.Schedule;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.table.TableModel;
import java.util.List;

/**
 * A selector at the top and a sortable, read-only table below it. Without a schedule the table is
 * hidden and emptyLabel shows "No schedule has been generated yet." (design 3.4, 4.5).
 */
public abstract class ScheduleView extends JPanel {

    protected final JComboBox<Object> selector = new JComboBox<>();
    protected final JTable table = new JTable();
    protected final JLabel emptyLabel = new JLabel("No schedule has been generated yet.");
    protected Schedule schedule;
    protected DataSet data;

    protected ScheduleView() {
        // TODO: layout; when the selection changes, table.setModel(tableModel(item)) with a TableRowSorter
    }

    /** Called when AppState gets a new schedule (null = no schedule). */
    public void refresh(Schedule schedule, DataSet data) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /** Items of the selector, for example the classrooms. */
    protected abstract List<?> selectorItems();

    /** Read-only table model (extends AbstractTableModel) for the selected item. */
    protected abstract TableModel tableModel(Object item);
}
