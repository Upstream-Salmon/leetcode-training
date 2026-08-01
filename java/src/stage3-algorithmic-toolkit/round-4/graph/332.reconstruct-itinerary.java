/*
 * @lc app=leetcode id=332 lang=java
 *
 * [332] Reconstruct Itinerary
 */

// @lc code=start

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

class Solution {
    public List<String> findItinerary(List<List<String>> tickets) {
        Map<String, PriorityQueue<String>> adj = new HashMap<>(tickets.size());
        for (List<String> ticket : tickets) {
            String u = ticket.get(0), v = ticket.get(1);
            adj.computeIfAbsent(u, k -> new PriorityQueue<>()).offer(v);
        }
        List<String> res = new ArrayList<>(tickets.size());
        dfs("JFK", adj, res);
        Collections.reverse(res);
        return res;
    }

    private void dfs(String curr, Map<String, PriorityQueue<String>> adj, List<String> res) {
        PriorityQueue<String> ticketsFromCurr = adj.get(curr);
        while (ticketsFromCurr != null && !ticketsFromCurr.isEmpty()) {
            String next = ticketsFromCurr.poll();
            dfs(next, adj, res);
        }
        res.add(curr);
    }
}
// @lc code=end

