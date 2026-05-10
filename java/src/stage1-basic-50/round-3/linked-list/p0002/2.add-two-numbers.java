/*
 * @lc app=leetcode id=2 lang=java
 *
 * [2] Add Two Numbers
 */

// @lc code=start
/**
 * Definition for singly-linked list. public class ListNode { int val; ListNode next; ListNode() {}
 * ListNode(int val) { this.val = val; } ListNode(int val, ListNode next) { this.val = val;
 * this.next = next; } }
 */
class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode curr1 = l1, curr2 = l2, dummy = new ListNode();
        ListNode sumCurr = dummy;
        int carry = 0;
        while (curr1 != null || curr2 != null || carry == 1) {
            int v1 = (curr1 != null) ? curr1.val : 0;
            int v2 = (curr2 != null) ? curr2.val : 0;
            int sum = v1 + v2 + carry;
            carry = sum / 10;
            sumCurr.next = new ListNode(sum % 10);
            if (curr1 != null)
                curr1 = curr1.next;
            if (curr2 != null)
                curr2 = curr2.next;
            sumCurr = sumCurr.next;
        }
        return dummy.next;
    }
}
// @lc code=end

