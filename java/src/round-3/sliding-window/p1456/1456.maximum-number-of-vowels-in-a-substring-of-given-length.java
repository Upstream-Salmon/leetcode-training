/*
 * @lc app=leetcode id=1456 lang=java
 *
 * [1456] Maximum Number of Vowels in a Substring of Given Length
 */

// @lc code=start
class Solution {
    private static final int ALPHABET_SIZE = 26;
    private static final boolean[] IS_VOWEL = new boolean[ALPHABET_SIZE];
    static {
        for (char v : "aeiou".toCharArray())
            IS_VOWEL[v - 'a'] = true;
    }

    public int maxVowels(String s, int k) {
        if (s == null || s.isEmpty() || s.length() < k)
            return 0;

        int currVowel = 0;
        char[] chars = s.toCharArray();
        for (int i = 0; i < k; i++) {
            if (IS_VOWEL[chars[i] - 'a'] == true)
                currVowel++;
        }
        if (currVowel == k)
            return k;
        int maxVowel = currVowel;
        for (int i = k; i < s.length(); i++) {
            if (IS_VOWEL[chars[i] - 'a'] == true)
                currVowel++;
            if (IS_VOWEL[chars[i - k] - 'a'] == true)
                currVowel--;
            if (currVowel == k)
                return k;
            maxVowel = Math.max(maxVowel, currVowel);
        }
        return maxVowel;
    }
}
// @lc code=end

