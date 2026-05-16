/*
 * @lc app=leetcode id=312 lang=java
 *
 * [312] Burst Balloons
 */

// @lc code=start
class Solution {
    public int maxCoins(int[] nums) {
        int n = nums.length;
        int[] arr = new int[n + 2];
        arr[0] = 1;
        arr[n + 1] = 1;
        System.arraycopy(nums, 0, arr, 1, n);
        int memo[][] = new int[n + 2][n + 2];
        return dfs(arr, 1, n, memo);
    }

    private int dfs(int[] arr, int left, int right, int[][] memo) {
        if (left > right)
            return 0;
        if (memo[left][right] > 0)
            return memo[left][right];
        int max = 0;
        for (int i = left; i <= right; i++) {
            int gain = arr[i] * arr[left - 1] * arr[right + 1];
            int total = dfs(arr, left, i - 1, memo) + dfs(arr, i + 1, right, memo) + gain;
            max = Math.max(max, total);
        }
        memo[left][right] = max;
        return max;
    }
}
// @lc code=end

