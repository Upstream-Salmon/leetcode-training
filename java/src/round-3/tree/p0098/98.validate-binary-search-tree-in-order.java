/*
 * @lc app=leetcode id=98 lang=java
 *
 * [98] Validate Binary Search Tree
 */

// @lc code=start
/**
 * Definition for a binary tree node. public class TreeNode { int val; TreeNode left; TreeNode
 * right; TreeNode() {} TreeNode(int val) { this.val = val; } TreeNode(int val, TreeNode left,
 * TreeNode right) { this.val = val; this.left = left; this.right = right; } }
 */
class Solution {
    public boolean isValidBST(TreeNode root) {
        long[] prev = {Long.MIN_VALUE};
        return inOrder(root, prev);
    }

    private boolean inOrder(TreeNode node, long[] prev) {
        if (node == null)
            return true;
        boolean leftResult = inOrder(node.left, prev);
        if (!leftResult)
            return false;
        if (prev[0] < node.val) {
            prev[0] = node.val;
        } else {
            return false;
        }
        return inOrder(node.right, prev);
    }
}
// @lc code=end

