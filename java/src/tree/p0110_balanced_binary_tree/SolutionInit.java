package tree.p0110_balanced_binary_tree;

import tree.*;

public class SolutionInit {
    public boolean isBalanced(TreeNode root) {
        int result = maxDepth(root);
        return result != -1;
    }

    private int maxDepth(TreeNode node) {
        if (node == null)
            return 0;

        int left = maxDepth(node.left);
        if (left == -1)
            return -1;
        int right = maxDepth(node.right);
        if (right == -1)
            return -1;

        if (Math.abs(right - left) > 1)
            return -1;

        return Math.max(left, right) + 1;
    }
}
