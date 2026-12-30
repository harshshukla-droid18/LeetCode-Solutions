import java.util.TreeMap;
import java.util.Map;

class SummaryRanges {

    private TreeMap<Integer, Integer> intervals;

    public SummaryRanges() {
        intervals = new TreeMap<>();
    }

    public void addNum(int value) {

        Map.Entry<Integer, Integer> lower =
            intervals.floorEntry(value);

        // Already exists inside an interval
        if (lower != null && lower.getValue() >= value) {
            return;
        }

        Map.Entry<Integer, Integer> higher =
            intervals.ceilingEntry(value);

        boolean mergeLeft =
            lower != null && lower.getValue() + 1 == value;

        boolean mergeRight =
            higher != null && higher.getKey() == value + 1;

        if (mergeLeft && mergeRight) {

            intervals.put(lower.getKey(), higher.getValue());
            intervals.remove(higher.getKey());

        } else if (mergeLeft) {

            intervals.put(lower.getKey(), value);

        } else if (mergeRight) {

            int end = higher.getValue();

            intervals.remove(higher.getKey());
            intervals.put(value, end);

        } else {

            intervals.put(value, value);
        }
    }

    public int[][] getIntervals() {

        int[][] result = new int[intervals.size()][2];

        int index = 0;

        for (Map.Entry<Integer, Integer> entry :
             intervals.entrySet()) {

            result[index][0] = entry.getKey();
            result[index][1] = entry.getValue();

            index++;
        }

        return result;
    }
}