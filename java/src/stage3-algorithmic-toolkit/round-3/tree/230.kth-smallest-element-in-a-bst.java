/*
 * @lc app=leetcode id=230 lang=java
 *
 * [230] Kth Smallest Element in a BST
 */

// @lc code=start
/**
 * Definition for a binary tree node. public class TreeNode { int val; TreeNode left; TreeNode
 * right; TreeNode() {} TreeNode(int val) { this.val = val; } TreeNode(int val, TreeNode left,
 * TreeNode right) { this.val = val; this.left = left; this.right = right; } }
 */
class Solution {
    public int kthSmallest(TreeNode root, int k) {
        int[] count = new int[1];
        int[] ans = {-1};
        dfs(root, count, ans, k);
        return ans[0];
    }

    private void dfs(TreeNode curr, int[] count, int[] ans, int k) {
        if (curr == null || ans[0] >= 0) {
            return;
        }
        dfs(curr.left, count, ans, k);
        count[0]++;
        if (count[0] == k) {
            ans[0] = curr.val;
            return;
        }
        dfs(curr.right, count, ans, k);
    }
}
// @lc code=end

