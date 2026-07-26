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
        int[] tCount = new int[128];
        int[] windowCount = new int[128];
        int have = 0, need = 0;
        for (int i = 0; i < t.length(); i++) {
            if (tCount[t.charAt(i)] == 0)
                need++;
            tCount[t.charAt(i)]++;
        }
        int minSt = 0, minLen = Integer.MAX_VALUE, left = 0;
        for (int i = 0; i < s.length(); i++) {
            char rightCh = s.charAt(i);
            windowCount[rightCh]++;
            if (tCount[rightCh] > 0 && windowCount[rightCh] == tCount[rightCh]) {
                have++;
            }
            while (have == need) {
                int len = i - left + 1;
                if (len < minLen) {
                    minLen = len;
                    minSt = left;
                }
                char leftCh = s.charAt(left);
                if (tCount[leftCh] > 0 && windowCount[leftCh] == tCount[leftCh]) {
                    have--;
                }
                windowCount[leftCh]--;
                left++;
            }
        }
        return minLen == Integer.MAX_VALUE ? "" : s.substring(minSt, minSt + minLen);
    }
}
// @lc code=end

