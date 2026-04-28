/*
 * @lc app=leetcode id=2 lang=java
 *
 * [2] Add Two Numbers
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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode currL1 = l1;
        ListNode currL2 = l2;
        ListNode dummy = new ListNode(0);
        ListNode currL3 = dummy;
        int nextDigit = 0;
        while (currL1 != null || currL2 != null || nextDigit != 0) {
            int val1 = (currL1 != null) ? currL1.val : 0;
            int val2 = (currL2 != null) ? currL2.val : 0;

            int currSum = val1 + val2 + nextDigit;
            int currDigit = (currSum) % 10;
            nextDigit = currSum / 10;

            currL3.next = new ListNode(currDigit);
            currL3 = currL3.next;

            if (currL1 != null)
                currL1 = currL1.next;
            if (currL2 != null)
                currL2 = currL2.next;
        }
        return dummy.next;
    }
}
// @lc code=end
