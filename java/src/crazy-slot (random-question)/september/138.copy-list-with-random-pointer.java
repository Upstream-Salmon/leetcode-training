/*
 * @lc app=leetcode id=138 lang=java
 *
 * [138] Copy List with Random Pointer
 */

// @lc code=start
/*
 * // Definition for a Node. class Node { int val; Node next; Node random;
 * 
 * public Node(int val) { this.val = val; this.next = null; this.random = null; } }
 */

import java.util.HashMap;

class Solution {
    public Node copyRandomList(Node head) {
        return getCpOrCreate(head, new HashMap<>());
    }

    private Node getCpOrCreate(Node node, Map<Node, Node> map) {
        if (node == null) {
            return null;
        }
        if (map.containsKey(node)) {
            return map.get(node);
        } else {
            Node cpNode = new Node(node.val);
            map.put(node, cpNode);
            cpNode.next = getCpOrCreate(node.next, map);
            cpNode.random = getCpOrCreate(node.random, map);
            return cpNode;
        }
    }
}
// @lc code=end

