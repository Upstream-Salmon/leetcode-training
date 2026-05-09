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
            Node currNext = curr.next;
            curr.next = new Node(curr.val, currNext);
            curr = currNext;
        }
        curr = head;
        while (curr != null) {
            if (curr.random != null)
                curr.next.random = curr.random.next;
            curr = curr.next.next;
        }
        curr = head;
        Node copyHead = head.next;
        while (curr != null) {
            Node copyCurr = curr.next;
            Node currNext = copyCurr.next;
            curr.next = currNext;
            if (currNext != null) {
                copyCurr.next = currNext.next;
            } else {
                copyCurr.next = null;
            }

            curr = currNext;
            copyCurr = copyCurr.next;
        }
        return copyHead;
    }
}
// @lc code=end

