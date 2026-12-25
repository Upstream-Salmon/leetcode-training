/*
 * @lc app=leetcode id=21 lang=java
 *
 * [21] Merge Two Sorted Lists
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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode();
        ListNode curr1 = list1, curr2 = list2, curr3 = dummy;
        while (curr1 != null && curr2 != null) {
            if (curr1.val <= curr2.val) {
                curr3.next = curr1;
                curr1 = curr1.next;
            } else {
                curr3.next = curr2;
                curr2 = curr2.next;
            }
            curr3 = curr3.next;
        }
        if (curr1 != null) {
            curr3.next = curr1;
        } else if (curr2 != null) {
            curr3.next = curr2;
        }
        return dummy.next;
    }
}
// @lc code=end
