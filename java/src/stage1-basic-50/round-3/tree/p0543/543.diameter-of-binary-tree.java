/*
 * @lc app=leetcode id=543 lang=java
 *
 * [543] Diameter of Binary Tree
 */

// @lc code=start
/**
 * Definition for a binary tree node. public class TreeNode { int val; TreeNode left; TreeNode
 * right; TreeNode() {} TreeNode(int val) { this.val = val; } TreeNode(int val, TreeNode left,
 * TreeNode right) { this.val = val; this.left = left; this.right = right; } }
 */
class Solution {
    public int diameterOfBinaryTree(TreeNode root) {
        int[] maxLen = {0};
        maxDepth(root, maxLen);
        return maxLen[0];

    }

    private int maxDepth(TreeNode node, int[] maxLen) {
        if (node == null)
            return 0;
        int leftLen = maxDepth(node.left, maxLen);
        int rightLen = maxDepth(node.right, maxLen);
        maxLen[0] = Math.max(maxLen[0], leftLen + rightLen);
        return Math.max(leftLen, rightLen) + 1;
    }

};

// @lc code=end

