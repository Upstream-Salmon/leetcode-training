# 128. Longest Consecutive Sequence / 128. 最長連続要素数

## Date / 実行日
2026-04-05

## Discussion / 解法の変遷
**English / 英語**
Initially, a sorting-based approach was considered, which provides an intuitive solution with $O(n \log n)$ time complexity. However, to meet the $O(n)$ requirement often demanded in technical interviews at companies like Amazon or Microsoft, the strategy was shifted to using a `HashSet`. By utilizing the $O(1)$ average look-up time of a `HashSet`, we can identify the "start" of each sequence (where `num - 1` does not exist) and count the length of the sequence in a single pass through the set. This ensures that each element is processed a constant number of times.

**Japanese / 日本語**
当初は直感的なソートによる解法（時間計算量 $O(n \log n)$）を検討したが、AmazonやMicrosoftのテクニカル面接で求められる $O(n)$ の制約を満たすため、`HashSet` を活用した戦略へ移行した。`HashSet` の平均 $O(1)$ の検索効率を利用し、各連続する数列の「開始点」（`num - 1` が存在しない要素）を特定してからカウントを行うことで、各要素へのアクセスを最小限に抑える 1-pass 的なアプローチを実現した。

## Complexity Analysis / 計算量分析
| Type | Complexity | Description |
| :--- | :--- | :--- |
| **Time Complexity** | $O(n)$ | Building the `HashSet` takes $O(n)$, and the subsequent loop visits each number at most twice. / `HashSet` の構築に $O(n)$ かかり、各数字を最大2回しか走査しないため。 |
| **Space Complexity** | $O(n)$ | We store all $n$ elements in a `HashSet` to achieve $O(1)$ look-up time. / $O(1)$ の検索速度を実現するために、全 $n$ 個の要素を `HashSet` に格納するため。 |

## Key Learnings / 学んだポイント
**English / 英語**
- **Guard Clauses**: Implementing checks for `null` and empty arrays is critical for production-grade code and is a minimum requirement in Big Tech interviews.
- **Starting Point Logic**: The optimization to only start counting when `num - 1` is missing is the key to reducing the time complexity from $O(n^2)$ to $O(n)$.
- **Trade-offs**: Understood the trade-off between time and space; while sorting uses $O(1)$ extra space (ignoring recursion stack), the `HashSet` approach prioritizes time efficiency at the cost of $O(n)$ space.

**Japanese / 日本語**
- **ガード句の重要性**: `null` や空配列のチェックを冒頭で行うことは、商用レベルのコードとして必須であり、Big Techの面接においても最低条件である。
- **開始点特定のロジック**: `num - 1` が存在しない場合のみカウントを開始するという工夫が、計算量を $O(n^2)$ から $O(n)$ へ劇的に改善させる鍵となる。
- **トレードオフの理解**: 時間と空間のトレードオフを再認識した。ソート解法は空間を節約できる可能性があるが、`HashSet` 解法は空間を犠牲にして実行速度（時間効率）を優先している。