/*
 * @lc app=leetcode id=1448 lang=java
 *
 * [1448] Count Good Nodes in Binary Tree
 */

// @lc code=start

import java.util.ArrayDeque;
import java.util.Queue;

/**
 * Definition for a binary tree node. public class TreeNode { int val; TreeNode left; TreeNode
 * right; TreeNode() {} TreeNode(int val) { this.val = val; } TreeNode(int val, TreeNode left,
 * TreeNode right) { this.val = val; this.left = left; this.right = right; } }
 */
class Solution {
    private record State(TreeNode node, int maxSoFar) {
    }

    public int goodNodes(TreeNode root) {
        if (root == null)
            return 0;
        int goodNodeCount = 0;
        Queue<State> q = new ArrayDeque<>();
        q.offer(new State(root, root.val));
        while (!q.isEmpty()) {
            State curr = q.poll();
            TreeNode node = curr.node();
            int maxSoFar = curr.maxSoFar();
            if (node.val >= maxSoFar) {
                goodNodeCount++;
                maxSoFar = node.val;
            }
            if (node.left != null) {
                q.offer(new State(node.left, maxSoFar));
            }
            if (node.right != null) {
                q.offer(new State(node.right, maxSoFar));
            }
        }
        return goodNodeCount;
    }
}
// @lc code=end

