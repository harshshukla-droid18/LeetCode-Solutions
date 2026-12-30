import java.util.TreeMap;
import java.util.Map;

class RangeModule {

    private TreeMap<Integer, Integer> intervals;

    public RangeModule() {
        intervals = new TreeMap<>();
    }

    public void addRange(int left, int right) {

        Map.Entry<Integer, Integer> entry =
            intervals.floorEntry(left);

        if (entry != null && entry.getValue() >= left) {
            left = entry.getKey();
            right = Math.max(right, entry.getValue());
            intervals.remove(entry.getKey());
        }

        entry = intervals.ceilingEntry(left);

        while (entry != null && entry.getKey() <= right) {

            right = Math.max(right, entry.getValue());

            intervals.remove(entry.getKey());

            entry = intervals.ceilingEntry(left);
        }

        intervals.put(left, right);
    }

    public boolean queryRange(int left, int right) {

        Map.Entry<Integer, Integer> entry =
            intervals.floorEntry(left);

        return entry != null && entry.getValue() >= right;
    }

    public void removeRange(int left, int right) {

        Map.Entry<Integer, Integer> entry =
            intervals.floorEntry(left);

        if (entry != null && entry.getValue() > left) {

            int start = entry.getKey();
            int end = entry.getValue();

            intervals.remove(start);

            if (start < left) {
                intervals.put(start, left);
            }

            if (end > right) {
                intervals.put(right, end);
                return;
            }
        }

        entry = intervals.ceilingEntry(left);

        while (entry != null && entry.getKey() < right) {

            int start = entry.getKey();
            int end = entry.getValue();

            intervals.remove(start);

            if (end > right) {
                intervals.put(right, end);
                break;
            }

            entry = intervals.ceilingEntry(left);
        }
    }
}