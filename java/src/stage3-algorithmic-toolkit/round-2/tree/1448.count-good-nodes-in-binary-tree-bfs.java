/*
 * @lc app=leetcode id=1448 lang=java
 *
 * [1448] Count Good Nodes in Binary Tree
 */

// @lc code=start

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Definition for a binary tree node. public class TreeNode { int val; TreeNode left; TreeNode
 * right; TreeNode() {} TreeNode(int val) { this.val = val; } TreeNode(int val, TreeNode left,
 * TreeNode right) { this.val = val; this.left = left; this.right = right; } }
 */
class Solution {
    private static class CustomNode {
        TreeNode node;
        int prevMax;

        CustomNode(TreeNode node, int prevMax) {
            this.node = node;
            this.prevMax = prevMax;
        }
    }

    public int goodNodes(TreeNode root) {
        if (root == null)
            return 0;
        Deque<CustomNode> q = new ArrayDeque<>();
        q.offer(new CustomNode(root, Integer.MIN_VALUE));
        int goodCounter = 0;
        while (!q.isEmpty()) {
            CustomNode curr = q.poll();
            if (curr.node.val >= curr.prevMax) {
                goodCounter++;
            }
            int currMax = Math.max(curr.prevMax, curr.node.val);
            if (curr.node.left != null)
                q.offer(new CustomNode(curr.node.left, currMax));
            if (curr.node.right != null)
                q.offer(new CustomNode(curr.node.right, currMax));
        }
        return goodCounter;
    }
}
// @lc code=end

