/*
 * @lc app=leetcode id=392 lang=java
 *
 * [392] Is Subsequence
 */

// @lc code=start

import java.util.List;

class Solution {
    public boolean isSubsequence(String s, String t) {
        if (s == null || t == null || s.length() > t.length())
            return false;
        if (s.isEmpty())
            return true;
        List<Integer>[] idxCount = new List[26];
        for (int i = 0; i < t.length(); i++) {
            int charIdx = t.charAt(i) - 'a';
            if (idxCount[charIdx] == null)
                idxCount[charIdx] = new ArrayList<Integer>();
            idxCount[charIdx].add(i);
        }
        int prevIdx = -1;
        for (int i = 0; i < s.length(); i++) {
            List<Integer> currList = idxCount[s.charAt(i) - 'a'];
            if (currList == null)
                return false;
            int left = 0, right = currList.size() - 1;
            int target = prevIdx + 1;
            int foundIdx = -1;
            while (left <= right) {
                int mid = left + (right - left) / 2;
                if (currList.get(mid) >= target) {
                    foundIdx = currList.get(mid);
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            }
            if (foundIdx == -1)
                return false;
            prevIdx = foundIdx;
        }
        return true;
    }
}
// @lc code=end

