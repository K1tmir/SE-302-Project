package edu.se302.examscheduler.scheduler;

import edu.se302.examscheduler.model.Course;
import edu.se302.examscheduler.model.DataSet;
import edu.se302.examscheduler.model.ExamPeriod;

import java.util.HashMap;
import java.util.Map;

/**
 * The partial schedule during the search, in arrays indexed by student, room and slot numbers.
 * place and remove update the arrays so a decision can be undone exactly (design 3.3, 4.3.2).
 */
public final class SearchState {

    private final boolean[][] busy;        // [student][slot]
    private final int[][] examsPerDay;     // [student][day]
    private final boolean[][] roomBusy;    // [room][slot]
    private final Map<Course, Placement> placed = new HashMap<>();

    public SearchState(DataSet data, ExamPeriod period) {
        // TODO: number the students and rooms, size the arrays
        this.busy = new boolean[0][0];
        this.examsPerDay = new int[0][0];
        this.roomBusy = new boolean[0][0];
    }

    /**
     * @return true if every student of the course is free in slot t, has no exam in a slot next
     *         to t on the same day and has fewer than two exams on that day
     */
    public boolean canPlaceStudents(Course course, int t) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    public boolean isRoomFree(int room, int t) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    public void place(Course course, Placement placement) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    public void remove(Course course) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    public boolean isPlaced(Course course) {
        return placed.containsKey(course);
    }

    public Placement getPlacement(Course course) {
        return placed.get(course);
    }
}
