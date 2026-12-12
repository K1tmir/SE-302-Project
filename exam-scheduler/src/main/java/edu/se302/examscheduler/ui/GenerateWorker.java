package edu.se302.examscheduler.ui;

import edu.se302.examscheduler.scheduler.ExamScheduler;
import edu.se302.examscheduler.scheduler.ScheduleResult;

import javax.swing.SwingWorker;

/** Runs the scheduler on a background thread so the window stays responsive (design 4.2). */
public final class GenerateWorker extends SwingWorker<ScheduleResult, Void> {

    private final ExamScheduler scheduler;
    private final AppController controller;

    public GenerateWorker(ExamScheduler scheduler, AppController controller) {
        this.scheduler = scheduler;
        this.controller = controller;
    }

    public void cancelSearch() {
        scheduler.cancel();
    }

    @Override
    protected ScheduleResult doInBackground() {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /** On the event thread: pass the result to controller.generationFinished. */
    @Override
    protected void done() {
        // TODO
    }
}
