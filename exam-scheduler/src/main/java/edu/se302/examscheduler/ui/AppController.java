package edu.se302.examscheduler.ui;

import edu.se302.examscheduler.io.DataImporter;
import edu.se302.examscheduler.io.ImportFiles;
import edu.se302.examscheduler.io.ImportOutcome;
import edu.se302.examscheduler.model.DataSet;
import edu.se302.examscheduler.model.ExamPeriod;
import edu.se302.examscheduler.scheduler.ExamScheduler;
import edu.se302.examscheduler.scheduler.PeriodAdvisor;
import edu.se302.examscheduler.scheduler.ScheduleResult;
import edu.se302.examscheduler.scheduler.SchedulerOptions;
import edu.se302.examscheduler.scheduler.Status;

import javax.swing.JOptionPane;
import javax.swing.SwingWorker;
import java.awt.KeyboardFocusManager;
import java.awt.Window;
import java.nio.file.Path;
import java.util.OptionalInt;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.prefs.Preferences;

/**
 * Connects user actions to the io and scheduler packages and updates AppState. The only class
 * that calls DataImporter and ExamScheduler (design 3.4). Also remembers the last files and
 * period with java.util.prefs.Preferences (design 2).
 */
public final class AppController {

    private static final int MAX_DAYS = 60;

    private final AppState state;
    private final DataImporter importer = new DataImporter();
    private final Preferences prefs = Preferences.userNodeForPackage(AppController.class);
    private GenerateWorker worker;
    private MainWindow mainWindow;
    private ProgressDialog progressDialog;
    private HelpWindow helpWindow;

    public AppController(AppState state) {
        this.state = state;
        loadLastFiles();
        loadLastPeriod();
    }

    /** Owner window for the dialogs. */
    public void setMainWindow(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
    }

    /** On errors shows ImportReportDialog and keeps the previous data. Returns true on success. */
    public boolean importFiles(ImportFiles files) {
        ImportOutcome outcome = importer.importData(files);
        if (!outcome.isSuccessful()) {
            new ImportReportDialog(dialogOwner(), outcome.getReport()).setVisible(true);
            return false;
        }
        state.setDataSet(outcome.getDataSet());
        state.setFiles(files);
        saveFiles(files);
        if (outcome.getReport().getWarningCount() > 0) {
            new ImportReportDialog(dialogOwner(), outcome.getReport()).setVisible(true);
        }
        return true;
    }

    /** A new number of days or slots clears the schedule, which was made for the old period (design 4.6). */
    public void setPeriod(ExamPeriod period) {
        if (!state.isBusy()) {
            state.setPeriod(period);
            prefs.putInt("days", period.getDays());
            prefs.putInt("slotsPerDay", period.getSlotsPerDay());
        }
    }

    /** Imports the last four files again. */
    public void reloadFiles() {
        if (state.getFiles() != null) {
            importFiles(state.getFiles());
        }
    }

    /** Clears the schedule, sets busy and starts a GenerateWorker with a ProgressDialog. */
    public void generate(ExamPeriod period) {
        if (state.getDataSet() == null || state.isBusy()) {
            return;
        }
        setPeriod(period);
        state.setBusy(true);

        ExamScheduler scheduler = new ExamScheduler(state.getDataSet(), period, new SchedulerOptions());
        worker = new GenerateWorker(scheduler, this);
        progressDialog = new ProgressDialog(mainWindow, this::cancelGeneration);
        worker.execute();
        progressDialog.setVisible(true);
    }

    public void cancelGeneration() {
        if (worker != null) {
            worker.cancelSearch();
        }
    }

