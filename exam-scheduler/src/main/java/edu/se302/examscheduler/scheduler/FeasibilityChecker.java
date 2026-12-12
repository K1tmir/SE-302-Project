package edu.se302.examscheduler.scheduler;

import edu.se302.examscheduler.model.DataSet;
import edu.se302.examscheduler.model.ExamPeriod;

import java.util.Optional;

/**
 * Proves quickly, without searching, that some inputs have no solution and explains why in a
 * sentence the user can understand (design 4.3.1).
 */
public final class FeasibilityChecker {

    /** @return the reason why no schedule exists, or empty if the checks pass */
    public Optional<String> check(DataSet data, ExamPeriod period, ConflictGraph graph) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /** A course has more students than the total capacity of all classrooms. */
    private Optional<String> checkCapacity(DataSet data) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /** A student has more exams than the period allows (at most two a day, none consecutive). */
    private Optional<String> checkStudentLoad(DataSet data, ExamPeriod period) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /** A group of mutually conflicting courses is larger than the number of usable slots. */
    private Optional<String> checkConflictingGroup(ExamPeriod period, ConflictGraph graph) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }
}
