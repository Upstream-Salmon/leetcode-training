# 235. Lowest Common Ancestor of a Binary Search Tree / 235. 二分探索木の最小共通祖先

## Date / 実行日
2026-04-18

## Discussion / 解法の変遷
### English
The key characteristic of a Binary Search Tree (BST) is that for any node, values in the left subtree are smaller and values in the right subtree are larger. 
We can find the Lowest Common Ancestor (LCA) by traversing from the root:
1. If both `p` and `q` are smaller than the current node, the LCA must be in the left subtree.
2. If both are larger, the LCA must be in the right subtree.
3. If they split (one smaller, one larger) or one of them is the current node, we have found the LCA.
This approach is highly efficient as it follows a single path down the tree.

### 日本語
二分探索木（BST）の「左は小さく、右は大きい」という特性を最大限に活かした解法。
根（root）から順に $p$ と $q$ の位置を比較しながら降りていく：
1. $p, q$ ともに現在のノードより小さければ、共通祖先は左側にある。
2. $p, q$ ともに現在のノードより大きければ、共通祖先は右側にある。
3. 左右に分かれた瞬間、あるいは現在のノードが $p$ か $q$ のいずれかである場合、そこが LCA である。
下から集計してくる必要がなく、上からターゲットを絞り込めるため非常に効率的。

## Complexity Analysis / 計算量分析
- **Time Complexity / 時間計算量**: $O(h)$
  - $h$ is the height of the tree. We only visit nodes along a single path.
  - 木の高さ $h$ に依存。一本のパスに沿ってノードを訪問するだけなので、$O(n)$ ではなく $O(h)$ となる。
- **Space Complexity / 空間計算量**: $O(h)$
  - Recursion stack depth. / 再帰スタックの深さ。

## Key Learnings / 習得した知識
- Utilizing BST properties to optimize search from $O(n)$ to $O(h)$.
- Identifying the "split point" in a BST as the LCA.
- BSTの特性を利用し、探索を $O(n)$ から $O(h)$ へ最適化する手法。
- BSTにおける「分岐点」がそのまま最小共通祖先になるという性質の理解。