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
        if (head == null)
            return null;
        Map<Node, Node> map = new HashMap<>();
        Node curr = head;
        while (curr != null) {
            Node copyCurr = copy(curr, map);
            copyCurr.next = copy(curr.next, map);
            copyCurr.random = copy(curr.random, map);

            curr = curr.next;
        }
        return map.get(head);
    }

    private Node copy(Node node, Map<Node, Node> map) {
        if (node == null)
            return null;
        return map.computeIfAbsent(node, k -> new Node(k.val));
    }
}
// @lc code=end

