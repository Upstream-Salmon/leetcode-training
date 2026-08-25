/*
 * @lc app=leetcode id=93 lang=java
 *
 * [93] Restore IP Addresses
 */

// @lc code=start

import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String> res = new ArrayList<>();
        if (s == null || 4 > s.length() || s.length() > 12) {
            return res;
        }
        List<Integer> curr = new ArrayList<>();
        backtrack(s, 0, curr, res);
        return res;
    }

    private void backtrack(String s, int start, List<Integer> curr, List<String> res) {
        if (curr.size() == 4) {
            if (start == s.length()) {
                res.add(construct(curr));
            }
            return;
        }
        for (int i = start; i < start + 3 && i < s.length(); i++) {
            if (i > start && s.charAt(start) == '0') {
                break;
            }
            int num = 0;
            for (int j = start; j <= i; j++) {
                int digit = s.charAt(j) - '0';
                num = num * 10 + digit;
            }
            if (0 <= num && num <= 255) {
                curr.add(num);
                backtrack(s, i + 1, curr, res);
                curr.remove(curr.size() - 1);
            }
        }
    }

    private String construct(List<Integer> curr) {
        StringBuilder sb = new StringBuilder();
        for (int num : curr) {
            if (sb.length() > 0) {
                sb.append('.');
            }
            sb.append(num);
        }
        return sb.toString();
    }
}
// @lc code=end

