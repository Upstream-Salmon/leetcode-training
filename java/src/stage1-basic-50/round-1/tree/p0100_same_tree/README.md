# 100. Same Tree / 100. 同一の二分木

## Date / 実行日
2026-04-18

## Discussion / 解法の変遷
### English
This problem asks us to check if two binary trees are structurally identical and have the same node values. 
A **Pre-order Traversal** is the most efficient approach because we can perform "Early Return":
1. Check the current nodes (`p` and `q`). 
2. If both are `null`, we reached the end of a branch successfully.
3. If one is `null` or values differ, they are not the same.
4. Recursively check left subtrees and right subtrees.

### 日本語
2つの二分木が構造的に同じで、かつ各ノードの値が等しいかを判定する問題。
**先駆け順（Pre-order）**の再帰を用いるのが最も効率的である。理由は「早期リターン」が可能だからである：
1. 現在のノード (`p`, `q`) を比較する。
2. 両方が `null` なら、その枝の終端まで一致しているとみなす。
3. 片方が `null` だったり値が異なれば、即座に不一致 (`false`) を返す。
4. 自分たちが一致していれば、再帰的に「左同士」「右同士」をチェックする。

## Complexity Analysis / 計算量分析
- **Time Complexity / 時間計算量**: $O(n)$
  - We visit each node at most once. / 各ノードを最大1回ずつ訪問するため。
- **Space Complexity / 空間計算量**: $O(h)$
  - Where $h$ is the height of the tree, representing the recursion stack. / 木の高さ $h$ に依存する再帰スタック。

## Key Learnings / 習得した知識
- Synchronized traversal: Walking through two trees simultaneously using recursion.
- Base case handling for `null` nodes in tree comparison.
- 2つの木を同時に走査する再帰のパターン。
- 木の比較における `null` ノードの境界条件（ベースケース）の処理。