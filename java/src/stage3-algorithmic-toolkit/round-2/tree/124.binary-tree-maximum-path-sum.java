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
        int[] maxSumOfVaue = {Integer.MIN_VALUE};
        dfs(root, maxSumOfVaue);
        return maxSumOfVaue[0];
    }

    private int dfs(TreeNode curr, int[] maxSumOfVaue) {
        if (curr == null) {
            return 0;
        }
        int leftSum = Math.max(0, dfs(curr.left, maxSumOfVaue));
        int rightSum = Math.max(0, dfs(curr.right, maxSumOfVaue));
        maxSumOfVaue[0] = Math.max(maxSumOfVaue[0], leftSum + rightSum + curr.val);
        return curr.val + Math.max(leftSum, rightSum);
    }
}
// @lc code=end

