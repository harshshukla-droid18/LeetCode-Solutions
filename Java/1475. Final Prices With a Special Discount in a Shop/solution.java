
import java.util.*;

class Solution {
    public int[] finalPrices(int[] prices) {
        int n = prices.length;
        int[] answer = prices.clone();

        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {

            while (!stack.isEmpty() &&
                   prices[stack.peek()] >= prices[i]) {

                int index = stack.pop();

                answer[index] = prices[index] - prices[i];
            }

            stack.push(i);
        }

        return answer;
    }
}