/*
 * @lc app=leetcode id=846 lang=java
 *
 * [846] Hand of Straights
 */

// @lc code=start

import java.util.Arrays;
import java.util.TreeMap;

class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        int n = hand.length;
        if (n % groupSize != 0) {
            return false;
        }
        TreeMap<Integer, Integer> countMap = new TreeMap<>();
        for (int h : hand) {
            countMap.put(h, countMap.getOrDefault(h, 0) + 1);
        }
        while (!countMap.isEmpty()) {
            int first = countMap.firstKey();
            for (int i = 0; i < groupSize; i++) {
                int curr = first + i;
                if (!countMap.containsKey(curr)) {
                    return false;
                }
                countMap.put(curr, countMap.get(curr) - 1);
                if (countMap.get(curr) == 0) {
                    countMap.remove(curr);
                }
            }
        }
        return true;
    }
}
// @lc code=end

