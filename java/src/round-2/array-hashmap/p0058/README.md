## 58. Length of Last Word / 最後の単語の長さ

**Date**: 2026-04-21

### Discussion: English / 日本語

**English:** The key to this problem is handling trailing spaces. By iterating **backwards** from the end of the string, we can first skip any trailing whitespace and then count the characters of the last word until we hit another space or the beginning of the string. This approach is more efficient than splitting the string, as it avoids extra memory allocation for an array of strings.

**日本語:** この問題のポイントは、末尾に存在する空白の処理です。文字列を**後ろから走査**することで、まず末尾の空白をスキップし、次に空白または先頭にぶつかるまで文字をカウントすることで最後の単語の長さを特定できます。`split()` を使って配列を作る方法よりも、余計なメモリ割り当てが発生しないため効率的です。

### Complexity Analysis: English / 日本語

* **Time Complexity / 時間計算量**: $O(n)$
    * In the worst case, we traverse the string once. / 最悪の場合でも文字列を1回走査するのみ。
* **Space Complexity / 空間計算量**: $O(1)$
    * We only use a few integer variables. / 整数変数のみを使用するため。

### Key Learnings: English / 日本語

* **Right-to-Left Traversal**: For problems asking about the "last" something, starting from the end is usually the most direct path. / 「最後の〜」を問う問題では、末尾から走査するのが最も直感的かつ効率的。
* **While-Loop Precision**: Using separate `while` loops for "skipping" and "counting" makes the logic clear and easy to debug. / 「スキップ用」と「カウント用」で `while` ループを分けることで、ロジックが明確になりバグも防ぎやすくなる。