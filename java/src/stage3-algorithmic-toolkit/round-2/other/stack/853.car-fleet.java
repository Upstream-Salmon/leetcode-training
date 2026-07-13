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
        int[][] cars = new int[n][];
        for (int i = 0; i < n; i++) {
            cars[i] = new int[] {position[i], speed[i]};
        }
        Arrays.sort(cars, (a, b) -> Integer.compare(b[0], a[0]));
        double topFleetTime = 0;
        int fleetCount = 0;
        for (int i = 0; i < n; i++) {
            int[] car = cars[i];
            int carPos = car[0], carSpeed = car[1];
            double carTimeAtTarget = (double) (target - carPos) / carSpeed;
            if (carTimeAtTarget > topFleetTime) {
                topFleetTime = carTimeAtTarget;
                fleetCount++;
            }
        }
        return fleetCount;
    }
}
// @lc code=end

