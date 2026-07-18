/*
 * @lc app=leetcode id=332 lang=java
 *
 * [332] Reconstruct Itinerary
 */

// @lc code=start

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

class Solution {
    public List<String> findItinerary(List<List<String>> tickets) {
        Map<String, PriorityQueue<String>> adj = new HashMap<>();
        for (List<String> ticket : tickets) {
            String u = ticket.get(0);
            String v = ticket.get(1);
            adj.computeIfAbsent(u, k -> new PriorityQueue<>()).add(v);
        }
        LinkedList<String> result = new LinkedList<>();
        dfs("JFK", adj, result);
        return result;
    }

    private void dfs(String curr, Map<String, PriorityQueue<String>> adj,
            LinkedList<String> result) {
        PriorityQueue<String> dest = adj.get(curr);
        while (dest != null && !dest.isEmpty()) {
            String next = dest.poll();
            dfs(next, adj, result);
        }
        result.addFirst(curr);
    }
}
// @lc code=end

