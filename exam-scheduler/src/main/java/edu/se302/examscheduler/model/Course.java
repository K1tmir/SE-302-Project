package edu.se302.examscheduler.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/** A course with its code and its students in the order of the attendance file (design 3.1). */
public final class Course {

    private final String code;
    private final List<Student> students = new ArrayList<>();
    /** The same students as {@link #students}, for fast look-ups in addStudent and conflicts. */
    private final Set<Student> studentSet = new HashSet<>();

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
        Objects.requireNonNull(student);
        if (!studentSet.add(student)) {
            return false;
        }
        students.add(student);
        return true;
    }

    /** @return an unmodifiable view of the students */
    public List<Student> getStudents() {
        return Collections.unmodifiableList(students);
    }

    public int getSize() {
        return students.size();
    }

    public boolean hasStudents() {
        return !students.isEmpty();
    }

    /** @return true if the two courses share at least one student */
    public boolean isInConflictWith(Course other) {
        if (other == null || other == this) {
            return false;
        }
        // Go over the smaller course and look the students up in the larger one.
        Course small = getSize() <= other.getSize() ? this : other;
        Course large = small == this ? other : this;
        for (Student s : small.students) {
            if (large.studentSet.contains(s)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return code;
    }
}
