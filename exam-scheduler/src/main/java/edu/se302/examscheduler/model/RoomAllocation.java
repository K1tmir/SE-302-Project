package edu.se302.examscheduler.model;

import java.util.List;

/** Which students of an exam sit in which classroom (design 3.1). */
public final class RoomAllocation {

    private final Classroom classroom;
    private final List<Student> students;

    public RoomAllocation(Classroom classroom, List<Student> students) {
        this.classroom = classroom;
        this.students = List.copyOf(students);
    }

    public Classroom getClassroom() {
        return classroom;
    }

    public List<Student> getStudents() {
        return students;
    }
}
