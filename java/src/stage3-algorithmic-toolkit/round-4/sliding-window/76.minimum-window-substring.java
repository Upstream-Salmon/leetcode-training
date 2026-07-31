/*
 * @lc app=leetcode id=76 lang=java
 *
 * [76] Minimum Window Substring
 */

// @lc code=start
class Solution {
    public String minWindow(String s, String t) {
        int m = s.length(), n = t.length();
        if (m < n) {
            return "";
        }
        char[] charS = s.toCharArray();
        char[] charT = t.toCharArray();
        char[] tCount = new char[128];
        int need = 0;
        for (int i = 0; i < n; i++) {
            if (tCount[charT[i]] == 0) {
                need++;
            }
            tCount[charT[i]]++;
        }
        int[] winCount = new int[128];
        int have = 0, left = 0, minWinSize = m + 1, minSt = 0;
        for (int right = 0; right < m; right++) {
            char rightChar = charS[right];
            winCount[rightChar]++;
            if (winCount[rightChar] == tCount[rightChar]) {
                have++;
            }
            while (have == need) {
                int len = right - left + 1;
                if (minWinSize > len) {
                    minWinSize = len;
                    minSt = left;
                }
                char leftChar = charS[left];
                if (winCount[leftChar] == tCount[leftChar]) {
                    have--;
                }
                winCount[leftChar]--;
                left++;
            }
        }
        return minWinSize == m + 1 ? "" : s.substring(minSt, minSt + minWinSize);
    }
}
// @lc code=end

