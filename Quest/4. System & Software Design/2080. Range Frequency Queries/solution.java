import java.util.*;

class RangeFreqQuery {

    private HashMap<Integer, List<Integer>> map;

    public RangeFreqQuery(int[] arr) {

        map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {

            map.computeIfAbsent(
                arr[i],
                key -> new ArrayList<>()
            ).add(i);
        }
    }

    public int query(int left, int right, int value) {

        if (!map.containsKey(value)) {
            return 0;
        }

        List<Integer> indexes = map.get(value);

        int lower = lowerBound(indexes, left);
        int upper = upperBound(indexes, right);

        return upper - lower;
    }

    private int lowerBound(List<Integer> list, int target) {

        int low = 0;
        int high = list.size();

        while (low < high) {

            int mid = low + (high - low) / 2;

            if (list.get(mid) < target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return low;
    }

    private int upperBound(List<Integer> list, int target) {

        int low = 0;
        int high = list.size();

        while (low < high) {

            int mid = low + (high - low) / 2;

            if (list.get(mid) <= target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return low;
    }
}