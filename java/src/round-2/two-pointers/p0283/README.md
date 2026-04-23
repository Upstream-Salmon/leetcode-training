## [283. Move Zeroes / 0を移動 (Optimized Swap)]

### Date / 実行日
2026-04-23

### Discussion / 日本語
本問題において、最も効率的な One-pass（一回走査）解法である Swap 方式を実装した。

この解法の核心は、`lastNonZeroIdx` ポインタが常に「次に非ゼロ要素を受け入れるべき位置」を指し続ける点にある。非ゼロ要素が見つかるたびに、現在の要素と `lastNonZeroIdx` の要素を入れ替えることで、追加のループなしで前方に数字、後方に 0 を集約させることが可能となる。

2ステップ解法（上書き＋穴埋め）と比較して、配列への書き込み回数を最適化できるため、特に 0 が多く含まれる疎な配列においてパフォーマンス上の利点が大きい。また、この「条件を満たす要素をポインタ位置へ Swap する」という手法は、クイックソート等の高度なアルゴリズムにも通ずる重要な定石である。

### Discussion / English
I implemented the optimized Swap-based approach, which is the most efficient one-pass solution for this problem.

The essence of this method lies in the `lastNonZeroIdx` pointer, which consistently tracks the next available slot for a non-zero element. By swapping the current non-zero element with the one at `lastNonZeroIdx`, the non-zeroes are pushed forward and zeroes are simultaneously shifted backward without the need for a second pass.

Compared to the two-step approach (overwrite then fill), this method optimizes the number of write operations, providing a performance advantage especially in sparse arrays with many zeroes. Mastering this "swap-to-pointer" technique is a crucial milestone, as it forms the basis for more advanced algorithms like Quick Sort partitioning.

### Complexity Analysis / 計算量分析
- **Time Complexity / 時間計算量**: $O(n)$
  - Achieves the result in a single traversal of the array. / 配列の1回走査のみで完了するため。
- **Space Complexity / 空間計算量**: $O(1)$
  - Performed in-place with a single integer pointer and a temporary swap variable. / 1つのポインタと入れ換え用変数のみを使用し、その場で処理するため。

### Key Learnings / 学んだこと
- **One-Pass Logic**: The power of using swaps to eliminate the need for a secondary cleanup loop. / Swapを活用することで、後処理のループを不要にする One-pass ロジックの強力さを理解。
- **Partitioning Concept**: The fundamental idea of separating elements based on a condition (non-zero vs. zero) using two pointers. / 2つのポインタを使い、条件に基づいて要素を分離（パティショニング）する基礎概念を習得。