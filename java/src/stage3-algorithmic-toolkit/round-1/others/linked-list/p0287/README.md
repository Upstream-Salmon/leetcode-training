## [287] Find the Duplicate Number

### Date: 2026/07/01

### Discussion
#### Strategy (English)
The defining characteristic of this problem is its extremely restrictive constraints: $O(N)$ time, $O(1)$ auxiliary space, and **no mutation of the input array**. Standard approaches like sorting or using a HashSet are intentionally neutralized.

The key breakthrough is a psychological paradigm shift: **Treat the array as a Singly Linked List (Surogoku / Board Game)**.
1. **The Mapping**: Since the array contains $n + 1$ integers where each integer is between $1$ and $n$, every value `nums[i]` is guaranteed to be a valid next index. Thus, we can transition from index `i` to index `nums[i]` as if traversing a `node.next` pointer.
2. **The Graph Structure**: A duplicate number means multiple indices point to the same value (a convergence point). In a finite pointer path, this convergence inevitably creates an infinite loop (cycle). Therefore, the problem reduces to finding the entrance of the cycle using **Floyd's Tortoise and Hare Algorithm**.

**Two-Phase Traversal via `do-while`**:
- **Phase 1 (The Meet)**: `slow` moves 1 step (`nums[slow]`), `fast` moves 2 steps (`nums[nums[fast]]`). They will eventually meet at a random point inside the cycle. We use a `do-while` loop because both pointers start at index `0`; a standard `while` loop would instantly terminate without moving.
- **Phase 2 (The Origin)**: Reset `fast` to `0` (the start) and move both pointers at a synchronized speed of 1 step. Mathematically, the exact point where they meet again is guaranteed to be the entrance of the cycle, which represents the duplicate number.

#### Strategy (日本語)
本問題の核心は、「時間 $O(N)$」「追加空間 $O(1)$」かつ**「配列の書き換え禁止（ソート不可）」**という極めて凶悪な制約条件にある。HashSet やソートといった標準的なアプローチは完全に封殺されている。

この壁を突破する唯一のチート技が、**「配列を単方向連結リスト（すごろく）とみなす」**という強力なパラダイムシフト（発想の転換）である。
1. **ポインタへの変形**: 配列のサイズが $n + 1$ に対し、中身の数字が $1$ から $n$ に限定されているため、要素の値 `nums[i]` は「次の有効な部屋番号（インデックス）」として確実に再利用できる。つまり、インデックス `i` から `nums[i]` への移動を `node.next` の走査とみなすことができる。
2. **ループの必然性**: 「数字が重複している」ということは、2つの異なる部屋から同じ部屋へ矢印が合流していることを意味する。終わり（NULL）のない有限の道で合流が起きると、ルートは必ず無限ループ（循環サイクル）を形成する。したがって、本問題は**フロイドの循環検出アルゴリズム（兎と亀）**を用いて「サイクルの入り口」を特定する問題へと昇華される。

**`do-while` を用いた2段階制御**:
- **フェーズ1（遭遇）**: 亀（`slow`）は1歩（`nums[slow]`）、兎（`fast`）は2歩（`nums[nums[fast]]`）進む。2人はサイクル内のどこか（データ依存のバラバラな位置）で必ず出会う。初期値が両者とも `0` で衝突しているため、最初の1歩を無条件で踏み出させるために `do-while` 構文の採用が必須となる。
- **フェーズ2（特定）**: 兎（`fast`）をスタート地点（`0`）に強制ワープさせ、今度は両者とも「1歩ずつ」同速で進める。数学的（幾何学的）な定理により、バラバラな位置からスタートした2人が再び出会う場所は、100%確実に「ループの入り口（合流地点 ＝ 重複している数字）」となる。

### Complexity Analysis
- **Time Complexity**: $O(N)$
  The Tortoise and the Hare are guaranteed to meet within a few laps of the cycle, resulting in a deterministic linear runtime.
- **Space Complexity**: $O(1)$
  No auxiliary data structures are allocated. The algorithm only uses two primitive integer variables (`slow`, `fast`) to track the indices, perfectly satisfying the memory constraint.