/*
 * @lc app=leetcode id=242 lang=java
 *
 * [242] Valid Anagram
 */

// @lc code=start
class Solution {
    public boolean isAnagram(String s, String t) {
        if (s == null || t == null || s.length() != t.length())
            return false;
        int[] count = new int[26];
        for (char c : s.toCharArray()) {
            int idx = c - 'a';
            count[idx]++;
        }
        for (char c : t.toCharArray()) {
            int idx = c - 'a';
            if (count[idx] == 0)
                return false;
            count[idx]--;
        }
        return true;
    }
}
// @lc code=end
