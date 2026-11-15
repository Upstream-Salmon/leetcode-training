/*
 * @lc app=leetcode id=146 lang=java
 *
 * [146] LRU Cache
 */

// @lc code=start

import java.util.HashMap;
import java.util.Map;

class LRUCache {
    private final int capacity;
    private Map<Integer, Node> map;
    private Node head;
    private Node tail;

    private class Node {
        private int key;
        private int value;
        private Node prev;
        private Node next;

        public Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap<>();
        this.head = new Node(-1, 0);
        this.tail = new Node(-1, 0);

        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        if (!map.containsKey(key)) {
            return -1;
        }
        Node node = map.get(key);
        removeNode(node);
        insertHead(node);
        return node.value;
    }

    public void put(int key, int value) {
        if (map.containsKey(key)) {
            Node node = map.get(key);
            node.value = value;
            removeNode(node);
            insertHead(node);
        } else {
            Node newNode = new Node(key, value);
            if (map.size() >= capacity) {
                Node lru = tail.prev;
                removeNode(lru);
                map.remove(lru.key);
            }
            map.put(key, newNode);
            insertHead(newNode);
        }
    }

    private void removeNode(Node node) {
        if (node == null) {
            return;
        }
        Node prevNode = node.prev;
        Node nextNode = node.next;
        prevNode.next = nextNode;
        nextNode.prev = prevNode;
    }

    private void insertHead(Node node) {
        Node firstNode = head.next;
        head.next = node;
        node.next = firstNode;
        firstNode.prev = node;
        node.prev = head;
    }
}

/**
 * Your LRUCache object will be instantiated and called as such: LRUCache obj = new
 * LRUCache(capacity); int param_1 = obj.get(key); obj.put(key,value);
 */
// @lc code=end


// LRUCashe cap:1, put(1, 1), put(2, 2), get(1),get(2) ,put(2,3)
// map : 1
// map -> (1, 1)
// head -> 1 -> tail
// map -> (2, 2)
// head -> 2 -> head;
// return -1;
// return 2
// head -> (2,3) -> tail
