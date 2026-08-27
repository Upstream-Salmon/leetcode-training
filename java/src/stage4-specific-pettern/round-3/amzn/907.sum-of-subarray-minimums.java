/*
 * @lc app=leetcode id=907 lang=java
 *
 * [907] Sum of Subarray Minimums
 */

// @lc code=start

import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int sumSubarrayMins(int[] arr) {
        long MOD = 1_000_000_007;
        Deque<Integer> stack = new ArrayDeque<>();
        int n = arr.length;
        int[] leftMin = new int[n];
        int[] rightMin = new int[n];
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && arr[stack.peek()] > arr[i]) {
                stack.pop();
            }
            leftMin[i] = (stack.isEmpty()) ? -1 : stack.peek();
            stack.push(i);
        }
        stack.clear();
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && arr[stack.peek()] >= arr[i]) {
                stack.pop();
            }
            rightMin[i] = stack.isEmpty() ? n : stack.peek();
            stack.push(i);
        }
        long res = 0;
        for (int i = 0; i < n; i++) {
            long count = (long) (rightMin[i] - i) * (i - leftMin[i]) % MOD;
            res = (res + count * arr[i]) % MOD;
        }
        return (int) res;
    }
}
// @lc code=end

// -1, -1, 1, 2
// 1,4,4,4
