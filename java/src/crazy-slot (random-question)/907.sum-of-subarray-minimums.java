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
        int n = arr.length;
        int MOD = 1_000_000_007;
        Deque<Integer> stack = new ArrayDeque<>();
        int[] rightEdge = new int[n];
        Arrays.fill(rightEdge, n);
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && arr[stack.peek()] > arr[i]) {
                rightEdge[stack.poll()] = i;
            }
            stack.push(i);
        }
        int[] leftEdge = new int[n];
        Arrays.fill(leftEdge, -1);
        stack.clear();
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && arr[stack.peek()] >= arr[i]) {
                leftEdge[stack.poll()] = i;
            }
            stack.push(i);
        }
        long res = 0;
        for (int i = 0; i < n; i++) {
            int combi = (i - leftEdge[i]) * (rightEdge[i] - i);
            long plus = (long) combi * arr[i] % MOD;
            res = (res + plus) % MOD;
        }
        return (int) res;
    }
}
// @lc code=end

