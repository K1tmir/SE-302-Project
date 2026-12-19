package edu.se302.examscheduler.model;

import java.util.Objects;

/** A classroom with a name and a positive capacity (design 3.1). */
public final class Classroom {

    private final String name;
    private final int capacity;

    public Classroom(String name, int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Capacity must be positive: " + capacity);
        }
        this.name = Objects.requireNonNull(name);
        this.capacity = capacity;
    }

    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    @Override
    public String toString() {
        return name;
    }
}
