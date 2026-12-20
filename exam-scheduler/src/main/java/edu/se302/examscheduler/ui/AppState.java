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
        Phase oldPhase = getPhase();
        DataSet old = this.dataSet;
        this.dataSet = dataSet;
        clearSchedule();
        support.firePropertyChange("dataSet", old, dataSet);
        support.firePropertyChange("phase", oldPhase, getPhase());
    }

    /** Sets the period and clears the schedule. */
    public void setPeriod(ExamPeriod period) {
        Phase oldPhase = getPhase();
        ExamPeriod old = this.period;
        this.period = period;
        clearSchedule();
        // phase first, so that the status bar ends with the "period has changed" message
        support.firePropertyChange("phase", oldPhase, getPhase());
        support.firePropertyChange("period", old, period);
    }

    public void setSchedule(Schedule schedule) {
        Phase oldPhase = getPhase();
        Schedule old = this.schedule;
        this.schedule = schedule;
        support.firePropertyChange("schedule", old, schedule);
        support.firePropertyChange("phase", oldPhase, getPhase());
    }

    public void setFiles(ImportFiles files) {
        ImportFiles old = this.files;
        this.files = files;
        support.firePropertyChange("files", old, files);
    }

    public void setBusy(boolean busy) {
        Phase oldPhase = getPhase();
        boolean old = this.busy;
        this.busy = busy;
        support.firePropertyChange("busy", old, busy);
        support.firePropertyChange("phase", oldPhase, getPhase());
    }

    /** BUSY if busy, else SCHEDULED if there is a schedule, else DATA_LOADED if there is data, else EMPTY. */
    public Phase getPhase() {
        if (busy) {
            return Phase.BUSY;
        }
        if (schedule != null) {
            return Phase.SCHEDULED;
        }
        if (dataSet != null) {
            return Phase.DATA_LOADED;
        }
        return Phase.EMPTY;
    }

    private void clearSchedule() {
        if (schedule == null) {
            return;
        }
        Schedule old = this.schedule;
        this.schedule = null;
        support.firePropertyChange("schedule", old, null);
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
