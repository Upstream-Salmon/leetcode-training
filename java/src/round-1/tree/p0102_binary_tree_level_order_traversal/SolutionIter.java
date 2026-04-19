package tree.p0102_binary_tree_level_order_traversal;

import java.util.ArrayList;
import java.util.List;
import tree.TreeNode;

public class SolutionIter {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        dfs(root, 0, result);
        return result;
    }

    private void dfs(TreeNode node, int level, List<List<Integer>> result) {
        if (node == null)
            return;

        if (level == result.size())
            result.add(new ArrayList<>());

        result.get(level).add(node.val);
        dfs(node.left, level + 1, result);
        dfs(node.right, level + 1, result);
    }
}
