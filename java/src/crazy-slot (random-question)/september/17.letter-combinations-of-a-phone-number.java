/*
 * @lc app=leetcode id=17 lang=java
 *
 * [17] Letter Combinations of a Phone Number
 */

// @lc code=start

import java.util.ArrayList;

class Solution {
    private String[] letters = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};

    public List<String> letterCombinations(String digits) {
        List<String> res = new ArrayList<>();
        if (digits == null || digits.length() == 0) {
            return res;
        }
        StringBuilder curr = new StringBuilder();
        backtrack(digits, 0, curr, res);
        return res;
    }

    private void backtrack(String digits, int pos, StringBuilder curr, List<String> res) {
        if (pos == digits.length()) {
            res.add(curr.toString());
            return;
        }
        char c = digits.charAt(pos);
        String letter = letters[c - '0'];
        for (int i = 0; i < letter.length(); i++) {
            char now = letter.charAt(i);
            curr.append(now);
            backtrack(digits, pos + 1, curr, res);
            curr.deleteCharAt(curr.length() - 1);
        }
    }
}
// @lc code=end

