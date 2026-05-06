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
        int depth = maxDepth(root);
        return depth != UN_BALANCED;
    }

    private int maxDepth(TreeNode curr) {
        if (curr == null)
            return 0;
        int leftLen = maxDepth(curr.left);
        if (leftLen == UN_BALANCED)
            return UN_BALANCED;
        int rightLen = maxDepth(curr.right);
        if (rightLen == UN_BALANCED)
            return UN_BALANCED;
        if (Math.abs(rightLen - leftLen) > 1)
            return UN_BALANCED;
        return Math.max(leftLen, rightLen) + 1;
    }
}
// @lc code=end

