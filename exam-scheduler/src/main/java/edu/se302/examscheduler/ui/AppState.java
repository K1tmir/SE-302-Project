package edu.se302.examscheduler.ui;

import edu.se302.examscheduler.io.ImportFiles;
import edu.se302.examscheduler.model.DataSet;
import edu.se302.examscheduler.model.ExamPeriod;
import edu.se302.examscheduler.model.Schedule;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

/**
 * Model of the user interface: the current data, period, schedule and files. Notifies its
 * listeners when any of them changes (design 3.4).
 */
public final class AppState {

    private final PropertyChangeSupport support = new PropertyChangeSupport(this);
    private DataSet dataSet;
    private ExamPeriod period;
    private Schedule schedule;
    private ImportFiles files;
    private boolean busy;

    public void addListener(PropertyChangeListener listener) {
        support.addPropertyChangeListener(listener);
    }

    /** Replaces the data and clears the schedule. */
    public void setDataSet(DataSet dataSet) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /** Sets the period and clears the schedule. */
    public void setPeriod(ExamPeriod period) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    public void setSchedule(Schedule schedule) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    public void setFiles(ImportFiles files) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    public void setBusy(boolean busy) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /** BUSY if busy, else SCHEDULED if there is a schedule, else DATA_LOADED if there is data, else EMPTY. */
    public Phase getPhase() {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    public DataSet getDataSet() {
        return dataSet;
    }

    public ExamPeriod getPeriod() {
        return period;
    }

    public Schedule getSchedule() {
        return schedule;
    }

    public ImportFiles getFiles() {
        return files;
    }

    public boolean isBusy() {
        return busy;
    }
}
