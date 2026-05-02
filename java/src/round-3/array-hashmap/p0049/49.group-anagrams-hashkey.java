/*
 * @lc app=leetcode id=49 lang=java
 *
 * [49] Group Anagrams
 */

// @lc code=start

import java.util.ArrayList;
import java.util.HashMap;

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        if (strs == null)
            return new ArrayList<>();
        Map<String, List<String>> map = new HashMap<>(strs.length);
        for (String str : strs) {
            int[] counts = new int[26];
            for (char c : str.toCharArray())
                counts[c - 'a']++;
            StringBuilder sb = new StringBuilder();
            for (int count : counts) {
                sb.append("#");
                sb.append(count);
            }
            String key = sb.toString();
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }
        return new ArrayList<>(map.values());
    }
}
// @lc code=end

