/*
 * @lc app=leetcode id=131 lang=java
 *
 * [131] Palindrome Partitioning
 */

// @lc code=start

import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<>();
        List<String> curr = new ArrayList<>();
        char[] chars = s.toCharArray();
        backtrack(chars, 0, curr, result);
        return result;
    }

    private void backtrack(char[] chars, int start, List<String> curr, List<List<String>> result) {
        if (start == chars.length) {
            result.add(new ArrayList<>(curr));
            return;
        }
        for (int i = start; i < chars.length; i++) {
            if (isParindrome(chars, start, i)) {
                curr.add(new String(chars, start, i - start + 1));
                backtrack(chars, i + 1, curr, result);
                curr.remove(curr.size() - 1);
            }
        }
    }

    private boolean isParindrome(char[] chars, int left, int right) {
        while (left < right) {
            if (chars[left++] != chars[right--]) {
                return false;
            }
        }
        return true;
    }
}
// @lc code=end

