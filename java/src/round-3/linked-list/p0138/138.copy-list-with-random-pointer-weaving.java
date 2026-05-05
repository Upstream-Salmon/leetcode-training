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

class Solution {
    public Node copyRandomList(Node head) {
        if (head == null)
            return null;
        Node curr = head;
        while (curr != null) {
            Node nextNode = curr.next;
            curr.next = new Node(curr.val, nextNode);
            curr = nextNode;
        }
        curr = head;
        while (curr != null) {
            if (curr.random != null)
                curr.next.random = curr.random.next;
            curr = curr.next.next;
        }
        Node first = head, second = head.next, result = head.next;
        while (first != null) {
            Node firstNext = first.next.next;
            Node secondNext = (second.next != null) ? second.next.next : null;
            first.next = firstNext;
            second.next = secondNext;
            first = firstNext;
            second = secondNext;
        }
        return result;
    }
}
// @lc code=end

