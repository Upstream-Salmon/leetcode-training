/*
 * @lc app=leetcode id=1448 lang=java
 *
 * [1448] Count Good Nodes in Binary Tree
 */

// @lc code=start
/**
 * Definition for a binary tree node. public class TreeNode { int val; TreeNode left; TreeNode
 * right; TreeNode() {} TreeNode(int val) { this.val = val; } TreeNode(int val, TreeNode left,
 * TreeNode right) { this.val = val; this.left = left; this.right = right; } }
 */
class Solution {
    public int goodNodes(TreeNode root) {
        return dfs(root, Integer.MIN_VALUE);
    }

    private int dfs(TreeNode curr, int prevMax) {
        if (curr == null)
            return 0;
        int count = 0;
        if (curr.val >= prevMax) {
            count++;
        }
        prevMax = Math.max(prevMax, curr.val);
        return count + dfs(curr.left, prevMax) + dfs(curr.right, prevMax);
    }
}
// @lc code=end

