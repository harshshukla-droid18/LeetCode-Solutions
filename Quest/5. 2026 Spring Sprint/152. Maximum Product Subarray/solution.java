
class Solution {
    public int maxProduct(int[] nums) {

        int maxProduct = nums[0];
        int minProduct = nums[0];
        int result = nums[0];

        for (int i = 1; i < nums.length; i++) {

            int num = nums[i];

            int tempMax = maxProduct;
            int tempMin = minProduct;

            maxProduct = Math.max(
                num,
                Math.max(num * tempMax, num * tempMin)
            );

            minProduct = Math.min(
                num,
                Math.min(num * tempMax, num * tempMin)
            );

            result = Math.max(result, maxProduct);
        }

        return result;
    }
}
