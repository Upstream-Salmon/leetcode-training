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
        int[] needCount = new int[128];
        int need = 0;
        for (int i = 0; i < t.length(); i++) {
            if (needCount[t.charAt(i)] == 0) {
                need++;
            }
            needCount[t.charAt(i)]++;
        }
        int[] winCount = new int[128];
        int left = 0, have = 0;
        int minWinSize = Integer.MAX_VALUE;
        String res = "";
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            winCount[c]++;
            if (needCount[c] > 0 && winCount[c] == needCount[c]) {
                have++;
            }
            while (have == need) {
                int winSize = i - left + 1;
                if (winSize < minWinSize) {
                    minWinSize = winSize;
                    res = s.substring(left, i + 1);
                }
                char leftChar = s.charAt(left);
                if (needCount[leftChar] > 0 && needCount[leftChar] == winCount[leftChar]) {
                    have--;
                }
                winCount[leftChar]--;
                left++;
            }
        }
        return res;
    }
}
// @lc code=end

