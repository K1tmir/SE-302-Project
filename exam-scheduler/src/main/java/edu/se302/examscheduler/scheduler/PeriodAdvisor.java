package edu.se302.examscheduler.scheduler;

import edu.se302.examscheduler.model.DataSet;

import java.util.OptionalInt;

/**
 * "Find Minimum Days": tries day counts from fromDays (or a larger proven lower bound) up to 60,
 * 10 seconds per attempt, with the same slots per day (design 4.4).
 *
 * <p>Note: the design says the answer is a proven minimum only if every smaller candidate was
 * proved impossible, otherwise a feasible suggestion, and that the found schedule is applied
 * together with the period. The diagram only returns OptionalInt; the team may want a small
 * result class that also carries that flag and the schedule.
 */
public final class PeriodAdvisor {

    public OptionalInt suggestDays(DataSet data, int slotsPerDay, int fromDays) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }
}
