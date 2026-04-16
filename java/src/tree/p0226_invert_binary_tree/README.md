# 226. Invert Binary Tree / 226. 二分木の反転

## Date / 実行日
2026-04-17

## Discussion / 解法の変遷
### English
I implemented two distinct approaches to master the fundamental tree traversal patterns:
1. **Recursive (DFS):** A concise approach using a "divide and conquer" mindset. It leverages the method call stack to handle depth-first traversal. 
2. **Iterative (BFS):** An approach using an explicit `Queue` data structure (`ArrayDeque`). This mimics a level-order traversal and avoids the risk of `StackOverflowError` in deep trees.

A key architectural decision was declaring the collection as `Queue<TreeNode> queue = new ArrayDeque<>()`. This follows the principle of "programming to an interface," making the code more flexible while utilizing the performance benefits of `ArrayDeque` (O(1) amortized for insertions and deletions).

### 日本語
木構造の基本パターンを習得するため、以下の2つの異なるアプローチを実装した。
1. **再帰法 (DFS):** 「分割統治」の考え方を用いた簡潔な手法。メソッドのコールスタックを利用して深さ優先で処理を行う。
2. **反復法 (BFS):** 明示的な `Queue` データ構造（`ArrayDeque`）を用いた手法。階層順走査をシミュレートし、深い木における `StackOverflowError` のリスクを回避できる。

設計上の重要な判断として、`Queue<TreeNode> queue = new ArrayDeque<>()` という宣言を採用した。これは「インターフェースに対してプログラミングする」という原則に従い、コードの柔軟性を保ちつつ、メモリ効率と速度に優れた `ArrayDeque`（挿入・削除の平均計算量 O(1)）の利点を活用するためである。

## Complexity Analysis / 計算量分析
| Method / 手法 | Time Complexity / 時間計算量 | Space Complexity / 空間計算量 |
| :--- | :--- | :--- |
| **Recursive (DFS)** | $O(n)$ | $O(h)$ |
| **Iterative (BFS)** | $O(n)$ | $O(w)$ |

- **English:**
  - $n$ is the number of nodes. Both methods visit each node exactly once.
  - Space complexity for DFS depends on the tree height ($h$), while BFS depends on the maximum width ($w$) of the tree.
- **日本語:**
  - $n$ はノード数。どちらの手法も各ノードを正確に1回ずつ訪問する。
  - 空間計算量は、DFSは木の高さ（$h$）に依存し、BFSは木の最大幅（$w$）に依存する。

## Key Learnings / 習得した知識
- **Interface Selection:** Choosing `Queue` over `Deque` when only FIFO operations are required to communicate intent clearly.
- **Performance Trade-offs:** Understanding that `ArrayDeque` is generally superior to `LinkedList` in Java for stack/queue operations due to better cache locality and lower memory overhead.
- **Robustness:** Identifying that iterative solutions are more robust for large-scale production systems at companies like Amazon to prevent stack overflow on skewed trees.

- **インターフェースの選択:** FIFO操作のみが必要な場合、意図を明確にするために `Deque` ではなく `Queue` インターフェースを選択する重要性。
- **パフォーマンスのトレードオフ:** Javaにおいて `ArrayDeque` は、キャッシュ効率とメモリオーバーヘッドの少なさから、スタック/キュー操作において `LinkedList` より一般的に優れていることの理解。
- **堅牢性:** Amazonのような企業の大規模システムでは、偏った木によるスタックオーバーフローを防ぐため、反復法の方が堅牢であるという実務的視点の獲得。