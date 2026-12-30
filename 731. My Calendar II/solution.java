import java.util.*;

class MyCalendarTwo {

    private List<int[]> bookings;
    private List<int[]> overlaps;

    public MyCalendarTwo() {
        bookings = new ArrayList<>();
        overlaps = new ArrayList<>();
    }

    public boolean book(int startTime, int endTime) {

        // Step 1: Check whether new event overlaps
        // with any already double-booked interval.
        for (int[] interval : overlaps) {

            if (startTime < interval[1] &&
                endTime > interval[0]) {

                return false;
            }
        }

        // Step 2: Find new double-booked intervals.
        for (int[] interval : bookings) {

            int overlapStart = Math.max(startTime, interval[0]);
            int overlapEnd = Math.min(endTime, interval[1]);

            if (overlapStart < overlapEnd) {
                overlaps.add(new int[]{overlapStart, overlapEnd});
            }
        }

        // Step 3: Add the new booking.
        bookings.add(new int[]{startTime, endTime});

        return true;
    }
}