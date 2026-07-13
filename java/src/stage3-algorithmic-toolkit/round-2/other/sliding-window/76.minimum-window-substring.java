/*
 * @lc app=leetcode id=76 lang=java
 *
 * [76] Minimum Window Substring
 */

// @lc code=start

import java.util.Map;

class Solution {
    public String minWindow(String s, String t) {
        if (s == null || t == null || s.length() < t.length()) {
            return "";
        }
        int[] targetCount = new int[128];
        int[] windowCount = new int[128];
        for (int i = 0; i < t.length(); i++) {
            targetCount[t.charAt(i)]++;
        }
        int need = t.length(), have = 0;
        int left = 0, minStart = 0, minLen = Integer.MAX_VALUE;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            windowCount[c]++;
            if (targetCount[c] > 0 && windowCount[c] <= targetCount[c]) {
                have++;
            }
            while (need == have) {
                int len = i - left + 1;
                if (minLen > len) {
                    minLen = len;
                    minStart = left;
                }
                char leftChar = s.charAt(left);
                windowCount[leftChar]--;
                if (targetCount[leftChar] > 0 && targetCount[leftChar] > windowCount[leftChar]) {
                    have--;
                }
                left++;
            }
        }
        return minLen == Integer.MAX_VALUE ? "" : s.substring(minStart, minStart + minLen);
    }
}
// @lc code=end

