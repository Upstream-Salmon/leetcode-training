/*
 * @lc app=leetcode id=424 lang=java
 *
 * [424] Longest Repeating Character Replacement
 */

// @lc code=start
class Solution {
    public int characterReplacement(String s, int k) {
        int[] winCount = new int[26];
        int maxFreq = 0;
        int left = 0, maxLen = 0;
        for (int right = 0; right < s.length(); right++) {
            char rightChar = s.charAt(right);
            int rightIdx = rightChar - 'A';
            winCount[rightIdx]++;
            if (winCount[rightIdx] > maxFreq) {
                maxFreq = winCount[rightIdx];
            }
            while (right - left + 1 - k > maxFreq) {
                char leftChar = s.charAt(left);
                winCount[leftChar - 'A']--;
                left++;
            }
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }
}
// @lc code=end
