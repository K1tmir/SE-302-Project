package edu.se302.examscheduler.scheduler;

import edu.se302.examscheduler.model.DataSet;
import edu.se302.examscheduler.model.Schedule;

import java.util.List;

/**
 * Checks a finished schedule again against every rule, using only the model classes, so a bug in
 * the search cannot go unnoticed. Also used by the unit tests (design 3.3).
 */
public final class ScheduleValidator {

    private ScheduleValidator() {
    }

    /** @return the rule violations found; empty if the schedule is valid */
    public static List<String> validate(Schedule schedule, DataSet data) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }
}
