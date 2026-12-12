package edu.se302.examscheduler.model;

import java.util.List;

/**
 * The exam period: D days with S time slots per day, T = D * S slots in total (design 3.1).
 */
public final class ExamPeriod {

    private final int days;
    private final int slotsPerDay;
    private final List<TimeSlot> timeSlots;

    /**
     * @throws IllegalArgumentException if days &lt; 1 or slotsPerDay &lt; 1
     */
    public ExamPeriod(int days, int slotsPerDay) {
        // TODO: validate the arguments and create the D * S TimeSlot objects in time order
        this.days = days;
        this.slotsPerDay = slotsPerDay;
        this.timeSlots = List.of();
    }

    public int getDays() {
        return days;
    }

    public int getSlotsPerDay() {
        return slotsPerDay;
    }

    public int getSlotCount() {
        return days * slotsPerDay;
    }

    /** day = index / S, slot = index mod S. */
    public TimeSlot getTimeSlot(int index) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /** @return all time slots in time order */
    public List<TimeSlot> getTimeSlots() {
        return timeSlots;
    }

    /** @return true exactly when a and b are on the same day and their slots differ by 1 */
    public boolean areConsecutive(TimeSlot a, TimeSlot b) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }
}
