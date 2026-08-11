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
        Deque<Integer> stack = new ArrayDeque<>();
        int n = nums.length;
        int[] res = new int[n];
        Arrays.fill(res, -1);
        for (int i = 0; i < 2 * n; i++) {
            int normalizeIdx = i % n;
            while (!stack.isEmpty() && nums[stack.peek()] < nums[normalizeIdx]) {
                res[stack.pop()] = nums[normalizeIdx];
            }
            stack.push(normalizeIdx);
        }
        return res;
    }
}
// @lc code=end

