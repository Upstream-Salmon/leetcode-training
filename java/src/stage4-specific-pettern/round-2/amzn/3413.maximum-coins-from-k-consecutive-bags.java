/*
 * @lc app=leetcode id=3413 lang=java
 *
 * [3413] Maximum Coins From K Consecutive Bags
 */

// @lc code=start

import java.util.Arrays;

class Solution {
    public long maximumCoins(int[][] coins, int k) {
        Arrays.sort(coins, (a, b) -> Integer.compare(a[0], b[0]));
        int n = coins.length;
        long maxCoins = 0, currCoins = 0;
        int j = 0;
        for (int i = 0; i < n; i++) {
            if (j < i) {
                j = i;
                // currCoins = 0;
            }
            while (j < n && coins[j][1] <= coins[i][0] + k - 1) {
                currCoins += (long) (coins[j][1] - coins[j][0] + 1) * coins[j][2];
                j++;
            }
            long partial = 0;
            if (j < n && coins[j][0] <= coins[i][0] + k - 1) {
                partial = (long) (coins[i][0] + k - coins[j][0]) * coins[j][2];
            }
            maxCoins = Math.max(maxCoins, currCoins + partial);
            if (j > i) {
                currCoins -= (long) (coins[i][1] - coins[i][0] + 1) * coins[i][2];
            }
        }
        j = n - 1;
        currCoins = 0;
        for (int i = n - 1; i >= 0; i--) {
            if (j > i) {
                j = i;
                // currCoins = 0;
            }
            while (j >= 0 && coins[j][0] >= coins[i][1] - k + 1) {
                currCoins += (long) (coins[j][1] - coins[j][0] + 1) * coins[j][2];
                j--;
            }
            long partial = 0;
            if (j >= 0 && coins[j][1] >= coins[i][1] - k + 1) {
                partial = (long) (coins[j][1] - (coins[i][1] - k + 1) + 1) * coins[j][2];
            }
            maxCoins = Math.max(maxCoins, currCoins + partial);
            if (j < i) {
                currCoins -= (long) (coins[i][1] - coins[i][0] + 1) * coins[i][2];
            }
        }
        return maxCoins;
    }
}
// @lc code=end

