# 90. Subsets II

## Date
2026/07/06

## Discussion

### Strategy
#### English
The core challenge of this problem is to generate all unique subsets from an array containing duplicate elements. The approach evolves from a simple 2-choice decision tree into a multi-branch state-space tree managed via a **For-loop-based Backtracking paradigm**, which serves as the industry standard for deduplication tasks.
By sorting the array initially, duplicate elements are placed adjacent to each other. During the exploration of each recursion frame, the condition `j > start && nums[j] == nums[j - 1]` is utilized to skip duplicate elements at the same tree depth. This structurally prunes identical search paths, ensuring that each slot in the subset only accepts a unique value once per level.

#### 日本語
重複要素を含む配列から「ユニークな部分集合」を過不足なく生成することが本質的な課題である。解法は、「選ぶ・選ばない」の2分岐ツリーから、重複排除において絶対的な定石とされる**For-loop型（多分岐ツリー）のBacktrackingパラダイム**へと進化させる。
まず配列を事前ソートし、同値を隣接させる。各再帰フレーム内において、`j > start && nums[j] == nums[j - 1]` というガード句を用いることで、「同階層（同じスロット）での二度目の同値採用」を完全にスキップ（Pruning）する。

---

### Implementation Details
#### English
*   **Collection Paradigm (Pre-order Harvesting)**: Unlike the 2-choice tree where results are collected exclusively at the leaf nodes (`i == nums.length`), the For-loop paradigm treats every intermediate node in the recursion tree as a valid subset. Therefore, the current state of `curr` is copied and added to the result at the very beginning of each recursive call (Pre-order traversal).
*   **Implicit Base Case**: An explicit base case like `if (start >= nums.length) return;` is structurally redundant. When `start` reaches `nums.length`, the loop condition `j < nums.length` evaluates to `false` automatically, causing the function to return safely without causing a `StackOverflowError`.
*   **Java Memory Efficiency**: A single `ArrayList<Integer>` instance (`curr`) is mutated destructively via `add()` and `remove()` operations, minimizing heap pressure and avoiding excessive Garbage Collection (GC) overhead during the deep traversal.

#### 日本語
*   **回収タイミング（先行インクリメント型）**: 2分岐ツリーのように最下層（木の葉）に達したときだけ回収するのではなく、For-loop型では「再帰関数に入ってきた時点の `curr`」がすでに有効な部分集合を構成している。そのため、関数の最頭部（行きがけ）で毎回ディープコピーを生成して結果に格納する。
*   **暗黙的なベースケース**: `if (start >= nums.length) return;` のようなガード句は構造的に不要である。`start` が配列の長さに達した瞬間、`for` ループの継続条件が最初から `false` となり、関数は安全に突き抜けて終了する。
*   **Javaのメモリ効率化**: 単一の `ArrayList<Integer>` インスタンス（`curr`）を `add()` と `remove()` によって破壊的に使い回すことで、ヒープメモリの圧迫を防ぎ、過度なGC（ガベージコレクション）の発生を抑制している。

---

## Complexity Analysis

### Time Complexity
*   **$O(n \cdot 2^n)$**: There are at most $2^n$ possible subsets (bounded by the power set size). At each node in the state-space tree, we perform a deep copy of the `curr` list into the result, which takes $O(n)$ time. Sorting the array takes $O(n \log n)$, which is asymptotically dominated by the exponential expansion of the tree.

### Space Complexity
*   **$O(n)$**: Excluding the space required to store the output, the memory footprint is bounded by the maximum depth of the recursion stack, which is $O(n)$, and the auxiliary `curr` list which scales up to $n$ elements.

---

## Key Learnings

### Backtracking Paradigm Comparison

| Metric | For-loop Paradigm (Multi-branch Tree) | 2-Choice Paradigm (Include/Exclude Tree) |
| :--- | :--- | :--- |
| **Decision Unit** | "Which candidate should be adopted for the **current slot**?" / 「現在の**スロット（番目）**にどの候補を採用するか？」 | "Should this **specific element** be included or excluded?" / 「この**特定の要素**を結果に含めるか、含めないか？」 |
| **Deduplication Compatibility** | **Optimal**: Achieved in $O(1)$ via `j > start && nums[j] == nums[j-1]`. / **最適（定石）**: 追加メモリなしの $O(1)$ で同階層の枝を完全に剪定可能。 | **Poor**: Requires complex index manipulation via a `while` loop to skip elements. / **非推奨**: 重複を飛び越えるために複雑なポインタ制御が必要になり、バグの温床となる。 |
| **Tree Topology** | Dynamic height; branches decrease as choices are made. / **可変の高さ**: 選択肢を選ぶたびに、次に探索できる枝の数が動的に減少する構造。 | Fixed height equal to the array length $n$. / **固定の高さ**: 配列の長さ $n$ に対して、常に真っ直ぐ最下層（木の葉）まで落ちる構造。 |
| **Traversal / Output Order** | **Lexicographical Order** (Starts from `[]`, incrementally builds prefix). / **辞書順**: 空集合からスタートし、接頭辞（Prefix）が短い順に展開する。 | **Dense-to-Sparse** (Starts from all-inclusive `[1,2,3]`, finishes at `[]`). / **密から疎**: すべての要素を含んだ重い集合から始まり、最後に空集合に到達する。 |
| **Primary Use Cases** | Subsets II, Combination Sum, Permutations | Target Sum, 0-1 Knapsack, Partition Equal Subset Sum |

---

### Interview Architecture Insight: Advanced Output Control

#### Question from Interviewer
"If required to output the subsets sorted strictly by their size (length 0 → length 1 → length 2) without sorting the final result list, how would you modify the traversal architecture?"

#### Strategic Response
"To generate subsets sorted strictly by their element length without post-traversal sorting, we must pivot from a Depth-First Search (DFS) mindset to a **Breadth-First Search (BFS) / Level-Order Traversal** approach.

Instead of deep-diving down a single recursive path, we can initialize a queue with an empty list `[]`. For each element in the sorted `nums`, we process the current level of the queue. We duplicate each existing subset, append the new element (while applying the deduplication logic based on the element's historical appearance), and inject them back into the queue. This guarantees that subsets are discovered and stored in strict, non-decreasing order of their sizes, transforming the topological exploration from vertical to horizontal."

#### 日本語訳（面接官への切り返し）
「最終的な結果リストを後からソートすることなく、要素数の少ない順（長さ0 → 1 → 2）に部分集合を出力させるには、深さ優先探索（DFS/再帰）のパラダイムから、**幅優先探索（BFS）による階層順走査（Level-Order Traversal）**へアーキテクチャを切り替えます。

空集合 `[]` を初期値としてキュー（Queue）に格納します。ソート済みの `nums` から要素を1つずつ取り出し、現在キューにあるすべての部分集合に対して、その要素を『加えた新しいリスト』を生成してキューの後方に追加していきます（重複要素の場合は、直前のステップで生成されたリストのみに限定して拡張することで重複を排除します）。これにより、ツリーを横方向に1階層ずつ制覇していく構造となり、追加のソートコストを一切かけることなく、要素数順のクリーンな出力を完全に担保できます」