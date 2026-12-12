package edu.se302.examscheduler.io;

import edu.se302.examscheduler.model.DataSet;

/** The result of an import: a DataSet (null if there were errors) and the report. */
public final class ImportOutcome {

    private final DataSet dataSet;
    private final ImportReport report;

    public ImportOutcome(DataSet dataSet, ImportReport report) {
        this.dataSet = dataSet;
        this.report = report;
    }

    /** @return the imported data, or null if the import had errors */
    public DataSet getDataSet() {
        return dataSet;
    }

    public ImportReport getReport() {
        return report;
    }

    public boolean isSuccessful() {
        return dataSet != null;
    }
}
