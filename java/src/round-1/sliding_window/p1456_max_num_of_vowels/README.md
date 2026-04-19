# 1456. Maximum Number of Vowels in a Substring of Given Length

## Date
2026-04-13

## Discussion: English / 日本語
The goal of this problem is to find the maximum number of vowels in any contiguous substring of length $k$. A naive approach would involve checking all possible substrings of length $k$, leading to $O(n \cdot k)$ time complexity. By using a **Fixed-size Sliding Window**, we can optimize this to $O(n)$.

**Java-specific Implementation Details:**
* **Optimization with `boolean[]`**: Instead of using a `HashSet<Character>` or `String.indexOf()`, a `boolean[128]` array was used to achieve $O(1)$ time complexity for vowel checks with minimal overhead.
* **String to Char Array**: Converting the string to a `char[]` at the beginning avoids the overhead of repeated `s.charAt(i)` method calls and bounds checking in some JVM versions.
* **Early Exit**: If the current vowel count reaches $k$, we immediately return $k$ as it is the theoretical maximum, showcasing an efficiency-first mindset.

この問題の目的は、長さ $k$ の連続する部分文字列の中で母音の最大数を求めることです。素朴な手法では、長さ $k$ のすべての部分文字列をチェックするため $O(n \cdot k)$ の時間がかかりますが、**固定サイズのスライディングウィンドウ**を用いることで $O(n)$ に最適化しました。

**Java特有の実装の詳細:**
* **boolean[] による最適化**: `HashSet` や `String.indexOf()` を使う代わりに、`boolean[128]` 配列を使用しました。これにより、オーバーヘッドを最小限に抑えつつ $O(1)$ での母音判定を実現しました。
* **char配列への変換**: 文字列を最初に `char[]` に変換することで、ループ内での `s.charAt(i)` 呼び出しによるオーバーヘッドと境界チェックを回避しました。
* **早期リターン**: 現在の母音数が $k$ に達した時点で、それが理論上の最大値であるため即座に return します。これはパフォーマンスを重視する設計思想を反映しています。

## Complexity Analysis: English / 日本語
* **Time Complexity / 時間計算量**: $O(n)$
    * We iterate through the string once to build the initial window and once more to slide it. Each character is processed at most twice. / 最初のウィンドウ構築と、その後のスライドで文字列を走査します。各文字は最大2回しか処理されません。
* **Space Complexity / 空間計算量**: $O(1)$
    * The `boolean[128]` array and primitive variables use constant space. (Note: While `toCharArray()` uses $O(n)$ space, the algorithm itself can be implemented in $O(1)$ space using `charAt()`). / `boolean[128]` とプリミティブ変数は定数空間を使用します。（注：`toCharArray()` は $O(n)$ を消費しますが、アルゴリズム自体は `charAt()` を使うことで $O(1)$ 空間で実装可能です）。

## Key Learnings: English / 日本語
* **One-Pass Advantage**: Using a sliding window ensures each element is added and removed exactly once, which is the gold standard for performance in Big Tech interviews. / スライディングウィンドウを使用することで、各要素の追加と削除が正確に1回ずつ行われることが保証されます。これはBig Techの面接においてパフォーマンスの黄金律とされています。
* **Loop Separation**: Separating the initial window construction from the sliding phase makes the code cleaner and less prone to off-by-one errors compared to nested logic. / 最初のウィンドウ構築とスライドフェーズを物理的に分けることで、入れ子構造のロジックよりもコードが清潔になり、境界値エラーを防ぐことができます。
* **Interview Best Practice**: Demonstrating an understanding of the trade-off between `s.charAt()` (space efficient) and `s.toCharArray()` (often time efficient in Java) allows you to lead a high-level technical discussion with the interviewer. / `s.charAt()`（空間効率）と `s.toCharArray()`（Javaにおいてしばしば時間効率が良い）のトレードオフを理解していることを示すことで、面接官とハイレベルな技術的議論を行うことができます。