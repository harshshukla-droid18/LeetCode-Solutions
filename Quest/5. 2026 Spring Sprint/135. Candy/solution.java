class Solution {
    public int candy(int[] ratings) {

        int n = ratings.length;

        int[] candies = new int[n];

        // Initially give every child 1 candy
        for (int i = 0; i < n; i++) {
            candies[i] = 1;
        }

        // Left to Right
        // Higher rating than left neighbor => more candies
        for (int i = 1; i < n; i++) {

            if (ratings[i] > ratings[i - 1]) {
                candies[i] = candies[i - 1] + 1;
            }
        }

        // Right to Left
        // Higher rating than right neighbor => more candies
        for (int i = n - 2; i >= 0; i--) {

            if (ratings[i] > ratings[i + 1]) {

                candies[i] = Math.max(
                    candies[i],
                    candies[i + 1] + 1
                );
            }
        }

        // Calculate minimum total candies
        int totalCandies = 0;

        for (int candy : candies) {
            totalCandies += candy;
        }

        return totalCandies;
    }
}