package edu.se302.examscheduler.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** A course with its code and its students in the order of the attendance file (design 3.1). */
public final class Course {

    private final String code;
    private final List<Student> students = new ArrayList<>();

    public Course(String code) {
        this.code = Objects.requireNonNull(code);
    }

    public String getCode() {
        return code;
    }

    /**
     * Adds a student to the end of the list.
     *
     * @return false and does nothing if the student is already in the list
     */
    public boolean addStudent(Student student) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /** @return an unmodifiable view of the students */
    public List<Student> getStudents() {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    public int getSize() {
        return students.size();
    }

    public boolean hasStudents() {
        return !students.isEmpty();
    }

    /** @return true if the two courses share at least one student */
    public boolean isInConflictWith(Course other) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    @Override
    public String toString() {
        return code;
    }
}
