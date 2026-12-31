import java.util.*;

class Solution {
    private Map<Node, Node> visited = new HashMap<>();

    public Node cloneGraph(Node node) {

        if (node == null) {
            return null;
        }

        // If node is already cloned, return its clone
        if (visited.containsKey(node)) {
            return visited.get(node);
        }

        // Create a clone of current node
        Node clone = new Node(node.val);

        // Store mapping before visiting neighbors
        visited.put(node, clone);

        // Clone all neighbors
        for (Node neighbor : node.neighbors) {
            clone.neighbors.add(cloneGraph(neighbor));
        }

        return clone;
    }
}