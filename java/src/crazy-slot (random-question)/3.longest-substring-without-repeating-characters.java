/*
 * @lc app=leetcode id=3 lang=java
 *
 * [3] Longest Substring Without Repeating Characters
 */

// @lc code=start

import java.util.*;

class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> set = new HashSet<>();
        int left = 0, maxWinSize = 0;
        for (int right = 0; right < s.length(); right++) {
            char rightChar = s.charAt(right);
            while (set.contains(rightChar)) {
                char leftChar = s.charAt(left);
                set.remove(leftChar);
                left++;
            }
            set.add(rightChar);
            maxWinSize = Math.max(maxWinSize, right - left + 1);
        }
        return maxWinSize;
    }
}
// @lc code=end

// ababc ex:3
// set : a,b,c
// maxWinSize : 3
// right:0 left:0
// right:1 left:0
// right:2 left:1
// right:3 left:2
// right:4 left:2