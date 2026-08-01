/*
 * @lc app=leetcode id=25 lang=java
 *
 * [25] Reverse Nodes in k-Group
 */

// @lc code=start
/**
 * Definition for singly-linked list. public class ListNode { int val; ListNode next; ListNode() {}
 * ListNode(int val) { this.val = val; } ListNode(int val, ListNode next) { this.val = val;
 * this.next = next; } }
 */
class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(0, head);
        ListNode prevGroupLast = dummy;
        while (prevGroupLast != null) {
            ListNode kthNode = getKthNode(prevGroupLast, k);
            if (kthNode == null) {
                break;
            }
            ListNode nextGroupFirst = kthNode.next;

            ListNode prev = nextGroupFirst;
            ListNode curr = prevGroupLast.next;
            while (curr != nextGroupFirst) {
                ListNode temp = curr.next;
                curr.next = prev;
                prev = curr;
                curr = temp;
            }
            ListNode groupFirst = prevGroupLast.next;
            prevGroupLast.next = kthNode;
            prevGroupLast = groupFirst;
        }
        return dummy.next;
    }

    private ListNode getKthNode(ListNode node, int k) {
        while (k > 0 && node != null) {
            node = node.next;
            k--;
        }
        return node;
    }
}
// @lc code=end

