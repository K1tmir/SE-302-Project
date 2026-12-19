package edu.se302.examscheduler.model;

import java.util.ArrayList;
import java.util.List;

// the exam period: number of days and time slots per day
public final class ExamPeriod {

    private final int days;
    private final int slotsPerDay;
    private final List<TimeSlot> timeSlots;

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
        // create all time slots in order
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

    public TimeSlot getTimeSlot(int index) {
        if (index < 0 || index >= timeSlots.size()) {
            throw new IndexOutOfBoundsException("No time slot with index " + index);
        }
        return timeSlots.get(index);
    }

    public List<TimeSlot> getTimeSlots() {
        return timeSlots;
    }

    // slots on the same day with a difference of 1 are consecutive
    public boolean areConsecutive(TimeSlot a, TimeSlot b) {
        return a.getDay() == b.getDay() && Math.abs(a.getSlot() - b.getSlot()) == 1;
    }
}
