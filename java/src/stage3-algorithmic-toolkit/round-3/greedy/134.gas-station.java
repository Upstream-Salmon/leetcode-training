/*
 * @lc app=leetcode id=134 lang=java
 *
 * [134] Gas Station
 */

// @lc code=start
class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int totalGas = 0, totalCost = 0;
        int n = gas.length;
        for (int i = 0; i < n; i++) {
            totalGas += gas[i];
            totalCost += cost[i];
        }
        if (totalCost > totalGas) {
            return -1;
        }
        int tank = 0, st = 0;
        for (int i = 0; i < n; i++) {
            int netGas = gas[i] - cost[i];
            tank += netGas;
            if (tank < 0) {
                tank = 0;
                st = i + 1;
            }
        }
        return st;
    }
}
// @lc code=end

