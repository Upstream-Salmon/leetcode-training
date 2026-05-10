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
        return dfs(root, prev);
    }

    private boolean dfs(TreeNode root, Integer[] prev) {
        if (root == null)
            return true;
        if (!dfs(root.left, prev))
            return false;
        if (prev[0] != null && prev[0] >= root.val)
            return false;
        prev[0] = root.val;
        return dfs(root.right, prev);
    }
}
// @lc code=end

