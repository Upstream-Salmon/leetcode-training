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
        Node currCp = new Node(curr.val);
        map.put(curr, currCp);
        for (Node neighbor : curr.neighbors) {
            currCp.neighbors.add(dfs(neighbor, map));
        }
        return map.get(curr);
    }
}
// @lc code=end

// やること、まずは自分を作る。自分が作成済みなら即返す。
// neighborを呼ぶ。
