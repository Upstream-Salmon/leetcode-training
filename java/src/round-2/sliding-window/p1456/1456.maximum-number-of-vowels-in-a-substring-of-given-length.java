/*
 * @lc app=leetcode id=1456 lang=java
 *
 * [1456] Maximum Number of Vowels in a Substring of Given Length
 */

// @lc code=start
class Solution {
    public int maxVowels(String s, int k) {
        if (s == null || s.length() == 0)
            return 0;
        int maxVowels = 0;
        for (int i = 0; i < k; i++) {
            if (isVowel(s.charAt(i)))
                maxVowels++;
        }
        if (maxVowels == k)
            return k;

        int currVowels = maxVowels;
        for (int i = k; i < s.length(); i++) {
            if (isVowel(s.charAt(i)))
                currVowels++;
            if (isVowel(s.charAt(i - k)))
                currVowels--;
            if (currVowels == k)
                return k;
            maxVowels = Math.max(maxVowels, currVowels);
        }
        return maxVowels;
    }

    private boolean isVowel(char c) {
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }
}
// @lc code=end
