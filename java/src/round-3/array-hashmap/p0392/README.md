# 392. Is Subsequence / 392. Is Subsequence

## Date / 実行日
2026-05-02

## Discussion / 考察
### English
Initially, I implemented the solution using a standard Two-Pointer approach, which is the foundational method for string sequence problems. However, to write more "Java-idiomatic" and concise code, I refactored it using `String.indexOf(int ch, int fromIndex)`. 

The key insight was utilizing the second argument of `indexOf`, which specifies the starting index for the search. By updating the search position to `prevIdx + 1` in each iteration, I could guarantee the relative order of characters in the subsequence without manually managing multiple pointers. This approach avoids redundant scans and leverages the JVM's intrinsic optimizations for string searching, potentially offering better performance than a manual `while` or `for` loop in real-world scenarios.

### 日本語
当初はポインタを2つ用意する標準的な「2ポインタ法」で実装したが、よりJavaらしく簡潔なコードを目指し、`String.indexOf(int ch, int fromIndex)` を用いた解法へリファクタリングを行った。

この解法の核心は、`indexOf` の第2引数である「検索開始位置」を活用した点にある。見つかったインデックスの次の位置（`prevIdx + 1`）から次の文字を検索し続けることで、2つのポインタを自前で管理することなく、サブシーケンスの定義である「文字の相対的な順序」を担保した。この手法は多重走査を防ぐだけでなく、JVM内部で高度に最適化（イントリンジック化）された検索処理を利用できるため、実環境において手書きのループより高いパフォーマンスを発揮する可能性がある。

## Complexity Analysis / 計算量分析
- **Time Complexity / 時間計算量**: $O(T)$
  - $T$ is the length of the string `t`. Since the search index only moves forward, each character in `t` is inspected at most once across all calls to `indexOf`. / $T$ は文字列 `t` の長さ。検索インデックスは常に前進するため、`indexOf` の呼び出し全体を通して `t` の各文字は最大1回しかスキャンされない。
- **Space Complexity / 空間計算量**: $O(1)$
  - The algorithm only uses a few primitive variables regardless of the input size. By using `s.charAt(i)` instead of `s.toCharArray()`, we avoid allocating additional memory for character arrays. / 入力サイズに関わらず、数個のプリミティブ変数のみを使用する。`s.toCharArray()` ではなく `s.charAt(i)` を使用することで、文字配列への追加のメモリ割り当てを回避している。

## Key Learnings / 学習ポイント
- **Leveraging Standard Libraries**: While manual loops are important for fundamental understanding, using built-in methods like `indexOf` can reduce human error (such as index-out-of-bounds) and improve maintainability. / 標準ライブラリの活用：手動ループは基礎理解に重要だが、`indexOf` のような組み込みメソッドを使うことで、境界値エラーなどの人的ミスを減らし、保守性を高めることができる。
- **Understanding Search Start Points**: In sequence-related problems, maintaining the current state (like `prevIdx`) is crucial for ensuring the relative order of elements. / 検索開始位置の制御：順序が重要な問題では、現在の状態（`prevIdx`）を保持し、検索範囲を適切に制御することが正確な判定に直結する。
- **Amortized Analysis**: Recognizing that nested-looking structures (a loop calling `indexOf`) can still result in $O(n)$ total time complexity if the internal pointer never backtracks is a vital skill for interviews. / 償却計算量の理解：一見するとループ内で関数を呼んでいるため重く見えるが、内部ポインタが逆戻りしない設計であれば全体で $O(n)$ に収まることを見抜く力は、面接において非常に重要である。