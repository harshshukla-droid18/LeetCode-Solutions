class Solution {
    public int[] closestPrimes(int left, int right) {

        boolean[] isPrime = new boolean[right + 1];

        for (int i = 2; i <= right; i++) {
            isPrime[i] = true;
        }

        // Sieve of Eratosthenes
        for (int i = 2; i * i <= right; i++) {

            if (isPrime[i]) {

                for (int j = i * i; j <= right; j += i) {
                    isPrime[j] = false;
                }
            }
        }

        int prevPrime = -1;
        int minDiff = Integer.MAX_VALUE;

        int[] answer = {-1, -1};

        // Find closest consecutive prime numbers
        for (int i = Math.max(2, left); i <= right; i++) {

            if (isPrime[i]) {

                if (prevPrime != -1) {

                    int diff = i - prevPrime;

                    if (diff < minDiff) {
                        minDiff = diff;

                        answer[0] = prevPrime;
                        answer[1] = i;
                    }

                    // Minimum possible gap between primes is 2
                    if (minDiff == 2) {
                        return answer;
                    }
                }

                prevPrime = i;
            }
        }

        return answer;
    }
}