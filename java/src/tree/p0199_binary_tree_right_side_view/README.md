# 199. Binary Tree Right Side View / 102. 二分木の右側視点

## Date / 実行日
2026-04-19

## Discussion / 解法の変遷
### English
This problem is a direct application of Level Order Traversal (BFS). The "Right Side View" simply means capturing the last node of each level. By iterating through each level and checking if the current index `i` equals `levelSize - 1`, we can identify the rightmost node.

### 日本語
階層順走査（BFS）の直接的な応用問題。「右側から見た景色」とは、要するに「各階層の最後にあるノード」のことである。各階層のループにおいて、現在のインデックス `i` が `levelSize - 1` に達した瞬間のノードを記録することで、右端のノードのみを抽出できる。

## Complexity Analysis / 計算量分析
- **Time Complexity / 時間計算量**: $O(N)$
  - 全てのノードを一度ずつ走査するため。
- **Space Complexity / 空間計算量**: $O(W)$
  - Queueに保持する最大ノード数は、木の最大幅（もっとも横に広い階層の数）に依存するため。

## Key Learnings / 習得した知識
- **BFSの応用**: 標準的なBFSテンプレートに一行の条件分岐 (`if (i == levelSize - 1)`) を加えるだけで、視点を変えたデータ抽出が可能になる。
- **Java ArrayDequeの仕様**: `null` を `add` すると `NullPointerException` を投げるため、子ノードの追加前には必ず `null` チェックが必要。