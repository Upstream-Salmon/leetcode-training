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
            map.put(curr, new Node(curr.val));
            curr = curr.next;
        }
        curr = head;
        while (curr != null) {
            Node copyCurr = map.get(curr);
            Node copyNext = map.get(curr.next);
            Node copyRandom = map.get(curr.random);
            copyCurr.next = copyNext;
            copyCurr.random = copyRandom;
            curr = curr.next;
        }
        return map.get(head);
    }
}
// @lc code=end

