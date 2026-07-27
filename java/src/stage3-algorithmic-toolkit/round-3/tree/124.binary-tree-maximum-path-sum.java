/*
 * @lc app=leetcode id=124 lang=java
 *
 * [124] Binary Tree Maximum Path Sum
 */

// @lc code=start
/**
 * Definition for a binary tree node. public class TreeNode { int val; TreeNode left; TreeNode
 * right; TreeNode() {} TreeNode(int val) { this.val = val; } TreeNode(int val, TreeNode left,
 * TreeNode right) { this.val = val; this.left = left; this.right = right; } }
 */
class Solution {
    public int maxPathSum(TreeNode root) {
        int[] maxTotal = {Integer.MIN_VALUE};
        dfs(root, maxTotal);
        return maxTotal[0];
    }

    private int dfs(TreeNode curr, int[] maxTotal) {
        if (curr == null) {
            return 0;
        }
        int leftTotal = Math.max(0, dfs(curr.left, maxTotal));
        int rightTotal = Math.max(0, dfs(curr.right, maxTotal));
        int currTotal = leftTotal + rightTotal + curr.val;
        maxTotal[0] = Math.max(maxTotal[0], currTotal);
        return curr.val + Math.max(rightTotal, leftTotal);
    }
}
// @lc code=end

