package edu.se302.examscheduler.model;

import java.util.Objects;

/** A student, identified only by its ID, for example {@code Std_ID_001} (design 3.1). */
public final class Student implements Comparable<Student> {

    private final String id;

    public Student(String id) {
        this.id = Objects.requireNonNull(id);
    }

    public String getId() {
        return id;
    }

    /** Two students are equal when their IDs are equal. */
    @Override
    public boolean equals(Object o) {
        return o instanceof Student other && id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    /** Students are sorted by ID. */
    @Override
    public int compareTo(Student other) {
        return id.compareTo(other.id);
    }

    @Override
    public String toString() {
        return id;
    }
}
