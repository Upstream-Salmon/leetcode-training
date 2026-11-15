/*
 * @lc app=leetcode id=25 lang=java
 *
 * [25] Reverse Nodes in k-Group
 */

// @lc code=start
/**
 * Definition for singly-linked list.
 * public class ListNode {
 * int val;
 * ListNode next;
 * ListNode() {}
 * ListNode(int val) { this.val = val; }
 * ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {

    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(0, head);
        ListNode prevGrpLast = dummy;
        while (true) {
            ListNode kthNode = getKthNode(prevGrpLast, k);
            if (kthNode == null) {
                return dummy.next;
            }
            ListNode nextGrpFirst = kthNode.next;

            ListNode prev = nextGrpFirst;
            ListNode curr = prevGrpLast.next;
            while (curr != nextGrpFirst) {
                ListNode temp = curr.next;
                curr.next = prev;
                prev = curr;
                curr = temp;
            }

            ListNode temp = prevGrpLast.next;
            prevGrpLast.next = kthNode;
            prevGrpLast = temp;
        }
    }

    private ListNode getKthNode(ListNode node, int k) {
        while (node != null && k > 0) {
            node = node.next;
            k--;
        }
        return node;
    }
}
// @lc code=end

// ListNode 1 -> 2 -> 3, k = 2 ex: 2 -> 1 -> 3
// prevGrpLast :dummy, kthNode :2,nextGrpFirst:3
// prev:3, curr:1
// temp : 2, 1 -> 3 prev : 1, curr:2
// temp : 3, 2 -> 1 -> 3, prev:2, curr:3
// temp: 1, dummy -> 2 -> 1 -> 3, prevGrpLast: 1

// 2
