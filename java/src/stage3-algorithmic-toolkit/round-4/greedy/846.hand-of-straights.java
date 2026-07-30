/*
 * @lc app=leetcode id=846 lang=java
 *
 * [846] Hand of Straights
 */

// @lc code=start

import java.util.TreeMap;

class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        int n = hand.length;
        if (n % groupSize != 0) {
            return false;
        }
        TreeMap<Integer, Integer> treeMap = new TreeMap<>();
        for (int i = 0; i < n; i++) {
            treeMap.put(hand[i], treeMap.getOrDefault(hand[i], 0) + 1);
        }
        while (!treeMap.isEmpty()) {
            int groupFirstKey = treeMap.firstKey();
            for (int i = 0; i < groupSize; i++) {
                int currKey = groupFirstKey + i;
                if (!treeMap.containsKey(currKey)) {
                    return false;
                }
                treeMap.put(currKey, treeMap.get(currKey) - 1);
                if (treeMap.get(currKey) == 0) {
                    treeMap.remove(currKey);
                }
            }
        }
        return true;
    }
}
// @lc code=end

