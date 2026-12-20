package edu.se302.examscheduler.scheduler;

import edu.se302.examscheduler.model.Classroom;
import edu.se302.examscheduler.model.Course;
import edu.se302.examscheduler.model.DataSet;
import edu.se302.examscheduler.model.Exam;
import edu.se302.examscheduler.model.ExamPeriod;
import edu.se302.examscheduler.model.RoomAllocation;
import edu.se302.examscheduler.model.Schedule;
import edu.se302.examscheduler.model.Student;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

// runs one scheduling attempt: quick checks, backtracking search, then builds the schedule
public final class ExamScheduler {

    private final DataSet data;
    private final ExamPeriod period;
    private final SchedulerOptions options;
    private ConflictGraph graph;
    private SearchState state;
    private RoomAllocator allocator;
    private long deadline;
    private volatile boolean cancelled;

    public ExamScheduler(DataSet data, ExamPeriod period, SchedulerOptions options) {
        this.data = data;
        this.period = period;
        this.options = options;
    }

    public ScheduleResult schedule() {
        long start = System.currentTimeMillis();
        deadline = start + options.getTimeLimitSeconds() * 1000L;

        graph = new ConflictGraph(data.getSchedulableCourses());
        Optional<String> reason = new FeasibilityChecker().check(data, period, graph);
        if (reason.isPresent()) {
            return new ScheduleResult(Status.NO_SOLUTION, null, reason.get(),
                    System.currentTimeMillis() - start);
        }

        state = new SearchState(data, period);
        allocator = new RoomAllocator(data.getClassrooms(), this::checkStop);

        boolean found;
        try {
            found = search();
        } catch (SearchStoppedException e) {
            return new ScheduleResult(e.getStatus(), null, null,
                    System.currentTimeMillis() - start);
        }

        if (!found) {
            return new ScheduleResult(Status.NO_SOLUTION, null,
                    "Every possible placement of the exams was tried.",
                    System.currentTimeMillis() - start);
        }

        Schedule schedule = buildSchedule();
        // the schedule is checked again; if a rule is broken it is a bug, not a result
        List<String> errors = ScheduleValidator.validate(schedule, data);
        if (!errors.isEmpty()) {
            throw new IllegalStateException("The generated schedule breaks a rule: " + errors);
        }
        return new ScheduleResult(Status.SUCCESS, schedule, null,
                System.currentTimeMillis() - start);
    }

    // can be called from another thread (the Cancel button)
    public void cancel() {
        cancelled = true;
    }

    private void checkStop() {
        if (cancelled) {
            throw new SearchStoppedException(Status.CANCELLED);
        }
        if (System.currentTimeMillis() > deadline) {
            throw new SearchStoppedException(Status.TIME_LIMIT);
        }
    }

    private boolean search() {
        checkStop();

        List<Course> unplaced = new ArrayList<>();
        for (Course course : graph.getCourses()) {
            if (!state.isPlaced(course)) {
                unplaced.add(course);
            }
        }
        if (unplaced.isEmpty()) {
            return true;
        }

        // forward checking: if one course has no slot left, go back
        Map<Course, List<Integer>> domains = new HashMap<>();
        for (Course course : unplaced) {
            List<Integer> domain = domainOf(course);
            if (domain.isEmpty()) {
                return false;
            }
            domains.put(course, domain);
        }

        Course course = selectCourse(unplaced, domains);
        for (int t : domains.get(course)) {
            for (int[] rooms : allocator.roomOptions(course, t, state)) {
                checkStop();
                state.place(course, new Placement(t, rooms));
                if (search()) {
                    return true;
                }
                state.remove(course);
            }
        }
        return false;
    }

    // slots where all students of the course can sit and the free rooms have enough seats
    private List<Integer> domainOf(Course course) {
        List<Classroom> rooms = data.getClassrooms();
        List<Integer> domain = new ArrayList<>();
        for (int t = 0; t < period.getSlotCount(); t++) {
            if (!state.canPlaceStudents(course, t)) {
                continue;
            }
            int freeSeats = 0;
            for (int r = 0; r < rooms.size(); r++) {
                if (state.isRoomFree(r, t)) {
                    freeSeats += rooms.get(r).getCapacity();
                }
            }
            if (freeSeats >= course.getSize()) {
                domain.add(t);
            }
        }
        return domain;
    }

    // smallest domain first; ties by more conflicts, more students, then course code
    private Course selectCourse(List<Course> unplaced, Map<Course, List<Integer>> domains) {
        Course best = null;
        for (Course c : unplaced) {
            if (best == null || isBetter(c, best, domains)) {
                best = c;
            }
        }
        return best;
    }

    private boolean isBetter(Course a, Course b, Map<Course, List<Integer>> domains) {
        int sizeA = domains.get(a).size();
        int sizeB = domains.get(b).size();
        if (sizeA != sizeB) {
            return sizeA < sizeB;
        }
        if (graph.degree(a) != graph.degree(b)) {
            return graph.degree(a) > graph.degree(b);
        }
        if (a.getSize() != b.getSize()) {
            return a.getSize() > b.getSize();
        }
        return a.getCode().compareTo(b.getCode()) < 0;
    }

    private Schedule buildSchedule() {
        List<Classroom> rooms = data.getClassrooms();
        Schedule schedule = new Schedule(period);
        for (Course course : graph.getCourses()) {
            Placement placement = state.getPlacement(course);

            // students are given to the rooms in ID order, each room is filled up first
            List<Student> students = new ArrayList<>(course.getStudents());
            students.sort(null);

            List<RoomAllocation> allocations = new ArrayList<>();
            int next = 0;
            for (int r : placement.rooms()) {
                Classroom room = rooms.get(r);
                int end = Math.min(next + room.getCapacity(), students.size());
                allocations.add(new RoomAllocation(room, students.subList(next, end)));
                next = end;
            }
            schedule.addExam(new Exam(course, period.getTimeSlot(placement.slot()), allocations));
        }
        return schedule;
    }
}
