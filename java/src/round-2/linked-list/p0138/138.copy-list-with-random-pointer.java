/*
 * @lc app=leetcode id=138 lang=java
 *
 * [138] Copy List with Random Pointer
 */

// @lc code=start
/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if (head == null)
            return null;
        Node curr = head;
        while (curr != null) {
            Node next = curr.next;
            Node copyNode = new Node(curr.val);
            curr.next = copyNode;
            copyNode.next = next;
            curr = next;
        }

        curr = head;
        while (curr != null) {
            if (curr.random != null)
                curr.next.random = curr.random.next;
            curr = curr.next.next;
        }

        curr = head;
        Node dummy = new Node(0);
        Node copyCurr = dummy;
        while (curr != null) {
            Node copyNode = curr.next;
            Node nextOrigin = copyNode.next;
            copyCurr.next = copyNode;
            copyCurr = copyNode;
            curr.next = nextOrigin;
            curr = nextOrigin;
        }
        return dummy.next;
    }
}
// @lc code=end
