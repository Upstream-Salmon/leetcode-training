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
        if (s == null || t == null || s.length() != t.length()) {
            return false;
        }
        Map<Character, Character> sToTMap = new HashMap<>();
        Map<Character, Character> tToSMap = new HashMap<>();
        int len = s.length();
        for (int i = 0; i < len; i++) {
            char sChar = s.charAt(i);
            char tChar = t.charAt(i);
            if ((sToTMap.containsKey(sChar) && sToTMap.get(sChar) != tChar)
                    || (tToSMap.containsKey(tChar) && tToSMap.get(tChar) != sChar)) {
                return false;
            }
            sToTMap.put(sChar, tChar);
            tToSMap.put(tChar, sChar);
        }
        return true;
    }
}
// @lc code=end

