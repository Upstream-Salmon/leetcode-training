/*
 * @lc app=leetcode id=93 lang=java
 *
 * [93] Restore IP Addresses
 */

// @lc code=start
class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String> res = new ArrayList<>();
        if (s == null || s.length() < 4 || s.length() > 12) {
            return res;
        }
        List<String> curr = new ArrayList<>(4);
        backtrack(s, 0, curr, res);
        return res;
    }

    private void backtrack(String s, int start, List<String> curr, List<String> res) {
        if (curr.size() == 4) {
            if (start == s.length()) {
                res.add(String.join(".", curr));
            }
            return;
        }
        for (int i = start; i < start + 3 && i < s.length(); i++) {
            String candidateS = s.substring(start, i + 1);
            if (isValidIp(candidateS)) {
                curr.add(candidateS);
                backtrack(s, i + 1, curr, res);
                curr.remove(curr.size() - 1);
            }
        }
    }

    private boolean isValidIp(String s) {
        if (s.length() > 1 && s.charAt(0) == '0') {
            return false;
        }
        int num = 0;
        for (int i = 0; i < s.length(); i++) {
            num = num * 10 + s.charAt(i) - '0';
        }
        return 0 <= num && num <= 255;
    }
}
// @lc code=end

