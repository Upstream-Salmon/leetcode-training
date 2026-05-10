/*
 * @lc app=leetcode id=49 lang=java
 *
 * [49] Group Anagrams
 */

// @lc code=start

import java.util.ArrayList;

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        if (strs == null)
            return new ArrayList<>();
        Map<String, List<String>> map = new HashMap<>(strs.length);
        StringBuilder sb = new StringBuilder(80);
        for (String str : strs) {
            sb.setLength(0);
            int[] counts = new int[26];
            for (int i = 0; i < str.length(); i++) {
                counts[str.charAt(i) - 'a']++;
            }
            for (int count : counts) {
                sb.append('#').append(count);
            }
            String key = sb.toString();
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }
        return new ArrayList<>(map.values());
    }
}
// @lc code=end

