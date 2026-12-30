import java.util.*;

class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        // Duplicate elements ko adjacent lane ke liye sort
        Arrays.sort(nums);

        backtrack(nums, 0, current, result);

        return result;
    }

    private void backtrack(int[] nums, int start,
                           List<Integer> current,
                           List<List<Integer>> result) {

        // Current subset ko result mein add karo
        result.add(new ArrayList<>(current));

        for (int i = start; i < nums.length; i++) {

            // Same level par duplicate element skip karo
            if (i > start && nums[i] == nums[i - 1]) {
                continue;
            }

            current.add(nums[i]);

            backtrack(nums, i + 1, current, result);

            // Backtracking
            current.remove(current.size() - 1);
        }
    }
}