package edu.se302.examscheduler.scheduler;

import edu.se302.examscheduler.model.Schedule;

// the result of one scheduling attempt
public final class ScheduleResult {

    private final Status status;
    private final Schedule schedule;
    private final String message;
    private final long elapsedMillis;

    // schedule is null unless the status is SUCCESS
    public ScheduleResult(Status status, Schedule schedule, String message, long elapsedMillis) {
        this.status = status;
        this.schedule = schedule;
        this.message = message;
        this.elapsedMillis = elapsedMillis;
    }

    public Status getStatus() {
        return status;
    }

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
