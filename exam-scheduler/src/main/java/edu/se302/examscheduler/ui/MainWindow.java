package edu.se302.examscheduler.ui;

import edu.se302.examscheduler.model.DataSet;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JTabbedPane;
import javax.swing.JToolBar;
import javax.swing.KeyStroke;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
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

    private final Action importAction = createAction("Import Files...",
            "Choose the four input files and import them", e -> openImportDialog());
    private final Action reloadAction = createAction("Reload Files",
            "Import the last four files again", e -> reloadFiles());
    private final Action generateAction = createAction("Generate",
            "Generate a schedule for the exam period", e -> generate());
    private final Action helpAction = createAction("Help Contents",
            "Open the help window", e -> openHelp("index.html"));

    public MainWindow(AppState state, AppController controller) {
        super("Exam Scheduler");
        this.state = state;
        this.controller = controller;
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setSize(1100, 700);
        setLocationRelativeTo(null);

        tabs.addTab("By Classroom", views[0]);
        tabs.addTab("By Student", views[1]);
        tabs.addTab("By Course", views[2]);
        tabs.addTab("By Day", views[3]);
        setJMenuBar(createMenuBar());
        statusBar.setBorder(BorderFactory.createEmptyBorder(3, 6, 3, 6));

        periodPanel.connect(generateAction, controller::setPeriod);
        if (state.getPeriod() != null) {
            periodPanel.setPeriod(state.getPeriod());
        }

        add(createToolBar(), BorderLayout.NORTH);
        add(periodPanel, BorderLayout.WEST);
        add(tabs, BorderLayout.CENTER);
        add(statusBar, BorderLayout.SOUTH);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                closeWindow();
            }
        });
        state.addListener(this::onStateChanged);
        updateActions();
        updateStatus();
    }

    /** File (Import Ctrl+O, Reload Ctrl+R, Exit), Schedule (Generate F5, Ctrl+1..4), Help (F1). */
    private JMenuBar createMenuBar() {
        importAction.putValue(Action.ACCELERATOR_KEY,
                KeyStroke.getKeyStroke(KeyEvent.VK_O, InputEvent.CTRL_DOWN_MASK));
        reloadAction.putValue(Action.ACCELERATOR_KEY,
                KeyStroke.getKeyStroke(KeyEvent.VK_R, InputEvent.CTRL_DOWN_MASK));
        generateAction.putValue(Action.ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_F5, 0));
        helpAction.putValue(Action.ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_F1, 0));

        JMenu fileMenu = new JMenu("File");
        fileMenu.setMnemonic(KeyEvent.VK_F);
        fileMenu.add(importAction);
        fileMenu.add(reloadAction);
        fileMenu.addSeparator();
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.setToolTipText("Close the application");
        exitItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F4, InputEvent.ALT_DOWN_MASK));
        exitItem.addActionListener(e -> dispatchEvent(new WindowEvent(this, WindowEvent.WINDOW_CLOSING)));
        fileMenu.add(exitItem);

        JMenu scheduleMenu = new JMenu("Schedule");
        scheduleMenu.setMnemonic(KeyEvent.VK_S);
        scheduleMenu.add(generateAction);
        scheduleMenu.addSeparator();
        for (int i = 0; i < views.length; i++) {
            int index = i;
            String title = tabs.getTitleAt(index);
            JMenuItem item = new JMenuItem(title);
            item.setToolTipText("Show the schedule " + title.toLowerCase());
            item.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_1 + index, InputEvent.CTRL_DOWN_MASK));
            item.addActionListener(e -> tabs.setSelectedIndex(index));
            scheduleMenu.add(item);
        }

        JMenu helpMenu = new JMenu("Help");
        helpMenu.setMnemonic(KeyEvent.VK_H);
        helpMenu.add(helpAction);
        JMenuItem formatsItem = new JMenuItem("File Formats");
        formatsItem.setToolTipText("Show the format of the input files");
        formatsItem.addActionListener(e -> openHelp("file-formats.html"));
        helpMenu.add(formatsItem);
        helpMenu.addSeparator();
        JMenuItem aboutItem = new JMenuItem("About Exam Scheduler");
        aboutItem.setToolTipText("Version, team and course information");
        aboutItem.addActionListener(e -> new AboutDialog(this).setVisible(true));
        helpMenu.add(aboutItem);

        JMenuBar menuBar = new JMenuBar();
        menuBar.add(fileMenu);
        menuBar.add(scheduleMenu);
        menuBar.add(helpMenu);
        return menuBar;
    }

    /** Import, Reload, Generate and Help buttons with tool tips. */
    private JToolBar createToolBar() {
        JToolBar toolBar = new JToolBar();
        toolBar.setFloatable(false);
        toolBar.add(toolBarButton(importAction, "Import"));
        toolBar.add(toolBarButton(reloadAction, "Reload"));
        toolBar.add(toolBarButton(generateAction, "Generate"));
        toolBar.add(toolBarButton(helpAction, "Help"));
        return toolBar;
    }

    private void onStateChanged(PropertyChangeEvent event) {
        switch (event.getPropertyName()) {
            case "schedule" -> {
                for (ScheduleView view : views) {
                    view.refresh(state.getSchedule(), state.getDataSet());
                }
                updateStatus();
            }
            case "phase", "files" -> {
                updateActions();
                updateStatus();
            }
            case "period" -> {
                periodPanel.setPeriod(state.getPeriod());
                if (state.getDataSet() != null) {
                    statusBar.setText("The exam period has changed. Press Generate to create a new schedule.");
                }
            }
            default -> {
            }
        }
    }

    private void updateActions() {
        Phase phase = state.getPhase();
        boolean notBusy = phase != Phase.BUSY;
        importAction.setEnabled(notBusy);
        reloadAction.setEnabled(notBusy && state.getFiles() != null && state.getDataSet() != null);
        generateAction.setEnabled(phase == Phase.DATA_LOADED || phase == Phase.SCHEDULED);
        for (Component component : periodPanel.getComponents()) {
            // the Generate Schedule button follows generateAction
            if (!(component instanceof JButton)) {
                component.setEnabled(notBusy);
            }
        }
    }

    private void updateStatus() {
        DataSet data = state.getDataSet();
        switch (state.getPhase()) {
            case EMPTY -> statusBar.setText("No data loaded. Use File > Import Files... to start.");
            case BUSY -> statusBar.setText("Generating schedule...");
            case DATA_LOADED -> statusBar.setText(dataText(data) + "  Press Generate to create a schedule.");
            case SCHEDULED -> statusBar.setText(dataText(data) + "  Schedule: "
                    + state.getSchedule().getExams().size() + " exams in "
                    + state.getSchedule().getPeriod().getDays() + " days.");
        }
    }

    private String dataText(DataSet data) {
        return "Students: " + data.getStudents().size()
                + "   Courses: " + data.getCourses().size()
                + "   Classrooms: " + data.getClassrooms().size()
                + "   Total seats: " + data.getTotalCapacity() + ".";
    }

    private void openImportDialog() {
        new ImportDialog(this, controller, state.getFiles()).setVisible(true);
    }

    private void reloadFiles() {
        controller.reloadFiles();
    }

    private void openHelp(String page) {
        controller.openHelp(page);
    }

    private void generate() {
        controller.generate(periodPanel.getPeriod());
    }

    private void closeWindow() {
        if (state.isBusy()) {
            int answer = JOptionPane.showConfirmDialog(this,
                    "A schedule is being generated. Do you want to stop it and exit?",
                    "Exit", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
            if (answer != JOptionPane.YES_OPTION) {
                return;
            }
            controller.cancelGeneration();
        }
        dispose();
        // the help window has no owner and would keep the application running
        System.exit(0);
    }

    private static Action createAction(String name, String toolTip, ActionListener listener) {
        Action action = new AbstractAction(name) {
            @Override
            public void actionPerformed(ActionEvent e) {
                listener.actionPerformed(e);
            }
        };
        action.putValue(Action.SHORT_DESCRIPTION, toolTip);
        return action;
    }

    private static JButton toolBarButton(Action action, String text) {
        JButton button = new JButton(action);
        button.setText(text);
        button.setFocusable(false);
        return button;
    }
}
