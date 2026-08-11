/*
 * @lc app=leetcode id=767 lang=java
 *
 * [767] Reorganize String
 */

// @lc code=start
class Solution {
    public String reorganizeString(String s) {
        int sLen = s.length();
        Map<Character, Integer> map = new HashMap<>(sLen);
        for (int i = 0; i < sLen; i++) {
            char c = s.charAt(i);
            map.put(c, map.getOrDefault(c, 0) + 1);
            if (map.get(c) > (sLen + 1) / 2) {
                return "";
            }
        }
        var pq = new PriorityQueue<Map.Entry<Character, Integer>>(
                (a, b) -> Integer.compare(b.getValue(), a.getValue()));
        pq.addAll(map.entrySet());
        StringBuilder sb = new StringBuilder();
        while (pq.size() >= 2) {
            var first = pq.poll();
            var second = pq.poll();
            sb.append(first.getKey()).append(second.getKey());
            first.setValue(first.getValue() - 1);
            second.setValue(second.getValue() - 1);
            if (first.getValue() > 0) {
                pq.offer(first);
            }
            if (second.getValue() > 0) {
                pq.offer(second);
            }
        }
        if (!pq.isEmpty()) {
            sb.append(pq.poll().getKey());
        }
        return sb.toString();
    }
}
// @lc code=end

