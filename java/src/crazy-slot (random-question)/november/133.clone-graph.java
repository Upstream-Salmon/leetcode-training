/*
 * @lc app=leetcode id=133 lang=java
 *
 * [133] Clone Graph
 */

// @lc code=start
/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;

class Solution {
    private Map<Node, Node> map;

    public Solution() {
        this.map = new HashMap<>();
    }

    public Node cloneGraph(Node node) {
        if (node == null) {
            return null;
        }
        if (map.containsKey(node)) {
            return map.get(node);
        }
        Node cpNode = new Node(node.val);
        map.put(node, cpNode);
        for (Node nei : node.neighbors) {
            cpNode.neighbors.add(cloneGraph(nei));
        }
        return cpNode;
    }
}
// @lc code=end

// 1 : 2,3
// 2 : 3,1
// 3 : 1,2
// map
// 1:1
// 2:2
// 3:3

// cpNode 1 : 2,3
// cpNode 2 : 3,1
// cpNode 3 : 1,2