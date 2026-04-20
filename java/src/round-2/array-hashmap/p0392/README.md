## 392. Is Subsequence / 部分列の判定

**Date**: 2026-04-21

### Discussion: English / 日本語

**English:** I used a **Two Pointers** approach to solve this problem efficiently. By maintaining one pointer for `s` and another for `t`, I can verify if all characters of `s` appear in `t` in the correct order. The pointer for `t` moves every iteration, while the pointer for `s` moves only when a match is found. If the `s` pointer reaches the end of the string, it confirms that `s` is a subsequence of `t`.

**日本語:** **2ポインタ（Two Pointers）** 手法を用いて効率的に解決しました。`s` と `t` それぞれにポインタを用意し、順序を守りながら文字が一致するかをチェックします。`t` のポインタは常に進めますが、`s` のポインタは文字が一致した時のみ進めます。最終的に `s` のポインタが末尾まで到達していれば、部分列であると判定できます。

### Complexity Analysis: English / 日本語

* **Time Complexity / 時間計算量**: $O(n)$
    * Where $n$ is the length of the string `t`. / `t` の長さを $n$ とすると、最大1回の走査で済むため。
* **Space Complexity / 空間計算量**: $O(1)$
    * Only two integer pointers are used. / 2つの整数ポインタのみを使用するため。

### Key Learnings: English / 日本語

* **Two Pointers Technique**: This is a fundamental pattern for string and array problems involving order and sequence. / 順序や連続性を扱う文字列・配列問題において、2ポインタは極めて基本的かつ強力なパターン。
* **Early Exit Logic**: The `while` loop condition naturally handles empty strings and early terminations, leading to clean and robust code. / `while` の条件設定により、空文字や早期終了が自然に処理され、コードの堅牢性が高まる。