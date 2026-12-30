class Solution {

    public int findKthNumber(int n, int k) {

        int current = 1;
        k--; // First number 1 already selected

        while (k > 0) {

            int steps = countSteps(current, current + 1, n);

            if (steps <= k) {

                // Skip entire subtree
                current++;
                k -= steps;

            } else {

                // Move deeper into current subtree
                current *= 10;
                k--;
            }
        }

        return current;
    }

    private int countSteps(long prefix, long next, int n) {

        int steps = 0;

        while (prefix <= n) {

            steps += (int) (
                Math.min((long) n + 1, next) - prefix
            );

            prefix *= 10;
            next *= 10;
        }

        return steps;
    }
}