
import java.util.*;

class Solution {
    public int maxNumberOfFamilies(int n, int[][] reservedSeats) {

        Map<Integer, Integer> map = new HashMap<>();

        // Store reserved seats for each affected row
        for (int[] seat : reservedSeats) {
            int row = seat[0];
            int col = seat[1];

            map.put(row, map.getOrDefault(row, 0) | (1 << col));
        }

        // Seat block masks
        int left = (1 << 2) | (1 << 3) |
                   (1 << 4) | (1 << 5);

        int middle = (1 << 4) | (1 << 5) |
                     (1 << 6) | (1 << 7);

        int right = (1 << 6) | (1 << 7) |
                    (1 << 8) | (1 << 9);

        // Initially, every row can accommodate 2 groups
        int result = 2 * n;

        for (int mask : map.values()) {

            boolean canLeft = (mask & left) == 0;
            boolean canMiddle = (mask & middle) == 0;
            boolean canRight = (mask & right) == 0;

            int groups;

            if (canLeft && canRight) {
                groups = 2;
            } else if (canLeft || canMiddle || canRight) {
                groups = 1;
            } else {
                groups = 0;
            }

            // Replace default 2 groups with actual count
            result -= (2 - groups);
        }

        return result;
    }
}
