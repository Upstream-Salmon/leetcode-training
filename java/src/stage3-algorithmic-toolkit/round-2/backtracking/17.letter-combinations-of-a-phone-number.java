/*
 * @lc app=leetcode id=17 lang=java
 *
 * [17] Letter Combinations of a Phone Number
 */

// @lc code=start

import java.util.ArrayList;
import java.util.List;

class Solution {
    private static final String[] letters =
            {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};

    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        if (digits == null || digits.isEmpty()) {
            return result;
        }
        StringBuilder sb = new StringBuilder();
        backtrack(digits, 0, sb, result);
        return result;
    }

    private void backtrack(String digits, int i, StringBuilder sb, List<String> result) {
        if (i == digits.length()) {
            result.add(sb.toString());
            return;
        }
        int currDigit = digits.charAt(i) - '0';
        String letter = letters[currDigit];
        for (char c : letter.toCharArray()) {
            sb.append(c);
            backtrack(digits, i + 1, sb, result);
            sb.deleteCharAt(sb.length() - 1);
        }
    }
}
// @lc code=end

