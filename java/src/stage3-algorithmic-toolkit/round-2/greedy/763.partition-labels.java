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
        if (s == null || s.isEmpty()) {
            return result;
        }
        char[] chars = s.toCharArray();
        int n = chars.length;
        int[] lastIdx = new int[26];
        for (int i = 0; i < n; i++) {
            lastIdx[chars[i] - 'a'] = i;
        }
        int farthest = 0, currSt = 0;
        for (int i = 0; i < n; i++) {
            farthest = Math.max(farthest, lastIdx[chars[i] - 'a']);
            if (farthest == i) {
                result.add(farthest - currSt + 1);
                currSt = i + 1;
            }
        }
        return result;
    }
}
// @lc code=end

