class NumArray {

    private int[] segmentTree;
    private int n;

    public NumArray(int[] nums) {

        n = nums.length;

        segmentTree = new int[4 * n];

        buildTree(nums, 0, 0, n - 1);
    }

    // Build Segment Tree
    private void buildTree(int[] nums, int treeIndex,
                           int start, int end) {

        if (start == end) {
            segmentTree[treeIndex] = nums[start];
            return;
        }

        int mid = start + (end - start) / 2;

        buildTree(nums, 2 * treeIndex + 1, start, mid);

        buildTree(nums, 2 * treeIndex + 2, mid + 1, end);

        segmentTree[treeIndex] =
            segmentTree[2 * treeIndex + 1] +
            segmentTree[2 * treeIndex + 2];
    }

    // Update an element
    public void update(int index, int val) {

        updateTree(0, 0, n - 1, index, val);
    }

    private void updateTree(int treeIndex, int start,
                            int end, int index, int val) {

        if (start == end) {
            segmentTree[treeIndex] = val;
            return;
        }

        int mid = start + (end - start) / 2;

        if (index <= mid) {

            updateTree(
                2 * treeIndex + 1,
                start,
                mid,
                index,
                val
            );

        } else {

            updateTree(
                2 * treeIndex + 2,
                mid + 1,
                end,
                index,
                val
            );
        }

        // Recalculate parent sum
        segmentTree[treeIndex] =
            segmentTree[2 * treeIndex + 1] +
            segmentTree[2 * treeIndex + 2];
    }

    // Query range sum
    public int sumRange(int left, int right) {

        return queryTree(0, 0, n - 1, left, right);
    }

    private int queryTree(int treeIndex, int start,
                          int end, int left, int right) {

        // No overlap
        if (start > right || end < left) {
            return 0;
        }

        // Complete overlap
        if (start >= left && end <= right) {
            return segmentTree[treeIndex];
        }

        // Partial overlap
        int mid = start + (end - start) / 2;

        int leftSum = queryTree(
            2 * treeIndex + 1,
            start,
            mid,
            left,
            right
        );

        int rightSum = queryTree(
            2 * treeIndex + 2,
            mid + 1,
            end,
            left,
            right
        );

        return leftSum + rightSum;
    }
}