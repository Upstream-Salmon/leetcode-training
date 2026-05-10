# 424. Longest Repeating Character Replacement / 文字置換を含む最長連続部分文字列

### Date / 実行日
2026-04-09

### Discussion / 解説
**English:**
The initial consideration was how to efficiently determine the "validity" of a substring. A brute-force approach exploring all substrings would lead to $O(n^2)$ or $O(n^3)$. By transitioning to a **Sliding Window** approach, we optimized this to $O(n)$. 

Key technical points discussed:
- **Variable Window Logic**: The window size is expanded with the `right` pointer. If the "characters to be replaced" (total window length - `maxFreq`) exceeds $k$, the `left` pointer must shift to shrink the window.
- **Java Specifics**: Using an `int[26]` array instead of `HashMap<Character, Integer>` is a best practice in Java for such constraints (uppercase letters only). This avoids the overhead of auto-boxing and improves cache locality.
- **maxFreq Optimization**: We analyzed whether `maxFreq` needs to be recalculated when `left` moves. We concluded that since we only care about the global maximum length, which only increases when a new `maxFreq` is found, the strict update of `maxFreq` during shrinkage is not required.
- **Refinement**: Initial logic had minor bugs such as incorrect index calculations (`left - right` instead of `right - left + 1`) and the timing of `maxLength` updates, which were corrected to ensure the window is always in a valid or optimally-sized state.

**日本語:**
当初の検討事項は、いかに効率的に部分文字列の「有効性」を判定するかでした。全部分文字列を探索する全探索（Brute Force）では $O(n^2)$ または $O(n^3)$ を要しますが、**スライディングウィンドウ**手法へ移行することで $O(n)$ へ最適化しました。

議論された主な技術的ポイント：
- **可変ウィンドウのロジック**: `right` ポインタでウィンドウを広げ、「置換が必要な文字数（全幅 - `maxFreq`）」が $k$ を超えた場合にのみ `left` ポインタを動かして縮小します。
- **Java特有の仕様**: 英大文字のみという制約下では、`HashMap` ではなく `int[26]` 配列を使用するのが Java のベストプラクティスです。これはオートボクシングのオーバーヘッドを避け、メモリ効率を最大化するためです。
- **maxFreqの最適化**: `left` が移動した際に `maxFreq` を再計算すべきか検討しました。最終的な結論として、最大長を更新するのは「過去最高の `maxFreq`」が現れた時のみであるため、縮小時に厳密に減少させる必要はないという最適化を理解しました。
- **バグの振り返り**: 初期の実装ではインデックス計算の順序（`left - right` との取り違え）や、`maxLength` の更新タイミングに不備がありましたが、ウィンドウが常に有効または最適なサイズを維持するように修正を行いました。

### Complexity Analysis / 計算量分析
* **Time Complexity / 時間計算量**: $O(n)$
  - Each character is processed by the `right` and `left` pointers at most once.
  - 各文字は `right` ポインタと `left` ポインタによって最大1回ずつ処理されるため。
* **Space Complexity / 空間計算量**: $O(1)$
  - The frequency array size is fixed at 26, which is independent of the input string length $n$.
  - 頻度管理用の配列サイズは26で固定されており、入力文字列の長さ $n$ に依存しないため。

### Key Learnings / 習得した知見
- **Sliding Window Skeleton**: Understand the fundamental template: expand `right`, check condition, shrink `left` if necessary, and update results.
- **Guard Clause Design**: Implementing `if (s == null || s.length() == 0)` at the entry point is critical for robustness in professional coding.
- **Choosing the Right Variable Names**: Using descriptive names like `windowStart` / `windowEnd` or `maxSameCharCount` enhances code readability and reduces logic errors compared to simple `left` / `right`.
- **Constraint Leveraging**: Using `int[26]` instead of `int[Character.MAX_VALUE]` demonstrates an engineer's ability to optimize based on problem constraints.

- **スライディングウィンドウの骨組み**: 「`right` を広げる → 条件判定 → 必要に応じて `left` を縮める → 結果更新」という基本テンプレートを習得。
- **ガード句の設計思想**: 冒頭での `null` や空文字のチェックは、プロフェッショナルなコーディングにおいて堅牢性を担保するための必須工程である。
- **適切な変数選択**: `left` / `right` よりも `windowStart` / `windowEnd`、あるいは `maxSameCharCount` といった具体的な命名を選ぶことで、可読性が向上し論理ミスを防げることを学んだ。
- **制約の活用**: `Character.MAX_VALUE` などの過剰な設計を避け、制約に基づいた `int[26]` を選択することは、Big Techが求める効率的なエンジニアリング能力の証明となる。