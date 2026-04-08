# 567. Permutation in String / 文字列内の順列

### Date / 実行日
2026-04-09

### Discussion / 解説
**English:**
This problem was solved using a **Fixed-size Sliding Window**. The core requirement is to check if any contiguous substring in `s2` has the exact same character frequencies as `s1`. 
The refined approach focuses on:
- **Index-based Window Management**: Instead of using an explicit `left` pointer variable, we used `i - windowSize` to identify the element to be removed. This reduces the number of state-carrying variables and potential bugs.
- **Performance Optimization**: Converted strings to `char[]` to avoid repeated `charAt()` calls, which involve bounds checking in Java. 
- **Window Completion Check**: The condition `i >= windowSize - 1` ensures that we only perform frequency comparisons once the window has fully "grown" to the length of `s1`. 

**日本語:**
この問題は、**固定サイズのスライディングウィンドウ**を用いて解決しました。`s1` の順列が `s2` の連続した部分文字列として存在するかを確認するためには、文字の出現頻度と長さが完全に一致する区間を探す必要があります。
洗練された解法のポイントは以下の通りです：
- **インデックスによるウィンドウ管理**: 明示的な `left` ポインタ変数を使わず、`i - windowSize` を用いて削除対象の要素を特定しました。これにより、管理すべき状態変数を減らし、論理ミスを最小限に抑えています。
- **実行速度の最適化**: `charAt()` の繰り返し呼び出し（内部での範囲チェック）を避けるため、文字列を事前に `char[]` に変換してアクセス速度を向上させました。
- **ウィンドウ完成判定**: `i >= windowSize - 1` という条件を設けることで、ウィンドウが `s1` の長さに到達する前の不完全な状態での比較処理をスキップしています。

### Complexity Analysis / 計算量分析
* **Time Complexity / 時間計算量**: $O(n_1 + n_2)$
  - We iterate through `s1` to build the target frequency map ($O(n_1)$) and scan `s2` once ($O(n_2)$). The comparison `Arrays.equals` is $O(26)$, which is considered constant time.
  - `s1` の頻度表作成に $O(n_1)$、`s2` の走査に $O(n_2)$ を要する。配列の比較 `Arrays.equals` は $O(26)$ であり、定数時間とみなされる。
* **Space Complexity / 空間計算量**: $O(1)$
  - Two arrays of size 26 are used. This space is constant regardless of the input string length.
  - サイズ26の配列を2つ使用するが、これは入力文字列の長さに依存せず一定であるため。

### Key Learnings / 習得した知見
- **Fixed-size Window Mechanics**: Mastered the logic of "adding one, removing one" while maintaining a constant distance between the boundaries.
- **Index Calculation Stability**: Confirmed that using `i - windowSize` is a robust way to manage the trailing edge of a sliding window.
- **Avoiding Over-engineering**: While more complex $O(1)$ comparison methods exist, the $O(26)$ comparison with `Arrays.equals` is often preferred in interviews for its readability and lower risk of implementation errors.
- **Array-over-String Optimization**: Accessing elements directly from a `char[]` array is a valuable Java-specific optimization for performance-critical loops.

- **固定サイズウィンドウの仕組み**: 境界間の距離を一定に保ちながら「1つ入れ、1つ出す」というロジックを習得。
- **安定したインデックス計算**: `i - windowSize` を使うことで、ウィンドウの後端を確実に管理できることを確認。
- **過剰設計の回避**: より複雑な $O(1)$ 判定法も存在するが、可読性と実装ミスのリスクを考慮すると、`Arrays.equals` による比較が面接において非常にバランスの良い選択であることを理解。
- **配列アクセスの最適化**: Java 特有の最適化として、ループ内では `charAt()` よりも `char[]` への直接アクセスが有効であることを学んだ。