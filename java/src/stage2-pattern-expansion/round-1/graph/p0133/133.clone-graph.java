/*
 * @lc app=leetcode id=133 lang=java
 *
 * [133] Clone Graph
 */

// @lc code=start
/*
 * // Definition for a Node. class Node { public int val; public List<Node> neighbors; public Node()
 * { val = 0; neighbors = new ArrayList<Node>(); } public Node(int _val) { val = _val; neighbors =
 * new ArrayList<Node>(); } public Node(int _val, ArrayList<Node> _neighbors) { val = _val;
 * neighbors = _neighbors; } }
 */

import java.util.ArrayList;
import java.util.HashMap;
import java.util.stream.Collectors;

class Solution {
    public Node cloneGraph(Node node) {
        if (node == null)
            return null;
        Map<Node, Node> map = new HashMap<>();
        return dfs(node, map);
    }

    private Node dfs(Node curr, Map<Node, Node> map) {
        if (map.containsKey(curr))
            return map.get(curr);
        Node copyCurr = new Node(curr.val);
        map.put(curr, copyCurr);
        for (Node neighbor : curr.neighbors) {
            copyCurr.neighbors.add(dfs(neighbor, map));
        }
        return copyCurr;
    }
}
// @lc code=end

