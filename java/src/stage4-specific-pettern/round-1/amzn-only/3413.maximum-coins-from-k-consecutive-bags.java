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
        long maxCoins = 0, currCoin = 0;
        int n = coins.length;
        int j = 0;
        for (int i = 0; i < n; i++) {
            j = Math.max(j, i);
            long currRight = (long) coins[i][0] + k - 1;
            while (j < n && coins[j][1] <= currRight) {
                currCoin += (long) (coins[j][1] - coins[j][0] + 1) * coins[j][2];
                j++;
            }
            long partial = 0;
            if (j < n && coins[j][0] <= currRight) {
                partial = (long) (currRight - coins[j][0] + 1) * coins[j][2];
            }
            maxCoins = Math.max(maxCoins, currCoin + partial);
            if (j > i)
                currCoin -= (long) (coins[i][1] - coins[i][0] + 1) * coins[i][2];
        }
        j = 0;
        currCoin = 0;
        for (int i = 0; i < n; i++) {
            long currLeft = (long) coins[i][1] - k + 1;
            currCoin += (long) (coins[i][1] - coins[i][0] + 1) * coins[i][2];
            while (j <= i && coins[j][1] < currLeft) {
                currCoin -= (long) (coins[j][1] - coins[j][0] + 1) * coins[j][2];
                j++;
            }
            long partial = 0;
            if (j <= i && coins[j][0] < currLeft) {
                partial = (long) (currLeft - coins[j][0]) * coins[j][2];
            }
            maxCoins = Math.max(maxCoins, currCoin - partial);
        }
        return maxCoins;
    }
}
// @lc code=end

