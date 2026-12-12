package edu.se302.examscheduler.scheduler;

/** Thrown inside the search when the deadline passes or the user cancels (design 4.3.2). */
public class SearchStoppedException extends RuntimeException {

    private final Status status;

    /** @param status TIME_LIMIT or CANCELLED */
    public SearchStoppedException(Status status) {
        super(status.name());
        this.status = status;
    }

    public Status getStatus() {
        return status;
    }
}
