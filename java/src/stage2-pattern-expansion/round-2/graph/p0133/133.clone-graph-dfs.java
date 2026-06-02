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

import java.util.HashMap;

class Solution {
    public Node cloneGraph(Node node) {
        Map<Node, Node> map = new HashMap<>();
        return dfs(node, map);
    }

    private Node dfs(Node curr, Map<Node, Node> map) {
        if (curr == null)
            return null;
        if (map.containsKey(curr))
            return map.get(curr);
        map.put(curr, new Node(curr.val));
        for (Node neighbor : curr.neighbors) {
            Node copyNeighbor = dfs(neighbor, map);
            map.get(curr).neighbors.add(copyNeighbor);
        }
        return map.get(curr);
    }
}
// @lc code=end

