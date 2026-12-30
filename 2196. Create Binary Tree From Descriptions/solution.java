import java.util.*;

class Solution {
    public TreeNode createBinaryTree(int[][] descriptions) {

        Map<Integer, TreeNode> map = new HashMap<>();
        Set<Integer> children = new HashSet<>();

        for (int[] description : descriptions) {

            int parentVal = description[0];
            int childVal = description[1];
            int isLeft = description[2];

            // Create parent node if it doesn't exist
            map.putIfAbsent(parentVal, new TreeNode(parentVal));

            // Create child node if it doesn't exist
            map.putIfAbsent(childVal, new TreeNode(childVal));

            TreeNode parent = map.get(parentVal);
            TreeNode child = map.get(childVal);

            // Connect parent and child
            if (isLeft == 1) {
                parent.left = child;
            } else {
                parent.right = child;
            }

            // Mark child as having a parent
            children.add(childVal);
        }

        // Root is the node that never appears as a child
        for (int value : map.keySet()) {
            if (!children.contains(value)) {
                return map.get(value);
            }
        }

        return null;
    }
}