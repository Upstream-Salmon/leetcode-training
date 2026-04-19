package tree.p0098_validate_binary_search_tree;

import tree.TreeNode;

public class SolutionInOrder {
    private long prev = Long.MIN_VALUE;

    public boolean isValidBST(TreeNode root) {
        if (root == null)
            return true;
        if (!isValidBST(root.left))
            return false;
        if (root.val <= prev)
            return false;
        prev = root.val;

        return isValidBST(root.right);
    }
}
