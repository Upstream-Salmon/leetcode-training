/*
 * @lc app=leetcode id=846 lang=java
 *
 * [846] Hand of Straights
 */

// @lc code=start

import java.util.TreeMap;

class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if (hand == null || hand.length % groupSize != 0) {
            return false;
        }
        int n = hand.length;
        TreeMap<Integer, Integer> treeMap = new TreeMap<>();
        for (int h : hand) {
            treeMap.put(h, treeMap.getOrDefault(h, 0) + 1);
        }
        while (!treeMap.isEmpty()) {
            int key = treeMap.firstKey();
            for (int i = 0; i < groupSize; i++) {
                if (!treeMap.containsKey(key)) {
                    return false;
                }
                treeMap.put(key, treeMap.get(key) - 1);
                if (treeMap.get(key) == 0) {
                    treeMap.remove(key);
                }
                key++;
            }
        }
        return true;
    }
}
// @lc code=end

