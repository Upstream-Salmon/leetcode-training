/*
 * @lc app=leetcode id=904 lang=java
 *
 * [904] Fruit Into Baskets
 */

// @lc code=start

import java.util.HashMap;
import java.util.Map;

class Solution {
    public int totalFruit(int[] fruits) {
        Map<Integer, Integer> map = new HashMap<>();
        int n = fruits.length;
        int left = 0, maxNum = 0;
        for (int right = 0; right < n; right++) {
            int rightFruit = fruits[right];
            map.put(rightFruit, map.getOrDefault(rightFruit, 0) + 1);
            while (map.size() > 2) {
                int leftFruite = fruits[left];
                map.put(leftFruite, map.get(leftFruite) - 1);
                if (map.get(leftFruite) == 0) {
                    map.remove(leftFruite);
                }
                left++;
            }
            maxNum = Math.max(maxNum, right - left + 1);
        }
        return maxNum;
    }
}
// @lc code=end

