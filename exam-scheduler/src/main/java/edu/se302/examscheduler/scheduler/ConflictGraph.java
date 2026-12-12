package edu.se302.examscheduler.scheduler;

import edu.se302.examscheduler.model.Course;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * One node per schedulable course and an edge between two courses that share a student. Built
 * once per attempt by going over every student's courses (design 3.3).
 */
public final class ConflictGraph {

    private final List<Course> courses;
    private final Map<Course, Set<Course>> neighbours;

    public ConflictGraph(List<Course> courses) {
        // TODO: build the neighbour sets
        this.courses = List.copyOf(courses);
        this.neighbours = Map.of();
    }

    public List<Course> getCourses() {
        return courses;
    }

    public boolean conflict(Course a, Course b) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /** @return the number of courses that share a student with the course */
    public int degree(Course course) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /** @return a large group of courses that all conflict with each other (used by the checks) */
    public List<Course> findLargeClique() {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }
}
