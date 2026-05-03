/*
 * @lc app=leetcode id=3 lang=java
 *
 * [3] Longest Substring Without Repeating Characters
 */

// @lc code=start

import java.util.Arrays;

class Solution {
    private static final int ASCII_SIZE = 128;

    public int lengthOfLongestSubstring(String s) {
        if (s == null || s.isEmpty())
            return 0;
        int n = s.length();
        int left = 0, maxLen = 0;
        int[] idxes = new int[ASCII_SIZE];
        Arrays.fill(idxes, -1);
        for (int i = 0; i < n; i++) {
            int cIdx = s.charAt(i);
            if (idxes[cIdx] != -1)
                left = Math.max(left, idxes[cIdx] + 1);
            idxes[cIdx] = i;
            maxLen = Math.max(maxLen, i - left + 1);
        }
        return maxLen;
    }
}
// @lc code=end

