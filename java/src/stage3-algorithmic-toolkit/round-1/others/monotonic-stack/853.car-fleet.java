/*
 * @lc app=leetcode id=853 lang=java
 *
 * [853] Car Fleet
 */

// @lc code=start

import java.util.Arrays;

class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;
        if (n <= 1)
            return n;
        int[][] cars = new int[n][2];
        for (int i = 0; i < n; i++) {
            cars[i][0] = position[i];
            cars[i][1] = speed[i];
        }
        Arrays.sort(cars, (a, b) -> Integer.compare(b[0], a[0]));

        int fleetCount = 0;
        double maxTime = 0.0;

        for (int i = 0; i < n; i++) {
            double currTime = (double) (target - cars[i][0]) / cars[i][1];
            if (currTime > maxTime) {
                fleetCount++;
                maxTime = currTime;
            }
        }
        return fleetCount;
    }
}
// @lc code=end

