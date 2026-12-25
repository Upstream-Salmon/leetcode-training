/*
 * @lc app=leetcode id=128 lang=java
 *
 * [128] Longest Consecutive Sequence
 */

// @lc code=start

import java.util.*;

class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        int maxLen = 0;
        for (int num : set) {
            if (set.contains(num - 1)) {
                continue;
            }
            int tempNum = num;
            int tempLen = 1;
            while (set.contains(tempNum + 1)) {
                tempLen++;
                tempNum++;
            }
            maxLen = Math.max(maxLen, tempLen);
        }
        return maxLen;
    }
}
// @lc code=end
