package edu.se302.examscheduler.scheduler;

import edu.se302.examscheduler.model.Course;
import edu.se302.examscheduler.model.DataSet;
import edu.se302.examscheduler.model.ExamPeriod;
import edu.se302.examscheduler.model.Student;

import java.util.List;
import java.util.Optional;

// quick checks that show there is no schedule, without searching
public final class FeasibilityChecker {

    // returns the reason why there is no schedule, or empty if all checks pass
    public Optional<String> check(DataSet data, ExamPeriod period, ConflictGraph graph) {
        Optional<String> reason = checkCapacity(data);
        if (reason.isPresent()) {
            return reason;
        }
        reason = checkStudentLoad(data, period);
        if (reason.isPresent()) {
            return reason;
        }
        return checkConflictingGroup(period, graph);
    }

    // a course has more students than all classrooms together
    private Optional<String> checkCapacity(DataSet data) {
        int total = data.getTotalCapacity();
        for (Course course : data.getSchedulableCourses()) {
            if (course.getSize() > total) {
                return Optional.of("Course " + course.getCode() + " has " + course.getSize()
                        + " students, but all classrooms together have only " + total + " seats.");
            }
        }
        return Optional.empty();
    }

    // a student has more exams than can fit into the period
    private Optional<String> checkStudentLoad(DataSet data, ExamPeriod period) {
        int days = period.getDays();
        int slots = period.getSlotsPerDay();
        // at most 2 exams a day and no two in consecutive slots
        int perDay = Math.min(2, (slots + 1) / 2);
        int max = days * perDay;

        Student worst = null;
        int worstCount = 0;
        for (Student student : data.getStudents()) {
            int count = data.getCoursesOf(student).size();
            if (count > worstCount) {
                worst = student;
                worstCount = count;
            }
        }

        if (worst != null && worstCount > max) {
            return Optional.of("Student " + worst.getId() + " has " + worstCount
                    + " exams, but at most " + max + " exams of one student fit into "
                    + plural(days, "day") + " with " + plural(slots, "slot") + ".");
        }
        return Optional.empty();
    }

    // a group of courses that all conflict needs more slots than the period has
    private Optional<String> checkConflictingGroup(ExamPeriod period, ConflictGraph graph) {
        List<Course> clique = graph.findLargeClique();
        int q = clique.size();
        int slots = period.getSlotsPerDay();
        // no two of them can be in consecutive slots, so only every second slot can be used
        int perDay = (slots + 1) / 2;
        int max = period.getDays() * perDay;

        if (q > max) {
            int daysNeeded = (q + perDay - 1) / perDay;
            return Optional.of(q + " courses share students with each other, so each needs its own"
                    + " time slot and no two of them can be in consecutive slots. With "
                    + plural(slots, "slot") + " a day at most " + perDay
                    + " of them fit into one day, so at least " + plural(daysNeeded, "day")
                    + " are needed.");
        }
        return Optional.empty();
    }

    private static String plural(int n, String word) {
        return n + " " + (n == 1 ? word : word + "s");
    }
}
