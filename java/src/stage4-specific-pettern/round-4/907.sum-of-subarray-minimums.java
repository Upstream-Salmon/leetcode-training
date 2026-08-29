/*
 * @lc app=leetcode id=907 lang=java
 *
 * [907] Sum of Subarray Minimums
 */

// @lc code=start

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

class Solution {
    public int sumSubarrayMins(int[] arr) {
        Deque<Integer> stack = new ArrayDeque<>();
        int n = arr.length;
        int[] leftMin = new int[n];
        int[] rightMin = new int[n];
        Arrays.fill(leftMin, -1);
        Arrays.fill(rightMin, n);
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && arr[stack.peek()] > arr[i]) {
                int currIdx = stack.pop();
                rightMin[currIdx] = i;
            }
            stack.push(i);
        }
        stack.clear();
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && arr[stack.peek()] >= arr[i]) {
                leftMin[stack.pop()] = i;
            }
            stack.push(i);
        }
        long count = 0;
        int MOD = 1_000_000_007;
        for (int i = 0; i < n; i++) {
            long combination = (long) (i - leftMin[i]) * (rightMin[i] - i);
            count = (count + combination * arr[i]) % MOD;
        }
        return (int) count;
    }
}
// @lc code=end

