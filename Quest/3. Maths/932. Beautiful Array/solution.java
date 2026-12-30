import java.util.*;

class Solution {
    public int[] beautifulArray(int n) {
        List<Integer> result = new ArrayList<>();
        result.add(1);

        while (result.size() < n) {
            List<Integer> next = new ArrayList<>();

            // Generate odd numbers
            for (int num : result) {
                int value = 2 * num - 1;

                if (value <= n) {
                    next.add(value);
                }
            }

            // Generate even numbers
            for (int num : result) {
                int value = 2 * num;

                if (value <= n) {
                    next.add(value);
                }
            }

            result = next;
        }

        int[] answer = new int[n];

        for (int i = 0; i < n; i++) {
            answer[i] = result.get(i);
        }

        return answer;
    }
}