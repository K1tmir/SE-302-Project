package edu.se302.examscheduler.ui;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenuBar;
import javax.swing.JTabbedPane;
import javax.swing.JToolBar;
import java.beans.PropertyChangeEvent;

/**
 * Main window: menus (File, Schedule, Help), tool bar, period panel, the four view tabs and a
 * status bar. Enables actions according to AppState.getPhase() (design 3.4, 4.6, 5).
 */
public final class MainWindow extends JFrame {

    private final AppState state;
    private final AppController controller;
    private final PeriodPanel periodPanel = new PeriodPanel();
    private final JTabbedPane tabs = new JTabbedPane();
    private final ScheduleView[] views = {
        new ClassroomView(), new StudentView(), new CourseView(), new DayView()
    };
    private final JLabel statusBar = new JLabel(" ");

    public MainWindow(AppState state, AppController controller) {
        super("Exam Scheduler");
        this.state = state;
        this.controller = controller;
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1100, 700);
        setLocationRelativeTo(null);
        // TODO: setJMenuBar(createMenuBar()), add the tool bar, period panel, tabs and status bar,
        //       state.addListener(this::onStateChanged), confirm closing while generating
    }

    /** File (Import Ctrl+O, Reload Ctrl+R, Exit), Schedule (Generate F5, Ctrl+1..4), Help (F1). */
    private JMenuBar createMenuBar() {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /** Import, Reload, Generate and Help buttons with tool tips. */
    private JToolBar createToolBar() {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    private void onStateChanged(PropertyChangeEvent event) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }
}
