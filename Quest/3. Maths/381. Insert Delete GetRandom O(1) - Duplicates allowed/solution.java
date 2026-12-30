import java.util.*;

class RandomizedCollection {

    private ArrayList<Integer> list;
    private HashMap<Integer, HashSet<Integer>> map;
    private Random random;

    public RandomizedCollection() {
        list = new ArrayList<>();
        map = new HashMap<>();
        random = new Random();
    }

    public boolean insert(int val) {

        boolean notPresent = !map.containsKey(val);

        map.putIfAbsent(val, new HashSet<>());

        map.get(val).add(list.size());

        list.add(val);

        return notPresent;
    }

    public boolean remove(int val) {

        if (!map.containsKey(val)) {
            return false;
        }

        int index = map.get(val).iterator().next();

        int lastIndex = list.size() - 1;
        int lastElement = list.get(lastIndex);

        // Remove the selected index of val
        map.get(val).remove(index);

        // If index is not the last index
        if (index != lastIndex) {

            // Remove lastIndex from lastElement's index set
            map.get(lastElement).remove(lastIndex);

            // Move lastElement to index
            list.set(index, lastElement);

            // Update lastElement's new index
            map.get(lastElement).add(index);
        }

        // Remove last element from ArrayList
        list.remove(lastIndex);

        // Remove empty entry from HashMap
        if (map.get(val).isEmpty()) {
            map.remove(val);
        }

        return true;
    }

    public int getRandom() {

        int index = random.nextInt(list.size());

        return list.get(index);
    }
}