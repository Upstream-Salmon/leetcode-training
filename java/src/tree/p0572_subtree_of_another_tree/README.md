# 572. Subtree of Another Tree / 572. 別の木の部分木判定

## Date / 実行日
2026-04-18

## Discussion / 解法の変遷
### English
I implemented a **dual-recursion** strategy to solve this problem:
1. **The Searcher (`isSubtree`)**: Traverses each node in the main tree to find a potential starting point.
2. **The Verifier (`isSameTree`)**: Once a node is picked, it checks if the structure and values match `subRoot` exactly.
By combining these two, we ensure that every possible subtree within `root` is compared against `subRoot`.

### 日本語
**「二重再帰」**戦略を用いて実装。
1. **探索役 (`isSubtree`)**: メインの木を巡回し、部分木の起点となる候補を一つずつ探す。
2. **鑑定役 (`isSameTree`)**: 候補となるノードが見つかるたびに、そこから先の構造と値が `subRoot` と完全に一致するかを判定する。
「どこかにあれば良い」という探索の論理（OR）と、「すべて一致しなければならない」という判定の論理（AND）を組み合わせることで、正確な部分木判定を実現した。

## Complexity Analysis / 計算量分析
- **Time Complexity / 時間計算量**: $O(N \times M)$
  - $N$: nodes in `root`, $M$: nodes in `subRoot`.
- **Space Complexity / 空間計算量**: $O(H_{root})$
  - Max depth of the recursion stack.

## Key Learnings / 習得した知識
- Understanding **Nested Recursion**: Calling a recursive helper (`isSameTree`) inside another recursive function (`isSubtree`).
- The difference between **Identity** (Same Tree) and **Containment** (Subtree).
- 二重再帰の構造：探索のための再帰の中で、判定のための再帰を呼び出す設計。
- 「同一性（Same）」と「包含性（Subtree）」の違いと、それぞれの実装パターン。