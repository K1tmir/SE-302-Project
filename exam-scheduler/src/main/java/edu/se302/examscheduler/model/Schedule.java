package edu.se302.examscheduler.model;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * The result of the scheduler: one Exam for every schedulable course. The query methods are used
 * by the four views (design 3.1).
 */
public final class Schedule {

    private final ExamPeriod period;
    private final Map<Course, Exam> exams = new LinkedHashMap<>();
    private final Map<Student, List<Exam>> examsOfStudent = new LinkedHashMap<>();

    public Schedule(ExamPeriod period) {
        this.period = period;
    }

    public ExamPeriod getPeriod() {
        return period;
    }

    /** Adds the exam and updates examsOfStudent. */
    public void addExam(Exam exam) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    public Exam getExam(Course course) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    public List<Exam> getExams() {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /** @return the exams of the student's courses, sorted by time slot index */
    public List<Exam> getExamsOf(Student student) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /** @return the exams that use the classroom, sorted by time slot index */
    public List<Exam> getExamsIn(Classroom classroom) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /** @return the exams on a day (0-based), sorted by slot and then course code */
    public List<Exam> getExamsOn(int day) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /** @return the exams in one time slot, sorted by course code */
    public List<Exam> getExamsAt(TimeSlot timeSlot) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }
}
