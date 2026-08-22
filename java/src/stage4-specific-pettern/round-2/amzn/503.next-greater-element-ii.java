/*
 * @lc app=leetcode id=503 lang=java
 *
 * [503] Next Greater Element II
 */

// @lc code=start

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];
        Arrays.fill(res, -1);
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < 2 * n; i++) {
            int normalizedIdx = i % n;
            while (!stack.isEmpty() && nums[stack.peek()] < nums[normalizedIdx]) {
                int prev = stack.pop();
                res[prev] = nums[normalizedIdx];
            }
            if (i < n)
                stack.push(normalizedIdx);
        }
        return res;
    }
}
// @lc code=end

