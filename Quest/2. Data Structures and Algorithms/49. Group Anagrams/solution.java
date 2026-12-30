
import java.util.*;

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        Map<String, List<String>> map = new HashMap<>();

        for (String str : strs) {

            int[] count = new int[26];

            // Calculate character frequency
            for (char ch : str.toCharArray()) {
                count[ch - 'a']++;
            }

            // Generate unique frequency key
            StringBuilder key = new StringBuilder();

            for (int frequency : count) {
                key.append(frequency).append('#');
            }

            String pattern = key.toString();

            // Add string to corresponding group
            map.computeIfAbsent(
                pattern,
                k -> new ArrayList<>()
            ).add(str);
        }

        return new ArrayList<>(map.values());
    }
}
