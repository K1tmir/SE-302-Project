package edu.se302.examscheduler.model;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

// the generated exam schedule
public final class Schedule {

    // sort exams by time, then by course code
    private static final Comparator<Exam> BY_TIME_THEN_CODE =
            Comparator.<Exam>comparingInt(e -> e.getTimeSlot().getIndex())
                    .thenComparing(e -> e.getCourse().getCode());

    private final ExamPeriod period;
    private final Map<Course, Exam> exams = new LinkedHashMap<>();
    private final Map<Student, List<Exam>> examsOfStudent = new LinkedHashMap<>();

    public Schedule(ExamPeriod period) {
        this.period = period;
    }

    public ExamPeriod getPeriod() {
        return period;
    }

    public void addExam(Exam exam) {
        Course course = exam.getCourse();
        if (exams.containsKey(course)) {
            throw new IllegalArgumentException("Course " + course + " already has an exam.");
        }
        exams.put(course, exam);
        // also add the exam to the list of each student
        for (Student student : course.getStudents()) {
            List<Exam> list = examsOfStudent.computeIfAbsent(student, s -> new ArrayList<>());
            list.add(exam);
            list.sort(BY_TIME_THEN_CODE);
        }
    }

    public Exam getExam(Course course) {
        return exams.get(course);
    }

    public List<Exam> getExams() {
        return List.copyOf(exams.values());
    }

    public List<Exam> getExamsOf(Student student) {
        return List.copyOf(examsOfStudent.getOrDefault(student, List.of()));
    }

    public List<Exam> getExamsIn(Classroom classroom) {
        List<Exam> result = new ArrayList<>();
        for (Exam exam : exams.values()) {
            if (exam.getClassrooms().contains(classroom)) {
                result.add(exam);
            }
        }
        result.sort(BY_TIME_THEN_CODE);
        return List.copyOf(result);
    }

    public List<Exam> getExamsOn(int day) {
        List<Exam> result = new ArrayList<>();
        for (Exam exam : exams.values()) {
            if (exam.getTimeSlot().getDay() == day) {
                result.add(exam);
            }
        }
        result.sort(BY_TIME_THEN_CODE);
        return List.copyOf(result);
    }

    public List<Exam> getExamsAt(TimeSlot timeSlot) {
        List<Exam> result = new ArrayList<>();
        for (Exam exam : exams.values()) {
            if (exam.getTimeSlot().getIndex() == timeSlot.getIndex()) {
                result.add(exam);
            }
        }
        result.sort(BY_TIME_THEN_CODE);
        return List.copyOf(result);
    }
}