    /**
     * Runs PeriodAdvisor in the background with a ProgressDialog, because trying up to 60 periods
     * can take minutes (called from NoSolutionDialog).
     */
    public void findMinimumDays() {
        ExamPeriod period = state.getPeriod();
        if (state.getDataSet() == null || period == null || state.isBusy()) {
            return;
        }
        DataSet data = state.getDataSet();
        int slotsPerDay = period.getSlotsPerDay();
        PeriodAdvisor advisor = new PeriodAdvisor();
        AtomicBoolean cancelled = new AtomicBoolean();
        state.setBusy(true);
        new SwingWorker<OptionalInt, Void>() {
            @Override
            protected OptionalInt doInBackground() {
                // the current number of days has just failed, so it is not tried again
                return advisor.suggestDays(data, slotsPerDay, period.getDays() + 1);
            }

            @Override
            protected void done() {
                progressDialog.dispose();
                progressDialog = null;
                state.setBusy(false);
                OptionalInt days;
                try {
                    days = get();
                } catch (InterruptedException | ExecutionException e) {
                    e.printStackTrace();
                    showError("The minimum number of days could not be found.");
                    return;
                }
                if (cancelled.get()) {
                    return;
                }
                if (days.isEmpty()) {
                    JOptionPane.showMessageDialog(mainWindow,
                            "No schedule was found for up to " + MAX_DAYS + " days with " + slotsPerDay
                                    + " time slots per day. You can change the period manually.",
                            "Find Minimum Days", JOptionPane.INFORMATION_MESSAGE);
                    return;
                }
                int answer = JOptionPane.showConfirmDialog(mainWindow,
                        "A schedule can be created with " + days.getAsInt() + " days and " + slotsPerDay
                                + " time slots per day. Generate it now?",
                        "Find Minimum Days", JOptionPane.YES_NO_OPTION);
                if (answer == JOptionPane.YES_OPTION) {
                    generate(new ExamPeriod(days.getAsInt(), slotsPerDay));
                }
            }
        }.execute();
        progressDialog = new ProgressDialog(mainWindow, () -> {
            cancelled.set(true);
            advisor.cancel();
        });
        progressDialog.setVisible(true);
    }

    /** Opens the help window at the page, for example "file-formats.html". */
    public void openHelp(String page) {
        if (helpWindow == null) {
            helpWindow = new HelpWindow();
        }
        helpWindow.showPage(page);
        helpWindow.setVisible(true);
        helpWindow.toFront();
    }

    /** Called by GenerateWorker.done() on the event thread. */
    void generationFinished(ScheduleResult result) {
        worker = null;
        if (progressDialog != null) {
            progressDialog.dispose();
            progressDialog = null;
        }
        state.setBusy(false);
        if (result == null) {
            showError("An error occurred while generating the schedule.");
        } else if (result.getStatus() == Status.SUCCESS) {
            state.setSchedule(result.getSchedule());
        } else if (result.getStatus() != Status.CANCELLED) {
            new NoSolutionDialog(mainWindow, result, state.getPeriod(), this).setVisible(true);
        }
    }

    private void loadLastFiles() {
        String students = prefs.get("students", null);
        String courses = prefs.get("courses", null);
        String attendance = prefs.get("attendance", null);
        String classrooms = prefs.get("classrooms", null);
        if (students != null && courses != null && attendance != null && classrooms != null) {
            state.setFiles(new ImportFiles(Path.of(students), Path.of(courses),
                    Path.of(attendance), Path.of(classrooms)));
        }
    }

    private void loadLastPeriod() {
        int days = prefs.getInt("days", 0);
        int slotsPerDay = prefs.getInt("slotsPerDay", 0);
        if (days > 0 && slotsPerDay > 0) {
            state.setPeriod(new ExamPeriod(days, slotsPerDay));
        }
    }

    private void saveFiles(ImportFiles files) {
        prefs.put("students", files.students().toString());
        prefs.put("courses", files.courses().toString());
        prefs.put("attendance", files.attendance().toString());
        prefs.put("classrooms", files.classrooms().toString());
    }

    // the import dialog may be open, so use the active window if there is one
    private Window dialogOwner() {
        Window active = KeyboardFocusManager.getCurrentKeyboardFocusManager().getActiveWindow();
        return active != null ? active : mainWindow;
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(mainWindow, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
