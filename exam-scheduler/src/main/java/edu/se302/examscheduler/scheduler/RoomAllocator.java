package edu.se302.examscheduler.scheduler;

import edu.se302.examscheduler.model.Classroom;
import edu.se302.examscheduler.model.Course;

import java.util.List;

/** Chooses the classrooms of a course in a time slot (design 4.3.3). */
public final class RoomAllocator {

    private final List<Classroom> rooms; // sorted by capacity

    public RoomAllocator(List<Classroom> rooms) {
        // TODO: sort by capacity, ties by name
        this.rooms = List.copyOf(rooms);
    }

    /**
     * Greedy choice: the smallest free room that fits; otherwise the largest free room, repeated.
     *
     * @return room indexes, or null if the free rooms do not have enough seats
     */
    public int[] allocate(Course course, int t, SearchState state) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * The greedy choice first, then every other inclusion-minimal subset of free rooms that seats
     * the course, in a deterministic order. Supersets of sufficient subsets are skipped. Must
     * check the deadline and cancellation while enumerating.
     */
    public Iterable<int[]> roomOptions(Course course, int t, SearchState state) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }
}
