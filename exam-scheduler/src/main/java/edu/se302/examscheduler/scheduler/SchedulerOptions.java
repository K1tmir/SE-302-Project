package edu.se302.examscheduler.scheduler;

/** Options of one scheduling attempt. Immutable (design 3.3). */
public final class SchedulerOptions {

    public static final int DEFAULT_TIME_LIMIT_SECONDS = 60;

    private final int timeLimitSeconds;

    public SchedulerOptions() {
        this(DEFAULT_TIME_LIMIT_SECONDS);
    }

    private SchedulerOptions(int timeLimitSeconds) {
        this.timeLimitSeconds = timeLimitSeconds;
    }

    public int getTimeLimitSeconds() {
        return timeLimitSeconds;
    }

    /** @return a copy with the given time limit */
    public SchedulerOptions withTimeLimit(int seconds) {
        return new SchedulerOptions(seconds);
    }
}
