package edu.se302.examscheduler.model;

import java.util.ArrayList;
import java.util.List;

// the exam of a course: its time slot and classrooms
public final class Exam {

    private final Course course;
    private final TimeSlot timeSlot;
    private final List<RoomAllocation> allocations;

    public Exam(Course course, TimeSlot timeSlot, List<RoomAllocation> allocations) {
        this.course = course;
        this.timeSlot = timeSlot;
        this.allocations = List.copyOf(allocations);
    }

    public Course getCourse() {
        return course;
    }

    public TimeSlot getTimeSlot() {
        return timeSlot;
    }

    public List<RoomAllocation> getAllocations() {
        return allocations;
    }

    public List<Classroom> getClassrooms() {
        List<Classroom> rooms = new ArrayList<>(allocations.size());
        for (RoomAllocation allocation : allocations) {
            rooms.add(allocation.getClassroom());
        }
        return List.copyOf(rooms);
    }

    // returns null if the student is not in this exam
    public Classroom getClassroomOf(Student student) {
        for (RoomAllocation allocation : allocations) {
            if (allocation.getStudents().contains(student)) {
                return allocation.getClassroom();
            }
        }
        return null;
    }

    public int getSeatCount() {
        int seats = 0;
        for (RoomAllocation allocation : allocations) {
            seats += allocation.getClassroom().getCapacity();
        }
        return seats;
    }
}
