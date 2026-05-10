## [128. Longest Consecutive Sequence / 最長連続要素数]

### Date / 実行日
2026-04-23

### Discussion / 日本語
本問題の核心は、時間計算量 $O(n)$ の制約下で「連続する数値」をいかに効率よく探索するかにある。

当初はソート（$O(n \log n)$）を検討したが、問題の制約を満たすために `HashSet` を採用した。HashSet を選択した決定的な理由は、特定の数値の有無を $O(1)$ で確認できる「高速な存在確認（Look-up）」が必要だったためである。

また、単なる探索では $O(n^2)$ になるリスクがあるが、「現在の数字がシーケンスの開始地点（リーダー）である場合のみカウントを開始する（`!set.contains(num - 1)`）」という条件分岐を導入することで、各要素への訪問回数をグローバルで定数回に抑え、線形時間での解法を実現した。

### Discussion / English
The core challenge of this problem is efficiently identifying consecutive sequences under a strict $O(n)$ time complexity constraint.

While sorting ($O(n \log n)$) was initially considered, a `HashSet` was chosen to meet the performance requirements. The primary motivation for using a `HashSet` was the need for $O(1)$ "Look-up" capabilities to instantly verify the existence of adjacent numbers.

To avoid a naive $O(n^2)$ approach, I implemented an optimization where counting only begins if the current number is the "leader" of a sequence (i.e., `num - 1` does not exist in the set). This ensures that each element is visited a constant number of times globally, achieving a linear time complexity.

### Complexity Analysis / 計算量分析
- **Time Complexity / 時間計算量**: $O(n)$
  - Building the set takes $O(n)$, and the search phase ensures each number is processed as a sequence start only once. / HashSetの構築に $O(n)$、探索フェーズでは各数字が開始地点として一度だけ処理されるため、全体で線形時間。
- **Space Complexity / 空間計算量**: $O(n)$
  - A HashSet is used to store all unique elements from the input array. / 入力配列の全ユニーク要素を保持するために $O(n)$ の空間を消費。

### Key Learnings / 学んだこと
- **Identifying HashSet Patterns**: When a problem requires frequent existence checks without regard to the original array order, a `HashSet` is the most powerful tool to reduce complexity from $O(n)$ to $O(1)$ per look-up. / 元の配列の順序に関係なく頻繁な存在確認が必要な場合、探索を $O(1)$ に短縮できる `HashSet` が最適解となる。
- **Sequence Leader Strategy**: By filtering for the start of a sequence, redundant nested loops can be transformed into an efficient amortized $O(n)$ process. / シーケンスの開始地点を特定する戦略により、無駄な二重ループを償却 $O(n)$ の効率的な処理へ変換できる。
- **Implicit Deduplication**: Utilizing a `Set` inherently handles duplicate inputs, simplifying the logic for counting unique consecutive streaks. / `Set` を利用することで重複要素が自動的に排除され、ユニークな連続要素のカウントが簡潔になる。