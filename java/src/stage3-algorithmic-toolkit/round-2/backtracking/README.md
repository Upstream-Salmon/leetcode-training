# 90. Subsets II

## Date
2026/07/06

## Discussion

### Strategy
#### English
The core challenge of this problem is to generate all unique subsets from an array containing duplicate elements. The approach evolves from a simple 2-choice decision tree (Subsets I) into a multi-branch state-space tree managed via a **For-loop-based Backtracking paradigm**. 
By sorting the array initially, duplicate elements are placed adjacent to each other. During the exploration of each recursion frame, the condition `j > start && nums[j] == nums[j - 1]` is utilized to skip duplicate elements at the same tree depth. This structurally prunes identical search paths, ensuring that each slot in the subset only accepts a unique value once per level.

#### 日本語
本質的な課題は、重複要素を含む配列から「ユニークな部分集合」を過不足なく生成することである。解法は、Subsets I のような「選ぶ・選ばない」の2分岐ツリーから、**For-loop型（多分岐ツリー）のBacktrackingパラダイム**へと進化させる。
まず配列を事前ソートし、同値を隣接させる。各再帰フレーム内において、`j > start && nums[j] == nums[j - 1]` というガード句を用いることで、「同階層（同じスロット）での二度目の同値採用」を完全にスキップ（Pruning）する。

---

### Implementation Details
#### English
*   **Collection Paradigm (Pre-order Harvesting)**: Unlike the 2-choice tree where results are collected exclusively at the leaf nodes (`i == nums.length`), the For-loop paradigm treats every intermediate node in the recursion tree as a valid subset. Therefore, the current state of `curr` is copied and added to the result at the very beginning of each recursive call.
*   **Implicit Base Case**: An explicit base case like `if (start >= nums.length) return;` is structurally redundant. When `start` reaches `nums.length`, the loop condition `j < nums.length` evaluates to `false` automatically, causing the function to return safely without causing a `StackOverflowError`.
*   **Java Memory Efficiency**: A single `ArrayList<Integer>` instance (`curr`) is mutated destructively via `add()` and `remove()` operations, minimizing heap pressure and avoiding excessive Garbage Collection (GC) overhead during the deep traversal.

#### 日本語
*   **回収タイミング（先行インクリメント型）**: 2分岐ツリーのように最下層（木の葉）に達したときだけ回収するのではなく、For-loop型では「再帰関数に入ってきた時点の `curr`」がすでに有効な部分集合を構成している。そのため、関数の最頭部で毎回ディープコピーを生成して結果に格納する。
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

### Roadmap Status
*   **【必須：1周目で完遂】: For-loop Paradigm with In-place Pruning** ➔ The optimal approach for corporate interview standards, allowing $O(1)$ duplicate elimination during traversal without allocating extra tracking data structures.
*   **【推奨：2周目以降で挑戦】: 2-Choice Decision Tree (Include/Exclude) with index-skipping while-loop** ➔ An alternative model that collects data at leaf nodes, though it often results in less clean index manipulation compared to the For-loop model.

### Interview Architecture Insight
#### English
Understanding the topological difference between the **2-Choice Tree** and the **Multi-Branch For-loop Tree** is critical for senior-level interviews. In the For-loop paradigm, each loop iteration represents "deciding which candidate to adopt for the current slot." Consequently, moving to the next iteration (`j++`) implicitly represents the "exclude the current candidate" timeline. This insight eliminates the need for double recursive invocations within a single frame and prevents state-space explosion ($O(3^n)$).

#### 日本語
**「2分岐ツリー」と「For-loop型多分岐ツリー」のトポロジー（地形）の決定的な違い**を理解することが、シニア面接における評価の分水嶺となる。For-loop型において、ループの各ステップは「現在のスロット（番目）にどの候補を採用するか」の意思決定を意味する。したがって、ループが回る（`j++`）こと自体が「前の候補を選ばなかった世界線」への自動遷移となる。この構造的本質を掴むことで、無駄に2回目の再帰を呼び出して状態空間を大爆発（$O(3^n)$）させるバグを未然に防ぐことができる。