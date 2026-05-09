/*
 * @lc app=leetcode id=1456 lang=java
 *
 * [1456] Maximum Number of Vowels in a Substring of Given Length
 */

// @lc code=start
class Solution {
    private static final boolean[] IS_VOWEL = new boolean[26];

    static {
        for (char c : "aeiou".toCharArray())
            IS_VOWEL[c - 'a'] = true;
    }

    public int maxVowels(String s, int k) {
        if (s == null || s.isEmpty())
            return 0;
        int currCount = 0;
        for (int i = 0; i < k; i++) {
            if (IS_VOWEL[s.charAt(i) - 'a'])
                currCount++;
        }
        if (currCount == k)
            return k;
        int maxCount = currCount;
        for (int i = k; i < s.length(); i++) {
            if (IS_VOWEL[s.charAt(i) - 'a']) {
                currCount++;
            }
            if (IS_VOWEL[s.charAt(i - k) - 'a'])
                currCount--;
            maxCount = Math.max(maxCount, currCount);
            if (maxCount == k)
                break;
        }
        return maxCount;
    }
}
// @lc code=end

