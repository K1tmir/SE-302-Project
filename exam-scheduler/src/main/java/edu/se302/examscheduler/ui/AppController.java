package edu.se302.examscheduler.ui;

import edu.se302.examscheduler.io.DataImporter;
import edu.se302.examscheduler.io.ImportFiles;
import edu.se302.examscheduler.model.ExamPeriod;

/**
 * Connects user actions to the io and scheduler packages and updates AppState. The only class
 * that calls DataImporter and ExamScheduler (design 3.4). Also remembers the last files and
 * period with java.util.prefs.Preferences (design 2).
 */
public final class AppController {

    private final AppState state;
    private final DataImporter importer = new DataImporter();
    private GenerateWorker worker;
    private MainWindow mainWindow;

    public AppController(AppState state) {
        this.state = state;
    }

    /** Owner window for the dialogs. */
    public void setMainWindow(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
    }

    /** On errors shows ImportReportDialog and keeps the previous data. */
    public void importFiles(ImportFiles files) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /** Imports the last four files again. */
    public void reloadFiles() {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /** Clears the schedule, sets busy and starts a GenerateWorker with a ProgressDialog. */
    public void generate(ExamPeriod period) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    public void cancelGeneration() {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /** Runs PeriodAdvisor in the background (called from NoSolutionDialog). */
    public void findMinimumDays() {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /** Opens the help window at the page, for example "file-formats.html". */
    public void openHelp(String page) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /** Called by GenerateWorker.done() on the event thread. */
    void generationFinished(edu.se302.examscheduler.scheduler.ScheduleResult result) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }
}
