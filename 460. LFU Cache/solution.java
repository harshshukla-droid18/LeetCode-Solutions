import java.util.HashMap;
import java.util.Map;

class LFUCache {

    class Node {
        int key;
        int value;
        int freq;
        Node prev;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
            this.freq = 1;
        }
    }

    class DoublyLinkedList {
        Node head;
        Node tail;
        int size;

        DoublyLinkedList() {
            head = new Node(0, 0);
            tail = new Node(0, 0);

            head.next = tail;
            tail.prev = head;
            size = 0;
        }

        void addNode(Node node) {
            node.prev = tail.prev;
            node.next = tail;

            tail.prev.next = node;
            tail.prev = node;

            size++;
        }

        void removeNode(Node node) {
            node.prev.next = node.next;
            node.next.prev = node.prev;

            size--;
        }

        Node removeLRU() {
            if (size == 0) {
                return null;
            }

            Node lru = head.next;
            removeNode(lru);

            return lru;
        }

        boolean isEmpty() {
            return size == 0;
        }
    }

    private Map<Integer, Node> keyToNode;
    private Map<Integer, DoublyLinkedList> freqToList;

    private int capacity;
    private int minFreq;

    public LFUCache(int capacity) {
        this.capacity = capacity;
        this.minFreq = 0;

        keyToNode = new HashMap<>();
        freqToList = new HashMap<>();
    }

    private void increaseFrequency(Node node) {

        int oldFreq = node.freq;

        DoublyLinkedList oldList = freqToList.get(oldFreq);
        oldList.removeNode(node);

        if (oldFreq == minFreq && oldList.isEmpty()) {
            minFreq++;
        }

        node.freq++;

        DoublyLinkedList newList =
            freqToList.computeIfAbsent(
                node.freq,
                k -> new DoublyLinkedList()
            );

        newList.addNode(node);
    }

    public int get(int key) {

        if (!keyToNode.containsKey(key)) {
            return -1;
        }

        Node node = keyToNode.get(key);

        increaseFrequency(node);

        return node.value;
    }

    public void put(int key, int value) {

        if (capacity == 0) {
            return;
        }

        if (keyToNode.containsKey(key)) {

            Node node = keyToNode.get(key);

            node.value = value;

            increaseFrequency(node);

            return;
        }

        if (keyToNode.size() == capacity) {

            DoublyLinkedList minList =
                freqToList.get(minFreq);

            Node lru = minList.removeLRU();

            keyToNode.remove(lru.key);
        }

        Node newNode = new Node(key, value);

        DoublyLinkedList list =
            freqToList.computeIfAbsent(
                1,
                k -> new DoublyLinkedList()
            );

        list.addNode(newNode);

        keyToNode.put(key, newNode);

        minFreq = 1;
    }
}