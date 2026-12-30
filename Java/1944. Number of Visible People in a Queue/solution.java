
import java.util.*;

class Solution {

    public int[] canSeePersonsCount(int[] heights) {

        int n = heights.length;

        int[] answer = new int[n];

        Stack<Integer> stack = new Stack<>();

        // Traverse from right to left
        for (int i = n - 1; i >= 0; i--) {

            // Count all shorter people
            while (!stack.isEmpty() &&
                   stack.peek() < heights[i]) {

                stack.pop();
                answer[i]++;
            }

            // First taller person is also visible
            if (!stack.isEmpty()) {
                answer[i]++;
            }

            // Add current person's height
            stack.push(heights[i]);
        }

        return answer;
    }
}
