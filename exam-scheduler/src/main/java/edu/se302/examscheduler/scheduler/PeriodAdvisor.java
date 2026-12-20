package edu.se302.examscheduler.scheduler;

import edu.se302.examscheduler.model.DataSet;
import edu.se302.examscheduler.model.ExamPeriod;
import edu.se302.examscheduler.model.Schedule;
import edu.se302.examscheduler.model.Student;

import java.util.OptionalInt;

// "Find Minimum Days": tries more and more days with the same number of slots per day
public final class PeriodAdvisor {

    public static final int MAX_DAYS = 60;
    public static final int SECONDS_PER_ATTEMPT = 10;

    private Schedule schedule;
    private boolean provenMinimum;
    private volatile boolean cancelled;
    private volatile ExamScheduler current;

    // returns the first number of days that gives a schedule, or empty if none up to 60 works
    public OptionalInt suggestDays(DataSet data, int slotsPerDay, int fromDays) {
        schedule = null;
        provenMinimum = false;

        int lowerBound = lowerBound(data, slotsPerDay);
        int start = Math.max(Math.max(fromDays, lowerBound), 1);
        // fewer days than the lower bound are already proved impossible;
        // if we start higher, the days in between were not tried
        boolean allSmallerImpossible = start <= lowerBound || start == 1;

        for (int days = start; days <= MAX_DAYS; days++) {
            if (cancelled) {
                return OptionalInt.empty();
            }
            ExamScheduler scheduler = new ExamScheduler(data, new ExamPeriod(days, slotsPerDay),
                    new SchedulerOptions().withTimeLimit(SECONDS_PER_ATTEMPT));
            current = scheduler;
            if (cancelled) {
                return OptionalInt.empty();
            }
            ScheduleResult result = scheduler.schedule();
            current = null;

            if (result.getStatus() == Status.SUCCESS) {
                schedule = result.getSchedule();
                provenMinimum = allSmallerImpossible;
                return OptionalInt.of(days);
            }
            if (result.getStatus() == Status.CANCELLED) {
                return OptionalInt.empty();
            }
            if (result.getStatus() == Status.TIME_LIMIT) {
                // this candidate is not proved impossible
                allSmallerImpossible = false;
            }
        }
        return OptionalInt.empty();
    }

    // the schedule found by the last suggestDays call, or null
    public Schedule getSchedule() {
        return schedule;
    }

    // true if every smaller number of days was proved impossible
    public boolean isProvenMinimum() {
        return provenMinimum;
    }

    public void cancel() {
        cancelled = true;
        ExamScheduler scheduler = current;
        if (scheduler != null) {
            scheduler.cancel();
        }
    }

    // the smallest number of days that the quick checks allow
    private int lowerBound(DataSet data, int slotsPerDay) {
        int perDay = Math.min(2, (slotsPerDay + 1) / 2);
        int maxExams = 0;
        for (Student student : data.getStudents()) {
            maxExams = Math.max(maxExams, data.getCoursesOf(student).size());
        }
        int fromLoad = (maxExams + perDay - 1) / perDay;

        int q = new ConflictGraph(data.getSchedulableCourses()).findLargeClique().size();
        int slotsUsable = (slotsPerDay + 1) / 2;
        int fromClique = (q + slotsUsable - 1) / slotsUsable;

        return Math.max(1, Math.max(fromLoad, fromClique));
    }
}
