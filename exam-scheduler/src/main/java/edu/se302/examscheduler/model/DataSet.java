package edu.se302.examscheduler.model;

import java.util.List;
import java.util.Map;

/**
 * Everything that was imported. The maps are LinkedHashMaps keyed by student ID, course code and
 * classroom name, so they keep the order of the files. Read-only after construction; a re-import
 * builds a new DataSet (design 3.1).
 */
public final class DataSet {

    private final Map<String, Student> students;
    private final Map<String, Course> courses;
    private final Map<String, Classroom> classrooms;

    public DataSet(Map<String, Student> students, Map<String, Course> courses,
                   Map<String, Classroom> classrooms) {
        // TODO: keep unmodifiable copies that preserve the order (LinkedHashMap)
        this.students = students;
        this.courses = courses;
        this.classrooms = classrooms;
    }

    public List<Student> getStudents() {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    public List<Course> getCourses() {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /** All accepted courses; every course has at least one student (check C12). */
    public List<Course> getSchedulableCourses() {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    public List<Classroom> getClassrooms() {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /** @return the courses that the student is enrolled in */
    public List<Course> getCoursesOf(Student student) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /** @return the sum of the capacities of all classrooms */
    public int getTotalCapacity() {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }
}
