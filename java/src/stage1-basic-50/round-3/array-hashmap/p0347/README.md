# 347. Top K Frequent Elements / 上位 K 個の頻出要素

## Date / 実行日
2026-05-02

## Discussion / 考察
### Initial Approach / 初期アプローチ
Initially, a Max-Heap approach or sorting the entire frequency map was considered. However, sorting all $M$ unique elements takes $O(M \log M)$ time. To optimize this, a Min-Heap strategy with a fixed size of $k$ was implemented.

当初はMax-Heapの使用や、頻度マップ全体をソートする方法を検討しました。しかし、全 $M$ 個のユニーク要素をソートすると $O(M \log M)$ の時間がかかります。これを最適化するため、サイズを $k$ に固定したMin-Heap戦略を採用しました。

### Optimization with Min-Heap / Min-Heapによる最適化
By maintaining a Min-Heap of size $k$, we can effectively track the top $k$ elements. When the heap size exceeds $k$, the element with the minimum frequency is removed. This reduces the time complexity for heap operations from $O(\log M)$ to $O(\log k)$.

サイズ $k$ のMin-Heapを維持することで、効率的に上位 $k$ 個を追跡できます。ヒープサイズが $k$ を超えた際に最小頻度の要素を削除することで、ヒープ操作の計算量を $O(\log M)$ から $O(\log k)$ へ低減しました。

### Java Implementation Details / Java特有の実装詳細
- **Map.Entry & entrySet()**: Instead of repetitive `map.get()` calls, using `Map.Entry` objects within the PriorityQueue avoids redundant hash lookups.
- **Comparator.comparingInt**: Used for type safety and to prevent potential integer overflow issues compared to manual subtraction `(a, b) -> a - b`.
- **Method Reference**: Employed `Map.Entry::getValue` to improve code readability and maintain idiomatic Java standards.

- **Map.Entry と entrySet()**: `map.get()` を繰り返す代わりに、PriorityQueue 内で `Map.Entry` オブジェクトを直接扱うことで、不必要なハッシュルックアップを回避しました。
- **Comparator.comparingInt**: 手動の引き算 `(a, b) -> a - b` で発生し得る整数オーバーフローを防ぎ、型安全性を確保するために採用しました。
- **メソッド参照**: コードの可読性を高め、Javaの慣用的な標準に従うために `Map.Entry::getValue` を使用しました。

## Complexity Analysis / 計算量分析
- **Time Complexity / 時間計算量**: $O(N + M \log k)$
  - $N$ is the number of elements in `nums` (frequency map construction).
  - $M$ is the number of unique elements. Each insertion/removal in the heap of size $k$ takes $O(\log k)$.
  - $N$ は `nums` の要素数（頻度マップ作成）。$M$ はユニーク要素数。サイズ $k$ のヒープへの挿入・削除に $O(\log k)$ かかります。
- **Space Complexity / 空間計算量**: $O(N)$
  - The `HashMap` stores up to $N$ unique elements in the worst case. The `PriorityQueue` stores $k$ elements.
  - 最悪の場合、`HashMap` が $N$ 個の要素を保持します。`PriorityQueue` は $k$ 個の要素を保持します。

## Key Learnings / 主な学び
- **Heap vs. Memory Heap**: Clarified the distinction between the Heap data structure (a complete binary tree often implemented via arrays) and the Memory Heap (JVM's dynamic memory allocation area).
- **Scale-Out Mindset**: Understood that the $O(M \log k)$ approach is significantly more scalable than $O(M \log M)$ when $k \ll M$, which is common in large-scale data processing.
- **Robust Comparator Design**: Learned that utilizing built-in Comparator methods is essential for avoiding edge-case bugs like integer overflow in competitive programming and production code.

- **データ構造のHeapとメモリのHeap**: ヒープデータ構造（配列で実装される完全二分木）と、メモリ領域としてのヒープ（JVMの動的メモリ確保領域）の違いを明確に理解しました。
- **スケーラビリティの意識**: $k \ll M$ の場合、$O(M \log k)$ は $O(M \log M)$ よりも大幅にスケーラブルであり、大規模データ処理において極めて重要であることを学びました。
- **堅牢なComparator設計**: 組み込みの Comparator メソッドを使用することは、競技プログラミングや実務コードにおいて整数オーバーフローなどのエッジケースを回避するために不可欠であることを習得しました。