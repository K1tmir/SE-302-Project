package edu.se302.examscheduler.ui;

import edu.se302.examscheduler.model.Classroom;
import edu.se302.examscheduler.model.DataSet;
import edu.se302.examscheduler.model.Exam;
import edu.se302.examscheduler.model.Schedule;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.FlowLayout;
import java.util.List;
import java.util.stream.Collectors;

/**
 * A selector at the top and a sortable, read-only table below it. Without a schedule the table is
 * hidden and emptyLabel shows "No schedule has been generated yet." (design 3.4, 4.5).
 */
public abstract class ScheduleView extends JPanel {

    private static final String NO_SCHEDULE = "No schedule has been generated yet.";

    protected final JComboBox<Object> selector = new JComboBox<>();
    protected final JTable table = sortableTable();
    protected final JLabel emptyLabel = new JLabel(NO_SCHEDULE, SwingConstants.CENTER);
    protected Schedule schedule;
    protected DataSet data;

    private final JPanel selectorRow = new JPanel(new FlowLayout(FlowLayout.LEFT));
    private final CardLayout cards = new CardLayout();
    private final JPanel center = new JPanel(cards);
    private final String noRowsText;
    private Object lastItem;

    /**
     * @param selectorName label of the selector, or null for a view without one
     * @param noRowsText   shown instead of a table without rows
     */
    protected ScheduleView(String selectorName, String noRowsText) {
        super(new BorderLayout());
        this.noRowsText = noRowsText;
        center.add(emptyLabel, "empty");
        center.add(new JScrollPane(table), "table");
        add(center, BorderLayout.CENTER);
        if (selectorName != null) {
            JLabel label = new JLabel(selectorName);
            label.setLabelFor(selector);
            selectorRow.add(label);
            selectorRow.add(selector);
            add(selectorRow, BorderLayout.NORTH);
        }
        selectorRow.setVisible(false);
        selector.setMaximumRowCount(20);
        selector.addActionListener(e -> showSelected());
    }

    /** Called when AppState gets a new schedule (null = no schedule). */
    public void refresh(Schedule schedule, DataSet data) {
        if (this.schedule != null) {
            // Generate clears the schedule first, so the item is kept until the new schedule comes
            lastItem = selector.getSelectedItem();
        }
        this.schedule = schedule;
        this.data = data;
        DefaultComboBoxModel<Object> items = new DefaultComboBoxModel<>(
                schedule == null ? new Object[0] : selectorItems().toArray());
        int index = items.getIndexOf(lastItem);
        if (index >= 0) {
            // the equal item of the new list, because new data has new objects
            items.setSelectedItem(items.getElementAt(index));
        }
        selector.setModel(items);
        selectorRow.setVisible(schedule != null);
        showSelected();
    }

    /** Items of the selector, for example the classrooms. */
    protected abstract List<?> selectorItems();

    /** Read-only table model (extends AbstractTableModel) for the selected item. */
    protected abstract TableModel tableModel(Object item);

    private void showSelected() {
        if (schedule == null) {
            showText(NO_SCHEDULE);
            return;
        }
        TableModel model = tableModel(selector.getSelectedItem());
        table.setModel(model);
        if (model.getRowCount() == 0) {
            showText(noRowsText);
        } else {
            cards.show(center, "table");
        }
    }

    private void showText(String text) {
        emptyLabel.setText(text);
        cards.show(center, "empty");
    }

    /** A table that sorts by the clicked column and shows numbers centered. */
    static JTable sortableTable() {
        JTable table = new JTable();
        table.setAutoCreateRowSorter(true);
        table.setFillsViewportHeight(true);
        DefaultTableCellRenderer centered = new DefaultTableCellRenderer();
        centered.setHorizontalAlignment(SwingConstants.CENTER);
        table.setDefaultRenderer(Integer.class, centered);
        return table;
    }

    /** A read-only table model; a column whose first value is a number sorts as numbers. */
    static TableModel readOnlyModel(List<Object[]> rows, String... columns) {
        return new DefaultTableModel(rows.toArray(new Object[0][]), columns) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }

            @Override
            public Class<?> getColumnClass(int column) {
                Object first = getRowCount() == 0 ? null : getValueAt(0, column);
                return first == null ? Object.class : first.getClass();
            }
        };
    }

    /** All rooms of an exam, for example "Classroom_01, Classroom_02". */
    static String roomNames(Exam exam) {
        return exam.getClassrooms().stream().map(Classroom::getName).collect(Collectors.joining(", "));
    }
}
