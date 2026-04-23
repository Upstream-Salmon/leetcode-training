## [36. Valid Sudoku / 有効な数独]

### Date / 実行日
2026-04-23

### Discussion / 日本語
数日間のブランクを経て再挑戦した際、`ArrayIndexOutOfBoundsException` が発生した。この原因は Java のデータ型仕様への理解不足にある。`board[i][j]` は `char` 型であり、そのまま `int` 型の変数に代入すると文字コード（ASCII）が取得されてしまう（例: '1' は 49）。配列のインデックスとして正しく 0-8 を得るためには、`'1'` を引く正規化処理が必須である。

また、重複チェックの `if` 文において `boxes[boxIdx]` と書くべき箇所を `rows[boxIdx]` と記述するタイポが発生した。多次元配列を扱う際は、どの配列がどの属性（行・列・ブロック）を管理しているのかを常に意識し、機械的な記述を避ける必要がある。Big Tech の面接では、こうした基本的な実装ミスを冷静に自己修正（Self-correct）できるかどうかも評価の対象となる。

### Discussion / English
Upon revisiting this problem after a short hiatus, I encountered an `ArrayIndexOutOfBoundsException`. This was due to a misunderstanding of Java's primitive type handling: assigning a `char` from `board[i][j]` directly to an `int` retrieves its ASCII value (e.g., '1' becomes 49). To obtain the correct 0-8 index for array access, it is mandatory to normalize the value by subtracting `'1'`.

Furthermore, a typo occurred in the validation logic where `rows[boxIdx]` was mistakenly written instead of `boxes[boxIdx]`. This experience highlights the necessity of maintaining a precise mental map of which array corresponds to which attribute (row, column, or box). In Big Tech interviews, the ability to calmly self-correct such implementation errors is highly regarded as a sign of strong debugging skills.

### Complexity Analysis / 計算量分析
- **Time Complexity / 時間計算量**: $O(1)$
  - Since the Sudoku board is always $9 \times 9$, the number of operations is constant (81 iterations). / 盤面サイズが $9 \times 9$（81操作）に固定されているため、操作回数は常に一定。
- **Space Complexity / 空間計算量**: $O(1)$
  - The space used by the three $9 \times 9$ boolean arrays is fixed and does not grow with the input. / 3つの $9 \times 9$ boolean配列が占めるメモリは固定されており、定数空間。

### Key Learnings / 学んだこと
- **Character Arithmetic in Java**: Always perform `char - '0'` or `char - '1'` when converting numeric characters to their integer equivalents for indexing. / 数字の `char` をインデックスとして扱う際は、必ず `'0'` や `'1'` を引いて整数に変換する習慣をつける。
- **Index Sensitivity**: Mapping 2D coordinates to a sub-box index using `(i / 3) * 3 + (j / 3)` is a high-frequency pattern in matrix problems. / 2次元座標をサブボックス・インデックスに変換する計算式の重要性を再認識。
- **Self-Correction Strategy**: Recognizing and fixing `OutOfBounds` errors quickly during an interview demonstrates technical maturity. / 例外が発生した際に、原因（型変換やタイポ）を即座に特定し修正するプロセスは、エンジニアとしての習熟度を示す。