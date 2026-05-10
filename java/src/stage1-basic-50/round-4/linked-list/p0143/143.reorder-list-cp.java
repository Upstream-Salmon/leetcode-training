/*
 * @lc app=leetcode id=143 lang=java
 *
 * [143] Reorder List
 */

// @lc code=start

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Definition for singly-linked list. public class ListNode { int val; ListNode next; ListNode() {}
 * ListNode(int val) { this.val = val; } ListNode(int val, ListNode next) { this.val = val;
 * this.next = next; } }
 */
class Solution {
    public void reorderList(ListNode head) {
        if (head == null || head.next == null || head.next.next == null)
            return;
        Deque<Integer> queue = new ArrayDeque<>();
        ListNode curr = head;
        while (curr != null) {
            queue.add(curr.val);
            curr = curr.next;
        }
        ListNode dummy = new ListNode(0);
        curr = dummy;
        while (!queue.isEmpty()) {
            Integer firstVal = queue.pollFirst();
            Integer secondVal = queue.pollLast();
            curr.next = new ListNode(firstVal);
            if (secondVal != null)
                curr.next.next = new ListNode(secondVal);
            curr = curr.next.next;
        }
        head.next = dummy.next;
    }
}
// @lc code=end

