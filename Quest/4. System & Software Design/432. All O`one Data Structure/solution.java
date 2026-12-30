import java.util.*;

class AllOne {

    class Node {
        int count;
        HashSet<String> keys;
        Node prev, next;

        Node(int count) {
            this.count = count;
            this.keys = new HashSet<>();
        }
    }

    private HashMap<String, Node> map;
    private Node head, tail;

    public AllOne() {

        map = new HashMap<>();

        head = new Node(0);
        tail = new Node(0);

        head.next = tail;
        tail.prev = head;
    }

    public void inc(String key) {

        if (!map.containsKey(key)) {

            Node first = head.next;

            if (first == tail || first.count != 1) {
                Node newNode = new Node(1);
                addAfter(head, newNode);
                first = newNode;
            }

            first.keys.add(key);
            map.put(key, first);

        } else {

            Node current = map.get(key);
            Node nextNode = current.next;

            int newCount = current.count + 1;

            if (nextNode == tail || nextNode.count != newCount) {
                Node newNode = new Node(newCount);
                addAfter(current, newNode);
                nextNode = newNode;
            }

            nextNode.keys.add(key);
            map.put(key, nextNode);

            current.keys.remove(key);

            if (current.keys.isEmpty()) {
                removeNode(current);
            }
        }
    }

    public void dec(String key) {

        Node current = map.get(key);

        if (current.count == 1) {

            map.remove(key);

        } else {

            Node prevNode = current.prev;
            int newCount = current.count - 1;

            if (prevNode == head || prevNode.count != newCount) {
                Node newNode = new Node(newCount);
                addAfter(prevNode, newNode);
                prevNode = newNode;
            }

            prevNode.keys.add(key);
            map.put(key, prevNode);
        }

        current.keys.remove(key);

        if (current.keys.isEmpty()) {
            removeNode(current);
        }
    }

    public String getMaxKey() {

        if (tail.prev == head) {
            return "";
        }

        return tail.prev.keys.iterator().next();
    }

    public String getMinKey() {

        if (head.next == tail) {
            return "";
        }

        return head.next.keys.iterator().next();
    }

    private void addAfter(Node prevNode, Node newNode) {

        newNode.next = prevNode.next;
        newNode.prev = prevNode;

        prevNode.next.prev = newNode;
        prevNode.next = newNode;
    }

    private void removeNode(Node node) {

        node.prev.next = node.next;
        node.next.prev = node.prev;
    }
}