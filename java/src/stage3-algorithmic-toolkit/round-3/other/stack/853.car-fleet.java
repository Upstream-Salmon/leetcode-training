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
        int[][] cars = new int[n][2];
        for (int i = 0; i < n; i++) {
            cars[i][0] = position[i];
            cars[i][1] = speed[i];
        }
        Arrays.sort(cars, (a, b) -> Integer.compare(b[0], a[0]));
        double topFleetAtTarget = 0;
        int fleetCount = 0;
        for (int[] car : cars) {
            int carPos = car[0], carSpeed = car[1];
            double carAtTarget = (double) (target - carPos) / carSpeed;
            if (carAtTarget > topFleetAtTarget) {
                fleetCount++;
                topFleetAtTarget = carAtTarget;
            }
        }
        return fleetCount;
    }
}
// @lc code=end

