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
        int[] maxHolder = new int[] {Integer.MIN_VALUE};
        dfs(root, maxHolder);
        return maxHolder[0];
    }

    private int dfs(TreeNode node, int[] maxHolder) {
        if (node == null)
            return 0;
        int leftMax = Math.max(0, dfs(node.left, maxHolder));
        int rightMax = Math.max(0, dfs(node.right, maxHolder));

        int currMaxPath = node.val + leftMax + rightMax;
        maxHolder[0] = Math.max(maxHolder[0], currMaxPath);

        return node.val + Math.max(leftMax, rightMax);
    }
}
// @lc code=end

