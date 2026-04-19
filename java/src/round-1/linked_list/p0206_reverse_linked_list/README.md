# 206. Reverse Linked List / 206. 単方向リストの反転

## Date / 実行日
2026-04-14

## Discussion / 考察
### English
The core challenge of this problem is reversing the direction of pointers without losing the reference to the rest of the list. Initially, a Brute Force approach might involve copying values into an array and creating a new list, but this would require $O(n)$ space. 

The optimized Iterative approach uses three pointers (`prev`, `curr`, `next`) to reverse the list in-place. A critical point is the order of operations inside the loop: we must store the `next` node before overwriting `curr.next`. A common pitfall is forgetting to update the `prev` pointer, which results in a broken chain. In Java, this iterative method is preferred over recursion to avoid `StackOverflowError` on large datasets due to the lack of tail-call optimization in the JVM.

### 日本語
この問題の核心は、リストの後半への参照を失わずにポインタの向きを反転させることにあります。素朴な解法（Brute Force）としては、一度配列に値を格納してから新しいリストを作成する方法が考えられますが、これでは $O(n)$ の空間計算量が必要になります。

最適化されたイテレーティブな解法では、3つのポインタ（`prev`, `curr`, `next`）を用いて、インプレース（元のメモリ上）で反転を行います。重要なのはループ内の操作順序であり、`curr.next` を書き換える前に必ず `next` ノードを退避させる必要があります。よくあるバグとして `prev` ポインタの更新忘れがあり、これが起きるとリストの接続が途切れてしまいます。Javaにおいては、JVMが末尾再帰最適化を保証していないため、スタックオーバーフローのリスクを避けるべく、再帰よりもこの繰り返し法が推奨されます。

## Complexity Analysis / 計算量分析
- **Time Complexity / 時間計算量**: $O(n)$
  - Each node in the list is visited exactly once. / 各ノードを一度ずつ走査するため。
- **Space Complexity / 空間計算量**: $O(1)$
  - The reversal is done in-place using only a few pointers. / 追加のデータ構造を使用せず、数個のポインタ変数のみで完結するため。

## Key Learnings / 習得した知識
- **Single Pass Efficiency**: Reversing in a single traversal is the standard expectation in Big Tech interviews. / 1パスでの反転は、Big Techの面接における標準的な期待値である。
- **Guard Clauses**: While explicit `null` checks at the beginning are good practice, designing a loop that naturally handles empty inputs (like `while (curr != null)`) leads to cleaner, more professional code. / 冒頭の `null` チェックも重要だが、空の入力を自然に処理できるループ設計（`while (curr != null)` など）は、よりクリーンでプロフェッショナルなコードに繋がる。
- **Pointer Synchronization**: The "Keep -> Reverse -> Slide -> Slide" sequence is a fundamental pattern for many Linked List problems. / 「退避 → 反転 → 移動 → 移動」のシーケンスは、多くの連結リスト問題に共通する基礎パターンである。