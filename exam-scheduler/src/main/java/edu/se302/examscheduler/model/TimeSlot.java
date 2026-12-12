package edu.se302.examscheduler.model;

/**
 * One time slot of the exam period. Day and slot are stored from 0 but shown to the user from 1
 * (design 3.1). {@code index = day * slotsPerDay + slot}.
 */
public final class TimeSlot {

    private final int day;
    private final int slot;
    private final int index;

    public TimeSlot(int day, int slot, int index) {
        this.day = day;
        this.slot = slot;
        this.index = index;
    }

    public int getDay() {
        return day;
    }

    public int getSlot() {
        return slot;
    }

    public int getIndex() {
        return index;
    }

    /** For example "Day 2, Slot 3". */
    @Override
    public String toString() {
        return "Day " + (day + 1) + ", Slot " + (slot + 1);
    }
}
