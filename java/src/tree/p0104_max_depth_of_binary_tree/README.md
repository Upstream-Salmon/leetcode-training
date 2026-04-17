# 104. Maximum Depth of Binary Tree / 104. 二分木の最大深さ

## Date / 実行日
2026-04-17

## Discussion / 解法の変遷
### English
I implemented both Recursive (DFS) and Iterative (BFS) solutions. 
- The **Recursive** approach uses Post-order traversal, calculating the depth as `1 + Math.max(left, right)`. It is highly concise but relies on the call stack.
- The **Iterative** approach utilizes a `Queue` to perform level-order traversal. By capturing the `queue.size()` at the beginning of each level, I was able to process nodes level-by-level and increment the depth counter accordingly. This pattern is foundational for many tree-based problems involving level-specific logic.

### 日本語
再帰法（DFS）と反復法（BFS）の両方で実装を行った。
- **再帰法**では帰りがけ順（Post-order）を採用し、深さを `1 + Math.max(left, right)` として算出した。簡潔な記述が可能だが、コールスタックに依存する。
- **反復法**では `Queue` を用いた階層順走査（Level-order traversal）を実装した。各階層の開始時に `queue.size()` を取得して固定することで、階層ごとにノードを処理し、深さを正確にカウントする手法を習得した。このパターンは、階層ごとの集計が必要な多くの応用問題の基礎となる。

## Complexity Analysis / 計算量分析
| Method / 手法 | Time Complexity / 時間計算量 | Space Complexity / 空間計算量 |
| :--- | :--- | :--- |
| **Recursive (DFS)** | $O(n)$ | $O(h)$ |
| **Iterative (BFS)** | $O(n)$ | $O(w)$ |

- **English:** - $n$ is the number of nodes. DFS space depends on tree height ($h$), whereas BFS space depends on the maximum width ($w$) of the tree.
- **日本語:** - $n$ は全ノード数。DFSの空間計算量は木の高さ（$h$）に、BFSは木の最大幅（$w$）に依存する。

## Key Learnings / 習得した知識
- Mastering **Level-order Traversal** with a fixed `size` variable in the `while` loop, which is a critical technique for Amazon/MS interviews.
- Understanding the difference between $O(h)$ and $O(w)$ space complexity and when to prefer one over the other based on tree shape.
- Leveraging `Math.max()` to write cleaner, more expressive Java code in recursive functions.

- AmazonやMSの面接で極めて重要な技術である、`while` ループ内での固定 `size` 変数を用いた **階層順走査** の習得。
- 空間計算量における $O(h)$ と $O(w)$ の違い、および木の形状に基づいた適切なアルゴリズム選択の理解。
- 再帰関数において `Math.max()` を活用し、よりクリーンで表現力豊かなJavaコードを記述する手法。