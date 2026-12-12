package edu.se302.examscheduler.scheduler;

/** Where a course is placed during the search: a slot index and room indexes (design 3.3). */
public record Placement(int slot, int[] rooms) {
}
