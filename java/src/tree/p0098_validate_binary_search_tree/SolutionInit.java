package tree.p0098_validate_binary_search_tree;

import tree.*;

public class SolutionInit {
    public boolean isValidBST(TreeNode root) {
        return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean validate(TreeNode node, long low, long high) {
        // 1. nodeがnullなら、そこまでは正しいのでtrue
        // 2. lowやhighの制限に引っかかったらfalse
        // 3. 左の子と右の子を、範囲を更新しながら再帰的にチェック
        if (node == null)
            return true;
        if (node.val <= low || node.val >= high)
            return false;

        return validate(node.left, low, node.val) && validate(node.right, node.val, high);
    }
}
