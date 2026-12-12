package edu.se302.examscheduler.scheduler;

import edu.se302.examscheduler.model.Schedule;

/** Result of ExamScheduler.schedule() (design 3.3). */
public final class ScheduleResult {

    private final Status status;
    private final Schedule schedule;
    private final String message;
    private final long elapsedMillis;

    /**
     * @param schedule the schedule for SUCCESS, otherwise null
     * @param message  explanation shown to the user (for example the failed feasibility check)
     */
    public ScheduleResult(Status status, Schedule schedule, String message, long elapsedMillis) {
        this.status = status;
        this.schedule = schedule;
        this.message = message;
        this.elapsedMillis = elapsedMillis;
    }

    public Status getStatus() {
        return status;
    }

    /** @return the schedule, only for SUCCESS */
    public Schedule getSchedule() {
        return schedule;
    }

    public String getMessage() {
        return message;
    }

    public long getElapsedMillis() {
        return elapsedMillis;
    }
}
