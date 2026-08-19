/*
 * @lc app=leetcode id=205 lang=java
 *
 * [205] Isomorphic Strings
 */

// @lc code=start

import java.util.HashMap;
import java.util.Map;

class Solution {
    public boolean isIsomorphic(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        int[] lastSeenS = new int[128];
        int[] lastSeenT = new int[128];
        for (int i = 0; i < s.length(); i++) {
            char sChar = s.charAt(i);
            char tChar = t.charAt(i);
            if (lastSeenS[sChar] != lastSeenT[tChar]) {
                return false;
            }
            lastSeenS[sChar] = i + 1;
            lastSeenT[tChar] = i + 1;
        }
        return true;
    }
}
// @lc code=end

