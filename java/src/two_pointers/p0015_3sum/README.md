# 15. 3Sum / 3つの数の和

### Date / 実行日
2026-04-09

### Discussion / 解説
**English:**
The 3Sum problem is a classic expansion of the "Two Sum" pattern. A naive brute-force approach results in $O(n^3)$, which is unacceptable for large datasets. By sorting the array and fixing one element (`nums[i]`), we can transform the problem into finding two numbers that sum to `-nums[i]` using a **Two Pointers** approach. 

Key architectural decisions:
1. **Sorting**: Essential for the two-pointer logic and efficient duplicate handling.
2. **Double-layer Skip**: Identical values for `i` and subsequent `left`/`right` pointers must be skipped to ensure the uniqueness of triplets without the memory overhead of a `Set`.
3. **Early Exit**: If `nums[i] > 0` in a sorted array, no triplet can ever sum to zero from that point forward.

**日本語:**
3Sum問題は、"Two Sum" パターンの典型的な応用問題です。素朴な全探索（Brute-force）では $O(n^3)$ となり、大規模なデータセットでは通用しません。配列をソートし、1つの要素（`nums[i]`）を固定することで、残りの2つの数字を **2ポインタ（Two Pointers）** 手法で `-nums[i]` になるように探索し、$O(n^2)$ まで最適化しました。

設計上の重要な判断：
1. **ソートの実行**: 2ポインタ戦略と効率的な重複排除を実現するための必須ステップ。
2. **2層の重複スキップ**: `i` のループ開始時と、正解を見つけた後の `left`/`right` の移動時に、隣接する同じ値をスキップします。これにより、`Set` 等の追加メモリを使わずに結果のユニーク性を担保できます。
3. **早期リターン**: ソート済み配列において `nums[i] > 0` となった場合、それ以降のどの組み合わせも合計が0になることはないため、ループを打ち切ります。

### Complexity Analysis / 計算量分析
* **Time Complexity / 時間計算量**: $O(n^2)$
  - Sorting takes $O(n \log n)$. The main loop runs $n$ times, and the two-pointer scan also takes $O(n)$ per iteration. $O(n \log n) + O(n^2) = O(n^2)$.
  - ソートに $O(n \log n)$、メインループと2ポインタの走査で $O(n^2)$。支配的なのは $O(n^2)$。
* **Space Complexity / 空間計算量**: $O(1)$ (excluding output)
  - The algorithm itself uses constant extra space. In Java, `Arrays.sort()` may use $O(\log n)$ stack space for the sorting process.
  - 出力リストを除けば、アルゴリズム自体は定数メモリを使用する。（注：Javaの `Arrays.sort()` の内部処理でスタックメモリを $O(\log n)$ 消費する場合がある）

### Key Learnings / 習得した知見
- **Pattern Decomposition**: Complex problems can often be reduced to simpler sub-problems (3Sum → Two Sum II).
- **Pointer Boundary Control**: Understanding that `left` and `right` must not cross while skipping duplicates (`while (left < right && nums[left] == nums[left+1])`).
- **Standard Library Proficiency**: Using `Arrays.asList()` and `Arrays.sort()` to write cleaner, more professional Java code.
- **Big Tech Interview Standards**: Realized that handling duplicates via pointer manipulation is highly preferred over using a `HashSet` due to space efficiency.

- **問題の分解能力**: 複雑な問題も、既知のシンプルなサブ問題（3Sum → Two Sum II）に還元できる。
- **ポインタの境界制御**: 重複スキップ中も常に `left < right` 条件を維持し、インデックス外参照を防ぐ重要性を理解。
- **標準ライブラリの習熟**: `Arrays.asList()` や `Arrays.sort()` を使いこなし、Javaエンジニアとして清潔感のあるコードを書く。
- **Big Techの評価基準**: 重複排除を `HashSet` に頼らず、ポインタ操作で行うことがメモリ効率の観点から高く評価されることを学んだ。