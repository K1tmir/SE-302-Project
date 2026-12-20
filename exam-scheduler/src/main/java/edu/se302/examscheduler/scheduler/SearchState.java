package edu.se302.examscheduler.scheduler;

import edu.se302.examscheduler.model.Classroom;
import edu.se302.examscheduler.model.Course;
import edu.se302.examscheduler.model.DataSet;
import edu.se302.examscheduler.model.ExamPeriod;
import edu.se302.examscheduler.model.Student;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

// the partial schedule during the search, kept in arrays so checks are fast
public final class SearchState {

    private final boolean[][] busy;        // [student][slot]
    private final int[][] examsPerDay;     // [student][day]
    private final boolean[][] roomBusy;    // [room][slot]
    private final Map<Course, Placement> placed = new HashMap<>();

    private final int slotsPerDay;
    private final Map<Student, Integer> studentIndex = new HashMap<>();
    // student numbers of each course, so we do not look them up every time
    private final Map<Course, int[]> studentsOfCourse = new HashMap<>();

    public SearchState(DataSet data, ExamPeriod period) {
        this.slotsPerDay = period.getSlotsPerDay();

        // give every student a number
        List<Student> students = data.getStudents();
        for (int i = 0; i < students.size(); i++) {
            studentIndex.put(students.get(i), i);
        }
        // rooms are numbered in the order of data.getClassrooms()
        List<Classroom> rooms = data.getClassrooms();

        this.busy = new boolean[students.size()][period.getSlotCount()];
        this.examsPerDay = new int[students.size()][period.getDays()];
        this.roomBusy = new boolean[rooms.size()][period.getSlotCount()];
    }

    public boolean canPlaceStudents(Course course, int t) {
        int day = t / slotsPerDay;
        int slot = t % slotsPerDay;
        for (int i : studentNumbers(course)) {
            // already has an exam in this slot
            if (busy[i][t]) {
                return false;
            }
            // has an exam in the slot before or after on the same day
            if (slot > 0 && busy[i][t - 1]) {
                return false;
            }
            if (slot < slotsPerDay - 1 && busy[i][t + 1]) {
                return false;
            }
            // already has 2 exams that day
            if (examsPerDay[i][day] >= 2) {
                return false;
            }
        }
        return true;
    }

    public boolean isRoomFree(int room, int t) {
        return !roomBusy[room][t];
    }

    public void place(Course course, Placement placement) {
        if (placed.containsKey(course)) {
            throw new IllegalStateException("Course " + course + " is already placed.");
        }
        int t = placement.slot();
        int day = t / slotsPerDay;
        for (int i : studentNumbers(course)) {
            busy[i][t] = true;
            examsPerDay[i][day]++;
        }
        for (int room : placement.rooms()) {
            roomBusy[room][t] = true;
        }
        placed.put(course, placement);
    }

    // undo place() exactly
    public void remove(Course course) {
        Placement placement = placed.remove(course);
        if (placement == null) {
            return;
        }
        int t = placement.slot();
        int day = t / slotsPerDay;
        for (int i : studentNumbers(course)) {
            busy[i][t] = false;
            examsPerDay[i][day]--;
        }
        for (int room : placement.rooms()) {
            roomBusy[room][t] = false;
        }
    }

    public boolean isPlaced(Course course) {
        return placed.containsKey(course);
    }

    public Placement getPlacement(Course course) {
        return placed.get(course);
    }

    private int[] studentNumbers(Course course) {
        int[] numbers = studentsOfCourse.get(course);
        if (numbers == null) {
            List<Student> students = course.getStudents();
            numbers = new int[students.size()];
            for (int k = 0; k < students.size(); k++) {
                numbers[k] = studentIndex.get(students.get(k));
            }
            studentsOfCourse.put(course, numbers);
        }
        return numbers;
    }
}
