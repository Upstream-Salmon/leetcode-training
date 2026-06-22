/*
 * @lc app=leetcode id=17 lang=java
 *
 * [17] Letter Combinations of a Phone Number
 */

// @lc code=start

import java.util.ArrayList;

class Solution {
    private static final String[] KEYPAD =
            {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};

    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        if (digits == null || digits.length() == 0)
            return result;
        StringBuilder curr = new StringBuilder();
        backtrack(digits, 0, curr, result);
        return result;
    }

    private void backtrack(String digits, int index, StringBuilder curr, List<String> result) {
        if (index == digits.length()) {
            result.add(curr.toString());
            return;
        }

        int digit = digits.charAt(index) - '0';
        String letters = KEYPAD[digit];

        for (int i = 0; i < letters.length(); i++) {
            char c = letters.charAt(i);
            curr.append(c);
            backtrack(digits, index + 1, curr, result);
            curr.deleteCharAt(curr.length() - 1);
        }
    }
}
// @lc code=end

