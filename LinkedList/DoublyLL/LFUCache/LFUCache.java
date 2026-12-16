package LinkedList.DoublyLL.LFUCache;
import java.util.*;
class LFUCache {

    class Node {
        Node next, prev;
        int key, val, useCount = 1;

        Node(int key, int val) {
            this.key = key;
            this.val = val;
        }
    }

    // Doubly Linked List for maintaining LRU order
    // among nodes having the SAME frequency.
    class DLL {
        Node head, tail;
        int size;

        DLL() {
            // Dummy nodes avoid special cases during insertion/deletion.
            head = new Node(-1, -1);
            tail = new Node(-1, -1);

            head.next = tail;
            tail.prev = head;
        }

        // Newly accessed/inserted nodes go to the front (MRU).
        public void addFront(Node node) {
            node.next = head.next;
            node.prev = head;

            head.next.prev = node;
            head.next = node;

            size++;
        }

        // Removes a specific node in O(1).
        // We already have the node reference, so no traversal is needed.
        public void remove(Node node) {
            node.prev.next = node.next;
            node.next.prev = node.prev;

            size--;
        }
    }

    // Maps key -> actual Node for O(1) lookup.
    Map<Integer, Node> keyNode;

    // Maps frequency -> DLL containing all nodes with that frequency.
    // Each DLL maintains LRU order within that frequency.
    Map<Integer, DLL> useCountMap;

    int capacity, minUseCount;

    public LFUCache(int capacity) {
        this.capacity = capacity;

        keyNode = new HashMap<>();
        useCountMap = new HashMap<>();
    }

    public int get(int key) {
        // Key doesn't exist.
        if (!keyNode.containsKey(key)) return -1;

        Node node = keyNode.get(key);

        // Accessing a node increases its frequency
        // and makes it the most recently used in its new frequency list.
        update(node);

        return node.val;
    }

    public void put(int key, int value) {

        // Zero capacity means we cannot store anything.
        if (capacity == 0) return;

        Node node = keyNode.get(key);

        // Existing key: update its value and frequency.
        // Updating an existing key also counts as usage.
        if (node != null) {
            node.val = value;
            update(node);
            return;
        }

        // Cache is full: evict the least frequently used node.
        if (keyNode.size() == capacity) {

            // minUseCount identifies the frequency to evict from.
            DLL minList = useCountMap.get(minUseCount);

            // Within the minimum frequency, the last node is LRU.
            Node evict = minList.tail.prev;

            minList.remove(evict);
            keyNode.remove(evict.key);

            // Clean up the empty frequency list.
            if (minList.size == 0) {
                useCountMap.remove(minUseCount);
            }
        }

        // New nodes always start with frequency 1.
        node = new Node(key, value);
        keyNode.put(key, node);

        // Get or create the DLL for frequency 1.
        DLL list = useCountMap.get(1);

        if (list == null) {
            list = new DLL();
            useCountMap.put(1, list);
        }

        // Newly inserted node becomes MRU in frequency 1.
        list.addFront(node);

        // A newly inserted node has frequency 1,
        // so the minimum frequency resets to 1.
        minUseCount = 1;
    }

    private void update(Node node) {

        // Find the DLL where this node currently belongs.
        DLL oldList = useCountMap.get(node.useCount);

        // Remove it because its frequency is about to change.
        oldList.remove(node);

        // If the old frequency was the minimum and its list is now empty,
        // the minimum frequency increases by one.
        //
        // Why +1 is sufficient:
        // This node itself moves to old frequency + 1.
        // Therefore, that frequency cannot be empty.
        if (node.useCount == minUseCount && oldList.size == 0) {
            useCountMap.remove(node.useCount);
            minUseCount++;
        } else if (oldList.size == 0) {
            // No nodes remain at this frequency.
            useCountMap.remove(node.useCount);
        }

        // Increment the node's frequency.
        node.useCount++;

        // Find or create the DLL for its new frequency.
        DLL newList = useCountMap.get(node.useCount);

        if (newList == null) {
            newList = new DLL();
            useCountMap.put(node.useCount, newList);
        }

        // Add to front because this node was just accessed (MRU).
        newList.addFront(node);
    }
}
