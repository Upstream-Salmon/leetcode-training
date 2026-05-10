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
        Integer[] prev = {null};
        return validate(root, prev);
    }

    private boolean validate(TreeNode node, Integer[] prev) {
        if (node == null)
            return true;
        if (!validate(node.left, prev))
            return false;
        if (prev[0] != null && prev[0] >= node.val)
            return false;
        prev[0] = node.val;
        return validate(node.right, prev);
    }
}
// @lc code=end

