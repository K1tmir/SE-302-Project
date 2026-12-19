package edu.se302.examscheduler.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

// a course and the students who take it
public final class Course {

    private final String code;
    private final List<Student> students = new ArrayList<>();
    // same students in a set, so searching is faster
    private final Set<Student> studentSet = new HashSet<>();

    public Course(String code) {
        this.code = Objects.requireNonNull(code);
    }

    public String getCode() {
        return code;
    }

    // returns false if the student is already in the course
    public boolean addStudent(Student student) {
        Objects.requireNonNull(student);
        if (!studentSet.add(student)) {
            return false;
        }
        students.add(student);
        return true;
    }

    public List<Student> getStudents() {
        return Collections.unmodifiableList(students);
    }

    public int getSize() {
        return students.size();
    }

    public boolean hasStudents() {
        return !students.isEmpty();
    }

    // check if the two courses have a common student
    public boolean isInConflictWith(Course other) {
        if (other == null || other == this) {
            return false;
        }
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
