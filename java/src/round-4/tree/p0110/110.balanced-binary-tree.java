/*
 * @lc app=leetcode id=110 lang=java
 *
 * [110] Balanced Binary Tree
 */

// @lc code=start
/**
 * Definition for a binary tree node. public class TreeNode { int val; TreeNode left; TreeNode
 * right; TreeNode() {} TreeNode(int val) { this.val = val; } TreeNode(int val, TreeNode left,
 * TreeNode right) { this.val = val; this.left = left; this.right = right; } }
 */
class Solution {
    private static final int UN_BALANCED = -1;

    public boolean isBalanced(TreeNode root) {
        return maxDepth(root) != -1;
    }

    private int maxDepth(TreeNode node) {
        if (node == null)
            return 0;

        int leftDepth = maxDepth(node.left);
        int rightDepth = maxDepth(node.right);
        if (leftDepth == UN_BALANCED || rightDepth == UN_BALANCED)
            return UN_BALANCED;
        if (Math.abs(leftDepth - rightDepth) > 1)
            return UN_BALANCED;
        return Math.max(leftDepth, rightDepth) + 1;
    }
}
// @lc code=end

