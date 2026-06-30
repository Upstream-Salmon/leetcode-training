/*
 * @lc app=leetcode id=76 lang=java
 *
 * [76] Minimum Window Substring
 */

// @lc code=start
class Solution {
    public String minWindow(String s, String t) {
        if (s == null || t == null || s.length() < t.length()) {
            return "";
        }
        int[] targetCount = new int[128], windowCount = new int[128];
        for (int i = 0; i < t.length(); i++) {
            targetCount[t.charAt(i)]++;
        }
        int have = 0, need = 0;
        for (int count : targetCount) {
            if (count > 0)
                need++;
        }

        int minLen = Integer.MAX_VALUE, minLeft = 0, left = 0;
        for (int right = 0; right < s.length(); right++) {
            char rightChar = s.charAt(right);
            windowCount[rightChar]++;
            if (targetCount[rightChar] > 0 && windowCount[rightChar] == targetCount[rightChar]) {
                have++;
            }
            while (have == need) {
                int currWindowLen = right - left + 1;
                if (currWindowLen < minLen) {
                    minLen = currWindowLen;
                    minLeft = left;
                }
                char leftChar = s.charAt(left);
                windowCount[leftChar]--;
                if (targetCount[leftChar] > 0 && windowCount[leftChar] < targetCount[leftChar]) {
                    have--;
                }
                left++;
            }
        }
        return minLen == Integer.MAX_VALUE ? "" : s.substring(minLeft, minLeft + minLen);
    }
}
// @lc code=end

