/*
 * @lc app=leetcode id=763 lang=java
 *
 * [763] Partition Labels
 */

// @lc code=start

import java.util.ArrayList;

class Solution {
    public List<Integer> partitionLabels(String s) {
        int[] count = new int[26];
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            count[c - 'a'] = i;
        }
        int fronteer = 0, st = 0;
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            int lastIdx = count[c - 'a'];
            fronteer = Math.max(lastIdx, fronteer);
            if (fronteer == i) {
                list.add(fronteer - st + 1);
                fronteer = i + 1;
                st = i + 1;
            }
        }
        return list;
    }
}
// @lc code=end

// s = abac
// a : 2 b : 1 c : 3
// i :0 , last : 2 flonteer:2 st : 0
// i :1 , last : 1 flonteer: 2 st: 0
// i :2 , last : 2 flonteer: 3 st : 3 list(3, )
// i :3 , last : 3 flonteer: 3 st : list(3, 1);
