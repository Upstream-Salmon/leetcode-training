package tree.p0110;
/*
 * @lc app=leetcode id=110 lang=java
 *
 * [110] Balanced Binary Tree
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
    public boolean isBalanced(TreeNode root) {
        boolean[] isBalanced = { true };
        maxDepth(root, isBalanced);
        return isBalanced[0];
    }

    private int maxDepth(TreeNode node, boolean[] isBalanced) {
        if (node == null || isBalanced[0] == false)
            return 0;
        int leftDepth = maxDepth(node.left, isBalanced);
        int rightDepth = maxDepth(node.right, isBalanced);
        if (Math.abs(rightDepth - leftDepth) > 1) {
            isBalanced[0] = false;
        }
        return Math.max(leftDepth, rightDepth) + 1;
    }
}
// @lc code=end
