/*
 * @lc app=leetcode id=567 lang=java
 *
 * [567] Permutation in String
 */

// @lc code=start

import java.util.Arrays;

class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1 == null || s2 == null)
            return false;

        int n1 = s1.length(), n2 = s2.length();
        if (n1 > n2)
            return false;

        int countS1[] = new int[26];
        int countS2[] = new int[26];

        for (int i = 0; i < n1; i++) {
            countS1[s1.charAt(i) - 'a']++;
            countS2[s2.charAt(i) - 'a']++;
        }
        if (Arrays.equals(countS1, countS2))
            return true;

        for (int i = n1; i < n2; i++) {
            countS2[s2.charAt(i) - 'a']++;
            countS2[s2.charAt(i - n1) - 'a']--;
            if (Arrays.equals(countS1, countS2))
                return true;
        }
        return false;

    }
}
// @lc code=end
