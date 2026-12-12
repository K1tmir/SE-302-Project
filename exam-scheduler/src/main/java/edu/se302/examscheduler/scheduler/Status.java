package edu.se302.examscheduler.scheduler;

/**
 * Outcome of a scheduling attempt. Only NO_SOLUTION proves that no schedule exists; TIME_LIMIT
 * and CANCELLED do not (design 4.3).
 */
public enum Status {
    SUCCESS,
    NO_SOLUTION,
    TIME_LIMIT,
    CANCELLED
}
