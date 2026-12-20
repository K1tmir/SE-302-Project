package edu.se302.examscheduler.scheduler;

// where a course is placed during the search: a slot number and room numbers
public record Placement(int slot, int[] rooms) {

    public Placement {
        rooms = rooms.clone();
    }

    @Override
    public int[] rooms() {
        return rooms.clone();
    }
}
