
import java.util.*;

class Solution {

    public String removeDuplicates(String s, int k) {

        Deque<int[]> stack = new ArrayDeque<>();

        for (char ch : s.toCharArray()) {

            if (!stack.isEmpty() && stack.peek()[0] == ch) {

                stack.peek()[1]++;

                if (stack.peek()[1] == k) {
                    stack.pop();
                }

            } else {

                stack.push(new int[]{ch, 1});
            }
        }

        StringBuilder result = new StringBuilder();

        while (!stack.isEmpty()) {

            int[] current = stack.removeLast();

            for (int i = 0; i < current[1]; i++) {
                result.append((char) current[0]);
            }
        }

        return result.toString();
    }
}
