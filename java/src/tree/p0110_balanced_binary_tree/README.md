# 110. Balanced Binary Tree / 110. 平衡二分木判定

## Date / 実行日
2026-04-18

## Discussion / 解法の変遷
### English
A binary tree is balanced if, for every node, the height difference between its left and right subtrees is at most 1. 
The naive approach would be calling a `maxDepth` function for every node, leading to $O(n^2)$ complexity. 
I implemented an optimized **Bottom-up DFS** approach ($O(n)$):
1. Use a helper function that returns the height of the tree.
2. If a subtree is found to be unbalanced, return a special value `-1` (Error Code) immediately.
3. This allows us to bubble up the "unbalanced" state to the root without redundant calculations.

### 日本語
平衡二分木とは、全てのノードにおいて、左部分木と右部分木の高さの差が1以内である木のことである。
愚直に各ノードで `maxDepth` を呼び出すと $O(n^2)$ になるが、今回は**ボトムアップ型のDFS**を用いることで **$O(n)$** の最適化を実現した。
1. 高さを返すヘルパー関数内で判定も同時に行う。
2. もし部分木が不平衡（差が2以上）であれば、即座に特殊な値 `-1`（エラーコード）を返す。
3. これにより、無駄な再計算を避けつつ、不平衡な状態をルートまで一気に伝播（Bubble-up）させることができる。

## Complexity Analysis / 計算量分析
- **Time Complexity / 時間計算量**: $O(n)$
  - English: We visit each node exactly once.
  - 日本語: 各ノードを正確に1回ずつ訪問するため。
- **Space Complexity / 空間計算量**: $O(h)$
  - English: The recursion stack depends on the height ($h$) of the tree.
  - 日本語: 再帰スタックの深さが木の高さ（$h$）に依存するため。

## Key Learnings / 習得した知識
- Using a **sentinel value (-1)** to represent an invalid state within a recursive function.
- The concept of **Early Return** in recursion: stopping further exploration once the condition is violated.
- Understanding that "Balanced" must be satisfied at **every node**, not just the root.

- 再帰関数内で無効な状態を表すための**センチネル値（-1）**の活用。
- 条件に違反した時点で探索を打ち切る**早期リターン（Early Return）**の重要性。
- 「平衡」の条件はルートだけでなく、**全てのノード**で満たされる必要があるという定義の再確認。