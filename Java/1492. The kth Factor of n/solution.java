class Solution {
    public int kthFactor(int n, int k) {

        // First pass: Find smaller factors
        for (int i = 1; i * i <= n; i++) {

            if (n % i == 0) {

                k--;

                if (k == 0) {
                    return i;
                }
            }
        }

        // Second pass: Find larger factors in reverse order
        for (int i = (int) Math.sqrt(n); i >= 1; i--) {

            if (n % i == 0) {

                int largerFactor = n / i;

                // Avoid counting square root twice
                if (largerFactor != i) {

                    k--;

                    if (k == 0) {
                        return largerFactor;
                    }
                }
            }
        }

        return -1;
    }
}