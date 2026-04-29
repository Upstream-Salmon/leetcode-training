package tree.p0543;
/*
 * @lc app=leetcode id=543 lang=java
 *
 * [543] Diameter of Binary Tree
 */

// @lc code=start

import tree.TreeNode;

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 * int val;
 * TreeNode left;
 * TreeNode right;
 * TreeNode() {}
 * TreeNode(int val) { this.val = val; }
 * TreeNode(int val, TreeNode left, TreeNode right) {
 * this.val = val;
 * this.left = left;
 * this.right = right;
 * }
 * }
 */
class Solution {
    public int diameterOfBinaryTree(TreeNode root) {
        if (root == null)
            return 0;
        int[] diameter = new int[1];
        maxDepth(root, diameter);
        return diameter[0];
    }

    private int maxDepth(TreeNode node, int[] diameter) {
        if (node == null)
            return 0;
        int leftDepth = maxDepth(node.left, diameter);
        int rightDepth = maxDepth(node.right, diameter);
        diameter[0] = Math.max(diameter[0], leftDepth + rightDepth);
        return Math.max(leftDepth, rightDepth) + 1;
    }
}
// @lc code=end
