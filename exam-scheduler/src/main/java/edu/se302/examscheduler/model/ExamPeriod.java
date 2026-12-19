package edu.se302.examscheduler.model;

import java.util.ArrayList;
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
        if (days < 1) {
            throw new IllegalArgumentException("The number of days must be at least 1: " + days);
        }
        if (slotsPerDay < 1) {
            throw new IllegalArgumentException(
                    "The number of time slots per day must be at least 1: " + slotsPerDay);
        }
        this.days = days;
        this.slotsPerDay = slotsPerDay;
        List<TimeSlot> slots = new ArrayList<>(days * slotsPerDay);
        for (int index = 0; index < days * slotsPerDay; index++) {
            slots.add(new TimeSlot(index / slotsPerDay, index % slotsPerDay, index));
        }
        this.timeSlots = List.copyOf(slots);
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
        if (index < 0 || index >= timeSlots.size()) {
            throw new IndexOutOfBoundsException("No time slot with index " + index);
        }
        return timeSlots.get(index);
    }

    /** @return all time slots in time order */
    public List<TimeSlot> getTimeSlots() {
        return timeSlots;
    }

    /** @return true exactly when a and b are on the same day and their slots differ by 1 */
    public boolean areConsecutive(TimeSlot a, TimeSlot b) {
        return a.getDay() == b.getDay() && Math.abs(a.getSlot() - b.getSlot()) == 1;
    }
}
