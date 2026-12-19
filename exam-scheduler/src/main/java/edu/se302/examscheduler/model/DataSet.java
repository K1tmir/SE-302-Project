package edu.se302.examscheduler.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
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
    /** The courses of every student, in the order of the course file. Built once. */
    private final Map<Student, List<Course>> coursesOfStudent;

    public DataSet(Map<String, Student> students, Map<String, Course> courses,
                   Map<String, Classroom> classrooms) {
        this.students = Collections.unmodifiableMap(new LinkedHashMap<>(students));
        this.courses = Collections.unmodifiableMap(new LinkedHashMap<>(courses));
        this.classrooms = Collections.unmodifiableMap(new LinkedHashMap<>(classrooms));

        Map<Student, List<Course>> map = new LinkedHashMap<>();
        for (Course course : this.courses.values()) {
            for (Student student : course.getStudents()) {
                map.computeIfAbsent(student, s -> new ArrayList<>()).add(course);
            }
        }
        map.replaceAll((s, list) -> List.copyOf(list));
        this.coursesOfStudent = map;
    }

    public List<Student> getStudents() {
        return List.copyOf(students.values());
    }

    public List<Course> getCourses() {
        return List.copyOf(courses.values());
    }

    /** All accepted courses; every course has at least one student (check C12). */
    public List<Course> getSchedulableCourses() {
        List<Course> result = new ArrayList<>();
        for (Course course : courses.values()) {
            if (course.hasStudents()) {
                result.add(course);
            }
        }
        return List.copyOf(result);
    }

    public List<Classroom> getClassrooms() {
        return List.copyOf(classrooms.values());
    }

    /** @return the courses that the student is enrolled in */
    public List<Course> getCoursesOf(Student student) {
        return coursesOfStudent.getOrDefault(student, List.of());
    }

    /** @return the sum of the capacities of all classrooms */
    public int getTotalCapacity() {
        int total = 0;
        for (Classroom room : classrooms.values()) {
            total += room.getCapacity();
        }
        return total;
    }
}
