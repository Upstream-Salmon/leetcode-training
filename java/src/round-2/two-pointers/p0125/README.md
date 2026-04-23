## [125. Valid Palindrome / 有効な数独]

### Date / 実行日
2026-04-23

### Discussion / 日本語
本問題では、メモリ効率を最大化するため、文字列の加工（`toLowerCase()` や `replaceAll()`）を一切行わず、空間計算量 $O(1)$ を達成する双方向ポインタ（Two Pointers）解法を実装した。

実装上の最大のポイントは、Javaの `Character` クラスが提供する `static` メソッドの活用である。`Character.isLetterOrDigit(c)` を用いることで、手動での範囲チェック（`'a' <= c && c <= 'z'` など）で陥りやすい「数字（'0'-'9'）の考慮漏れ」や「大文字の判定ミス」を確実に防ぐことができる。

また、ループ条件における等号（`=`）の有無についても精査した。内側のスキップ用ループにおいて `left < right` と厳密に制約することで、記号のみが続く入力等でポインタが互いを追い越し、`IndexOutOfBoundsException` を引き起こすリスクを排除した。

### Discussion / English
In this problem, I implemented a Two Pointers approach to achieve $O(1)$ space complexity by avoiding string manipulations like `toLowerCase()` or `replaceAll()`.

The key highlight of the implementation is the strategic use of Java's `Character` class `static` methods. By using `Character.isLetterOrDigit(c)`, I avoided common pitfalls associated with manual range checks, such as missing digits ('0'-'9') or uppercase letters.

Furthermore, I carefully evaluated the boundary conditions for the `while` loops. By using a strict `left < right` condition within the inner skipping loops, I ensured that pointers do not overshoot each other, thereby preventing `IndexOutOfBoundsException` even when processing strings consisting entirely of non-alphanumeric characters.

### Complexity Analysis / 計算量分析
- **Time Complexity / 時間計算量**: $O(n)$
  - Each character is visited at most once by the pointers. / 各文字をポインタが最大1回ずつ訪問するため。
- **Space Complexity / 空間計算量**: $O(1)$
  - No additional strings or arrays are allocated; only two integer pointers are used. / 追加の文字列や配列を確保せず、2つのポインタ変数のみを使用するため。

### Key Learnings / 学んだこと
- **Static vs. Instance Methods**: Understanding that `Character.toLowerCase(c)` (static) allows for per-character processing, which is more memory-efficient than `s.toLowerCase()` (instance) for large strings. / 1文字単位で処理する static メソッドを活用することで、インスタンスメソッドよりもメモリ効率の良い In-place 処理が可能になる。
- **Boundary Guard Logic**: Recognizing that `left < right` is often safer than `left <= right` in nested pointer loops to prevent index overflow during consecutive skips. / ネストされたループ内でポインタを移動させる際、`IndexOutOfBoundsException` を防ぐためには `left < right` による厳密な境界ガードが不可欠。
- **Standard Library Reliability**: Utilizing `Character.isLetterOrDigit()` ensures robust handling of both alphabets and digits, reducing the risk of manual logical errors. / 標準ライブラリを利用することで、英数字判定の網羅性を担保し、手動実装による論理バグを抑制できる。