package edu.se302.examscheduler.scheduler;

import edu.se302.examscheduler.model.Classroom;
import edu.se302.examscheduler.model.Course;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

// chooses the classrooms of a course in a time slot
public final class RoomAllocator {

    private final List<Classroom> rooms; // sorted by capacity
    // number of each sorted room in the original list (the numbers SearchState uses)
    private final int[] roomNumber;
    // called often while trying room subsets, so the search can stop on time
    private final Runnable stopCheck;

    public RoomAllocator(List<Classroom> rooms) {
        this(rooms, () -> { });
    }

    public RoomAllocator(List<Classroom> rooms, Runnable stopCheck) {
        this.stopCheck = stopCheck;

        // sort by capacity, ties by name
        List<Integer> order = new ArrayList<>();
        for (int i = 0; i < rooms.size(); i++) {
            order.add(i);
        }
        order.sort(Comparator.<Integer>comparingInt(i -> rooms.get(i).getCapacity())
                .thenComparing(i -> rooms.get(i).getName()));

        List<Classroom> sorted = new ArrayList<>();
        roomNumber = new int[rooms.size()];
        for (int k = 0; k < order.size(); k++) {
            sorted.add(rooms.get(order.get(k)));
            roomNumber[k] = order.get(k);
        }
        this.rooms = List.copyOf(sorted);
    }

    // greedy choice: the smallest free room that fits, otherwise the largest free room, repeated
    // returns null if the free rooms do not have enough seats
    public int[] allocate(Course course, int t, SearchState state) {
        List<Integer> free = freeRooms(t, state); // positions in the sorted list, small to large
        int n = course.getSize();

        int total = 0;
        for (int k : free) {
            total += rooms.get(k).getCapacity();
        }
        if (n > total) {
            return null;
        }

        List<Integer> chosen = new ArrayList<>();
        while (n > 0) {
            Integer fit = null;
            for (int k : free) {
                if (rooms.get(k).getCapacity() >= n) {
                    fit = k; // first one is the smallest that fits
                    break;
                }
            }
            if (fit != null) {
                chosen.add(fit);
                break;
            }
            // no single room fits: take the largest one (for the same capacity, the first name)
            int largest = free.get(free.size() - 1);
            for (int k : free) {
                if (rooms.get(k).getCapacity() == rooms.get(largest).getCapacity()) {
                    largest = k;
                    break;
                }
            }
            chosen.add(largest);
            free.remove(Integer.valueOf(largest));
            n -= rooms.get(largest).getCapacity();
        }
        return toRoomNumbers(chosen);
    }

    // the greedy choice first, then every other minimal set of free rooms that seats the course
    public Iterable<int[]> roomOptions(Course course, int t, SearchState state) {
        List<int[]> options = new ArrayList<>();
        int[] greedy = allocate(course, t, state);
        if (greedy == null) {
            return options;
        }
        options.add(greedy);

        // free rooms from large to small
        List<Integer> free = freeRooms(t, state);
        List<Integer> big = new ArrayList<>();
        for (int k = free.size() - 1; k >= 0; k--) {
            big.add(free.get(k));
        }
        // seats left from position i to the end, used to stop early
        int[] seatsFrom = new int[big.size() + 1];
        for (int i = big.size() - 1; i >= 0; i--) {
            seatsFrom[i] = seatsFrom[i + 1] + rooms.get(big.get(i)).getCapacity();
        }

        List<int[]> found = new ArrayList<>();
        findSubsets(big, seatsFrom, 0, course.getSize(), 0, new ArrayList<>(), found);

        for (int[] subset : found) {
            if (!sameCapacities(subset, greedy)) {
                options.add(subset);
            }
        }
        return options;
    }

    // tries every set of rooms (large to small) whose seats are enough and where
    // no room can be left out; rooms with the same capacity are swappable, so a set
    // with the same capacities is only tried once
    private void findSubsets(List<Integer> big, int[] seatsFrom, int start, int needed,
                             int seats, List<Integer> current, List<int[]> found) {
        stopCheck.run();
        for (int i = start; i < big.size(); i++) {
            int capacity = rooms.get(big.get(i)).getCapacity();
            // skip a room with the same capacity as the one tried before it on this level
            if (i > start && capacity == rooms.get(big.get(i - 1)).getCapacity()) {
                continue;
            }
            // even all remaining rooms are not enough
            if (seats + seatsFrom[i] < needed) {
                return;
            }
            current.add(big.get(i));
            if (seats + capacity >= needed) {
                // enough seats now; the last room is the smallest and is needed, so no room is extra
                found.add(toRoomNumbers(current));
            } else {
                findSubsets(big, seatsFrom, i + 1, needed, seats + capacity, current, found);
            }
            current.remove(current.size() - 1);
        }
    }

    // positions (in the sorted list) of the rooms that are free in slot t; small to large
    private List<Integer> freeRooms(int t, SearchState state) {
        List<Integer> free = new ArrayList<>();
        for (int k = 0; k < rooms.size(); k++) {
            if (state.isRoomFree(roomNumber[k], t)) {
                free.add(k);
            }
        }
        return free;
    }

    private int[] toRoomNumbers(List<Integer> positions) {
        int[] result = new int[positions.size()];
        for (int i = 0; i < positions.size(); i++) {
            result[i] = roomNumber[positions.get(i)];
        }
        return result;
    }

    private boolean sameCapacities(int[] a, int[] b) {
        return Arrays.equals(capacities(a), capacities(b));
    }

    private int[] capacities(int[] numbers) {
        int[] caps = new int[numbers.length];
        for (int i = 0; i < numbers.length; i++) {
            for (int k = 0; k < roomNumber.length; k++) {
                if (roomNumber[k] == numbers[i]) {
                    caps[i] = rooms.get(k).getCapacity();
                }
            }
        }
        Arrays.sort(caps);
        return caps;
    }
}
