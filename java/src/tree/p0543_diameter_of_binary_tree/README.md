# 543. Diameter of Binary Tree / 543. 二分木の直径

## Date / 実行日
2026-04-18

## Discussion / 解法の変遷
### English
The key to this problem is realizing that the longest path (diameter) does not necessarily pass through the root node. Therefore, we must calculate the potential diameter at **every node** during our traversal.

I implemented a recursive DFS approach:
- **The Helper (`maxDepth`):** Calculated the height of the current node (edges/nodes from the leaf).
- **The Global State (`maxDiameter`):** Since Java passes primitive `int` by value, a field variable was used to share and update the maximum diameter across all recursive calls.
- **The Logic:** At each node, the "diameter candidate" is the sum of the left subtree's height and the right subtree's height.

### 日本語
この問題の肝は、「最長パス（直径）は必ずしもルートを通るとは限らない」という点にある。そのため、探索中の**全てのノード**において、そこを頂点とした場合の直径を計算する必要がある。

以下の構成で再帰的DFSを実装した：
- **ヘルパーメソッド (`maxDepth`):** 各ノードの「高さ」を計算して親に返す。
- **フィールド変数 (`maxDiameter`):** Javaの `int` は値渡しであり、再帰のスタック間で状態を共有できない。そのため、全ノードで共通して参照・更新できるフィールド変数に最大値を記録した。
- **ロジック:** 各ノードにおいて、`左の高さ + 右の高さ` を計算し、それが暫定の最大直径（`maxDiameter`）を超える場合に更新を行う。

## Complexity Analysis / 計算量分析
| Complexity / 計算量 | Analysis / 分析 |
| :--- | :--- |
| **Time Complexity / 時間計算量** | $O(n)$ - Each node is visited exactly once. / 各ノードを一度ずつ訪問するため。 |
| **Space Complexity / 空間計算量** | $O(h)$ - The recursion stack depends on tree height. / 再帰スタックの深さが木の高さ $h$ に依存するため。 |

## Key Learnings / 習得した知識
- **Separation of Concerns in Recursion:** Distinguishing between the **return value** (used for calculation in the parent node) and the **side effect** (updating the final answer).
- **Variable Scope in Java:** Understanding why local `int` variables cannot track state across recursive calls and how to use fields or arrays as a "shared whiteboard."
- **Definition of Height:** Clarifying whether a problem defines height by edges (diameter) or nodes (max depth).

- **再帰における役割分離:** 「親に返す値（高さ）」と「副作用で更新する値（直径の最大値）」を切り分けるテクニック。
- **Javaの変数スコープ:** なぜローカル変数（`int`）では再帰をまたいだ状態保持ができないのか、その理由とフィールド変数による解決策の理解。
- **高さの定義:** 問題がエッジ数（直径）とノード数（最大深さ）のどちらを基準にしているかを意識する重要性。

## Code Snippet / 実装のポイント
```java
private int maxDepth(TreeNode node) {
    if (node == null) return 0;
    
    // 子から「高さ」の情報を集約
    int left = maxDepth(node.left);
    int right = maxDepth(node.right);
    
    // 自身のノードを通る「直径」を計算し、グローバル最大値を更新（副作用）
    maxDiameter = Math.max(maxDiameter, left + right);
    
    // 親ノードには、自身の「高さ」を返す
    return Math.max(left, right) + 1;
}