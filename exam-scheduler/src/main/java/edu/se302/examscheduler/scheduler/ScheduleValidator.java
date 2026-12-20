package edu.se302.examscheduler.scheduler;

import edu.se302.examscheduler.model.Classroom;
import edu.se302.examscheduler.model.Course;
import edu.se302.examscheduler.model.DataSet;
import edu.se302.examscheduler.model.Exam;
import edu.se302.examscheduler.model.ExamPeriod;
import edu.se302.examscheduler.model.RoomAllocation;
import edu.se302.examscheduler.model.Schedule;
import edu.se302.examscheduler.model.Student;
import edu.se302.examscheduler.model.TimeSlot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

// checks a finished schedule again against every rule, using only the model classes
public final class ScheduleValidator {

    private ScheduleValidator() {
    }

    // returns the broken rules; an empty list means the schedule is valid
    public static List<String> validate(Schedule schedule, DataSet data) {
        List<String> errors = new ArrayList<>();
        ExamPeriod period = schedule.getPeriod();

        // every course has an exam in a slot of the period
        for (Course course : data.getSchedulableCourses()) {
            Exam exam = schedule.getExam(course);
            if (exam == null) {
                errors.add("Course " + course + " has no exam.");
                continue;
            }
            int index = exam.getTimeSlot().getIndex();
            if (index < 0 || index >= period.getSlotCount()) {
                errors.add("Course " + course + " is in a time slot outside the exam period.");
            }
        }

        // rules for each student
        for (Student student : data.getStudents()) {
            List<Exam> exams = schedule.getExamsOf(student);
            Map<Integer, Integer> examsPerDay = new HashMap<>();
            for (int i = 0; i < exams.size(); i++) {
                TimeSlot a = exams.get(i).getTimeSlot();
                examsPerDay.merge(a.getDay(), 1, Integer::sum);
                for (int j = i + 1; j < exams.size(); j++) {
                    TimeSlot b = exams.get(j).getTimeSlot();
                    // R1: two exams in the same slot
                    if (a.getIndex() == b.getIndex()) {
                        errors.add("Student " + student + " has two exams in " + a + ".");
                    }
                    // R2: two exams in consecutive slots
                    if (period.areConsecutive(a, b)) {
                        errors.add("Student " + student + " has exams in consecutive slots "
                                + a + " and " + b + ".");
                    }
                }
            }
            // R3: more than two exams on a day
            for (Map.Entry<Integer, Integer> entry : examsPerDay.entrySet()) {
                if (entry.getValue() > 2) {
                    errors.add("Student " + student + " has " + entry.getValue()
                            + " exams on Day " + (entry.getKey() + 1) + ".");
                }
            }
        }

        // R4: rooms are free and big enough
        Set<String> usedRooms = new HashSet<>();
        for (Exam exam : schedule.getExams()) {
            Course course = exam.getCourse();
            if (exam.getAllocations().isEmpty()) {
                errors.add("Course " + course + " has no classroom.");
            }
            if (exam.getSeatCount() < course.getSize()) {
                errors.add("Course " + course + " has " + course.getSize() + " students but only "
                        + exam.getSeatCount() + " seats.");
            }

            Set<Student> seated = new HashSet<>();
            for (RoomAllocation allocation : exam.getAllocations()) {
                Classroom room = allocation.getClassroom();
                if (allocation.getStudents().size() > room.getCapacity()) {
                    errors.add("Classroom " + room + " has more students than seats in "
                            + exam.getTimeSlot() + ".");
                }
                if (!usedRooms.add(room.getName() + "@" + exam.getTimeSlot().getIndex())) {
                    errors.add("Classroom " + room + " has two exams in " + exam.getTimeSlot() + ".");
                }
                for (Student student : allocation.getStudents()) {
                    if (!seated.add(student)) {
                        errors.add("Student " + student + " has two seats in the exam of "
                                + course + ".");
                    }
                }
            }
            // every student of the course has a seat
            if (!seated.equals(new HashSet<>(course.getStudents()))) {
                errors.add("The students of course " + course
                        + " are not seated correctly.");
            }
        }
        return errors;
    }
}
