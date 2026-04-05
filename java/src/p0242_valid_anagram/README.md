# 0242. Valid Anagram / 有効なアナグラム

## Date / 実行日
2026-04-01

## Discussion / 考察

### English
This implementation utilizes a `HashMap` to count character frequencies, ensuring robustness even when the input contains Unicode characters beyond the standard ASCII range. By using `countMap.getOrDefault()`, the logic remains concise while effectively tracking character counts. The algorithm performs a two-pass scan: first to build the frequency map from string `s`, and second to decrement counts using string `t`. If a count drops below zero or a character is missing, it immediately returns `false`, optimizing the execution time for non-anagram cases.

### 日本語
本実装では `HashMap` を使用して文字の出現頻度をカウントした。これにより、標準的なASCII範囲を超えたUnicode文字が含まれる場合でも柔軟に対応可能な、堅牢な設計となっている。`getOrDefault()` を活用することで、頻度カウントのロジックを簡潔に保ちつつ、バグを抑制している。アルゴリズムは2パス構成で、1パス目で `s` の頻度表を作成し、2パス目で `t` を用いてカウントを減算する。カウントが 0 未満になるか、存在しない文字が現れた瞬間に `false` を返すことで、アナグラムでない場合の処理を効率化している。

## Complexity Analysis / 計算量分析

* **Time Complexity / 時間計算量**: $O(n)$
    * Linear traversal of both strings with average $O(1)$ time for Map operations. / 両方の文字列を線形に走査し、Map操作の平均時間が $O(1)$ であるため。
* **Space Complexity / 空間計算量**: $O(k)$
    * $k$ represents the number of unique characters in the input strings. / 入力文字列に含まれるユニークな文字数 $k$ に比例するメモリを消費するため。

## Key Learnings / 学んだこと
* **Unicode Readiness**: Using a Map over a fixed-size array demonstrates a scalable design mindset suitable for global applications. / 固定長配列ではなくMapを選択することで、多言語対応を意識した拡張性の高い設計思想を提示できた。
* **Early Failure Detection**: Immediate validation during the second pass improves the average-case performance. / 2パス目の走査中に即座に不一致を検知する手法により、平均的な実行時間を短縮できる。
* **Java Collection API**: Mastering `getOrDefault()` simplifies frequency tracking logic and enhances code readability. / `getOrDefault()` を使いこなすことで、頻度追跡ロジックを簡素化し、可読性を向上させることができた。

---
## V2: Array-based Optimization & Type Safety (Update: 2026-04-05)

### Discussion / 解法の変遷
**English / 英語**
In the second iteration, I evolved the solution from a `HashMap` to a **fixed-size integer array (`int[26]`)**. While `HashMap` is versatile for any character set (Unicode), an array is significantly faster and more memory-efficient when the input is restricted to lowercase English letters ('a'-'z'). 

I also addressed a subtle but critical Java-specific issue: **Unboxing and NullPointerExceptions**. When comparing a `Character` or `Integer` object from a Map with a primitive `int`, Java performs auto-unboxing. If the Map returns `null`, it leads to an NPE. Using a primitive `int[]` array completely eliminates this risk and improves null safety.

**Japanese / 日本語**
2周目の挑戦では、`HashMap` を用いた汎用的な解法から、**固定長配列（`int[26]`）** を用いた最適化解法へと進化させた。`HashMap` は Unicode 等の多様な文字セットに対応できる拡張性があるが、入力が英小文字に限られる場合は、配列の方がメモリ効率・実行速度ともに圧倒的に優れている。

また、Java 特有の重要な注意点である **「アンボクシングと NullPointerException」** の問題も考慮した。Map から取得した `Integer`（オブジェクト）と `int`（プリミティブ）を比較する際、Map が `null` を返すとアンボクシング時に NPE が発生する。プリミティブ型の `int[]` を採用することで、このリスクを構造的に排除し、より堅牢なコードを実現した。

### Complexity Analysis / 計算量分析
| Type | Complexity | Description |
| :--- | :--- | :--- |
| **Time Complexity** | $O(n)$ | We traverse both strings `s` and `t` once. Accessing an array index is $O(1)$. |
| **Space Complexity** | $O(1)$ | We use a fixed-size array of length 26, which does not grow with the input size $n$. |

### Key Learnings / 学んだポイント
- **Memory Optimization**: `s.charAt(i)` を使用することで、`s.toCharArray()` による一時的な配列作成を避け、メモリ消費を $O(n)$ から $O(1)$（追加分）に抑えた。
- **Primitive Efficiency**: プリミティブ型の配列は、オブジェクトのオーバーヘッドがなく、CPU キャッシュの恩恵を受けやすいため、Big Tech の高負荷システムにおいて極めて有効な最適化手法である。
- **Auto-unboxing Pitfalls**: ラッパークラス（`Integer`）とプリミティブ（`int`）の比較演算における `null` の挙動について深い理解を得た。