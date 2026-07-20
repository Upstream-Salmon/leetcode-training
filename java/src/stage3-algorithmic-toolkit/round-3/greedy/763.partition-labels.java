/*
 * @lc app=leetcode id=763 lang=java
 *
 * [763] Partition Labels
 */

// @lc code=start

import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> partitionLabels(String s) {
        List<Integer> result = new ArrayList<>();
        if (s == null) {
            return result;
        }
        int n = s.length();
        int[] lastSeen = new int[26];
        for (int i = 0; i < n; i++) {
            lastSeen[s.charAt(i) - 'a'] = i;
        }
        int frontier = 0, st = 0;
        for (int i = 0; i < n; i++) {
            frontier = Math.max(frontier, lastSeen[s.charAt(i) - 'a']);
            if (frontier == i) {
                result.add(i - st + 1);
                st = i + 1;
            }
        }
        return result;
    }
}
// @lc code=end

