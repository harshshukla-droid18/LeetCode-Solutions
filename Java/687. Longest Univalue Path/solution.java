class Solution {

    private int maxLength = 0;

    public int longestUnivaluePath(TreeNode root) {

        dfs(root);

        return maxLength;
    }

    private int dfs(TreeNode node) {

        if (node == null) {
            return 0;
        }

        int leftLength = dfs(node.left);
        int rightLength = dfs(node.right);

        int leftPath = 0;
        int rightPath = 0;

        // Check whether left child has same value
        if (node.left != null &&
            node.left.val == node.val) {

            leftPath = leftLength + 1;
        }

        // Check whether right child has same value
        if (node.right != null &&
            node.right.val == node.val) {

            rightPath = rightLength + 1;
        }

        // Longest path passing through current node
        maxLength = Math.max(
            maxLength,
            leftPath + rightPath
        );

        // Return longest one-sided path to parent
        return Math.max(leftPath, rightPath);
    }
}