package edu.se302.examscheduler.scheduler;

import edu.se302.examscheduler.model.Course;
import edu.se302.examscheduler.model.Student;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

// one node for each course, two courses are connected if they share a student
public final class ConflictGraph {

    private final List<Course> courses;
    private final Map<Course, Set<Course>> neighbours;

    public ConflictGraph(List<Course> courses) {
        this.courses = List.copyOf(courses);
        this.neighbours = new LinkedHashMap<>();
        for (Course course : this.courses) {
            neighbours.put(course, new HashSet<>());
        }

        // find the courses of every student
        Map<Student, List<Course>> coursesOfStudent = new HashMap<>();
        for (Course course : this.courses) {
            for (Student student : course.getStudents()) {
                coursesOfStudent.computeIfAbsent(student, s -> new ArrayList<>()).add(course);
            }
        }

        // connect every pair of courses of the same student
        for (List<Course> list : coursesOfStudent.values()) {
            for (int i = 0; i < list.size(); i++) {
                for (int j = i + 1; j < list.size(); j++) {
                    neighbours.get(list.get(i)).add(list.get(j));
                    neighbours.get(list.get(j)).add(list.get(i));
                }
            }
        }
    }

    public List<Course> getCourses() {
        return courses;
    }

    public boolean conflict(Course a, Course b) {
        Set<Course> set = neighbours.get(a);
        return set != null && set.contains(b);
    }

    // number of courses that share a student with this course
    public int degree(Course course) {
        Set<Course> set = neighbours.get(course);
        return set == null ? 0 : set.size();
    }

    // greedy search for a big group of courses that all conflict with each other
    public List<Course> findLargeClique() {
        List<Course> best = new ArrayList<>();
        for (Course start : courses) {
            List<Course> clique = new ArrayList<>();
            clique.add(start);

            // courses that conflict with every course in the clique
            List<Course> candidates = new ArrayList<>(neighbours.get(start));

            while (!candidates.isEmpty()) {
                // take the candidate with the most conflicts among the other candidates
                Course next = null;
                int nextCount = -1;
                for (Course c : candidates) {
                    int count = 0;
                    for (Course other : candidates) {
                        if (conflict(c, other)) {
                            count++;
                        }
                    }
                    if (count > nextCount
                            || (count == nextCount && c.getCode().compareTo(next.getCode()) < 0)) {
                        next = c;
                        nextCount = count;
                    }
                }
                clique.add(next);

                List<Course> remaining = new ArrayList<>();
                for (Course c : candidates) {
                    if (c != next && conflict(c, next)) {
                        remaining.add(c);
                    }
                }
                candidates = remaining;
            }

            if (clique.size() > best.size()) {
                best = clique;
            }
        }
        return best;
    }
}
