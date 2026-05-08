/*
 * @lc app=leetcode id=128 lang=java
 *
 * [128] Longest Consecutive Sequence
 */

// @lc code=start

import java.util.HashSet;

class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums == null || nums.length == 0)
            return 0;
        Set<Integer> set = new HashSet<>(nums.length);
        for (int num : nums)
            set.add(num);

        int maxLen = 1;
        for (int num : set) {
            if (set.contains(num - 1))
                continue;
            int currCount = 1;
            int currNum = num;
            while (set.contains(currNum + 1)) {
                currCount++;
                currNum++;
            }
            maxLen = Math.max(maxLen, currCount);
        }
        return maxLen;
    }
}
// @lc code=end

