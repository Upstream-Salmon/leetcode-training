/*
 * @lc app=leetcode id=567 lang=java
 *
 * [567] Permutation in String
 */

import java.util.*;

// @lc code=start
class Solution {
    private static final int ALPHABET_SIZE = 26;

    public boolean checkInclusion(String s1, String s2) {
        if (s1 == null || s2 == null || s1.length() > s2.length())
            return false;
        int s1Len = s1.length();
        int s2Len = s2.length();
        int[] countS1 = new int[ALPHABET_SIZE];
        int[] countS2 = new int[ALPHABET_SIZE];
        for (int i = 0; i < s1Len; i++) {
            countS1[s1.charAt(i) - 'a']++;
            countS2[s2.charAt(i) - 'a']++;
        }
        if (Arrays.equals(countS1, countS2))
            return true;
        for (int i = s1Len; i < s2Len; i++) {
            countS2[s2.charAt(i) - 'a']++;
            countS2[s2.charAt(i - s1Len) - 'a']--;
            if (Arrays.equals(countS1, countS2))
                return true;
        }
        return false;
    }
}
// @lc code=end

