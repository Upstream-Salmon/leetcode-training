/*
 * @lc app=leetcode id=332 lang=java
 *
 * [332] Reconstruct Itinerary
 */

// @lc code=start

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

class Solution {
    public List<String> findItinerary(List<List<String>> tickets) {
        Map<String, PriorityQueue<String>> adj = new HashMap();
        for (List<String> ticket : tickets) {
            String u = ticket.get(0), v = ticket.get(1);
            adj.computeIfAbsent(u, k -> new PriorityQueue<>()).add(v);
        }
        List<String> res = new ArrayList<>();
        dfs("JFK", res, adj);
        Collections.reverse(res);
        return res;
    }

    private void dfs(String curr, List<String> res, Map<String, PriorityQueue<String>> adj) {
        PriorityQueue<String> pq = adj.get(curr);
        while (pq != null && !pq.isEmpty()) {
            String next = pq.poll();
            dfs(next, res, adj);
        }
        res.add(curr);
    }
}
// @lc code=end

