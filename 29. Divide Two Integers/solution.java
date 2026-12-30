
class Solution {
    public int divide(int dividend, int divisor) {

        // Handle integer overflow case
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }

        // Convert both numbers to positive long values
        long a = Math.abs((long) dividend);
        long b = Math.abs((long) divisor);

        long quotient = 0;

        // Determine the sign of the answer
        boolean negative = (dividend < 0) ^ (divisor < 0);

        while (a >= b) {

            long temp = b;
            long multiple = 1;

            // Find the largest doubled divisor
            while (a >= (temp << 1)) {
                temp = temp << 1;
                multiple = multiple << 1;
            }

            // Subtract and update quotient
            a = a - temp;
            quotient = quotient + multiple;
        }

        // Apply the correct sign
        if (negative) {
            quotient = -quotient;
        }

        return (int) quotient;
    }
}
