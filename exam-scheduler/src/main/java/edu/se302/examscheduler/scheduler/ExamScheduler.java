package edu.se302.examscheduler.scheduler;

import edu.se302.examscheduler.model.Course;
import edu.se302.examscheduler.model.DataSet;
import edu.se302.examscheduler.model.ExamPeriod;
import edu.se302.examscheduler.model.Schedule;

import java.util.List;

/**
 * Runs one scheduling attempt: feasibility checks, backtracking search with forward checking,
 * room allocation, building and validating the Schedule (design 3.3, 4.3).
 */
public final class ExamScheduler {

    private final DataSet data;
    private final ExamPeriod period;
    private final SchedulerOptions options;
    private ConflictGraph graph;
    private SearchState state;
    private RoomAllocator allocator;
    private long deadline;
    private volatile boolean cancelled;

    public ExamScheduler(DataSet data, ExamPeriod period, SchedulerOptions options) {
        this.data = data;
        this.period = period;
        this.options = options;
    }

    /** Never returns a schedule that ScheduleValidator rejects. */
    public ScheduleResult schedule() {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /** May be called from another thread (the Cancel button). */
    public void cancel() {
        cancelled = true;
    }

    /** @throws SearchStoppedException on deadline or cancellation */
    private boolean search() {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /** Slots where all students of the course can sit and the free rooms have enough seats. */
    private List<Integer> domainOf(Course course) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /** Smallest domain first; ties by higher degree, more students, then course code. */
    private Course selectCourse(List<Course> unplaced) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    private Schedule buildSchedule() {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }
}
