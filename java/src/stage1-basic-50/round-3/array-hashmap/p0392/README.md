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

# 392. Is Subsequence / 392. Is Subsequence

## Date / 実行日
2026-05-02

## Discussion / 考察
### English
This problem was approached in two stages: a standard two-pointer/library-based solution for a single query, and a pre-processing-based Binary Search solution for a multi-query scenario (Follow-up).

For the basic solution, `String.indexOf` with a search start index was used, achieving $O(T)$ time complexity by leveraging intrinsic JVM optimizations.

For the Follow-up scenario where $s$ is large in quantity, I implemented a pre-processing strategy. By constructing an index map (`List<Integer>[]`) of the string $t$, we can replace the linear scan with Binary Search (Upper Bound). In each step, we find the smallest index in the character's list that is greater than the previous index. This shifts the complexity per query from $O(T)$ to $O(S \log T)$, providing significant scalability when $T$ is large.

One technical challenge in Java is that generic arrays like `new List<Integer>[26]` cannot be directly instantiated due to type erasure. Using a raw type array and acknowledging the trade-off between type safety and memory efficiency (compared to `ArrayList<List<Integer>>`) is a key discussion point for technical interviews.

### 日本語
本問題では、単一のクエリに対する標準的な解法と、大量のクエリが飛んでくる状況（Follow-up）を想定した前処理＋二分探索解法の2段階で考察を行った。

基本解法では `String.indexOf` の検索開始位置引数を活用し、JVMの内部最適化（イントリンジック）を享受することで $O(T)$ の時間計算量を達成した。

Follow-upへの対応として、文字列 $t$ を一度走査して各文字の出現位置を記録するインデックスマップ（`List<Integer>[]`）を構築した。各文字の判定において、前回の出現位置より大きい最小のインデックスを二分探索（Upper Bound）で特定することで、1文字あたりの走査を $O(T)$ から $O(\log T)$ へ短縮。これにより、大量のクエリに対して高いスケーラビリティを持つ設計とした。

Java特有の仕様として、型消去（Type Erasure）の影響で `new List<Integer>[26]` のようなジェネリクス配列が直接生成できない点に留意した。RAW型でのインスタンス化と、`ArrayList<List<Integer>>` を用いた場合とのメモリ効率・型安全性のトレードオフを理解することは、技術面接における重要な評価ポイントとなる。

## Complexity Analysis / 計算量分析
### Multi-query Optimized (Binary Search) / 大量クエリ最適化版
- **Time Complexity / 時間計算量**: $O(T + S \log T)$
  - $T$ is the length of $t$ (pre-processing), and $S \log T$ is the search time for each query. / $T$ は $t$ の長さ（前処理）、$S \log T$ は各クエリごとの探索時間。
- **Space Complexity / 空間計算量**: $O(T)$
  - To store all indices of characters in $t$. / $t$ に含まれる全文字のインデックスを保持するため。

## Key Learnings / 学習ポイント
- **Space-Time Trade-off**: Learned how to sacrifice $O(T)$ space to buy $O(\log T)$ search speed, which is a fundamental concept in scalable system design. / 空間（メモリ）を犠牲にして探索速度（時間）を買う「Space-Time Trade-off」の概念を、具体的な実装を通じて習得した。
- **Binary Search Variations**: Implemented a "find the smallest element greater than X" logic (Upper Bound), which is more complex than a basic exact-match Binary Search. / 基本的な二分探索ではなく、「特定の値より大きい最小の要素を探す」という応用的な二分探索（Upper Bound）のロジックを自作した。
- **Java Language Specifications**: Deepened understanding of Java's generic array creation constraints and the use of the diamond operator `<>` for type inference. / Javaのジェネリクス配列生成の制限や、ダイヤモンド演算子 `<>` による型推論の活用など、言語仕様への理解を深めた。