# 11. Container With Most Water / 水を最も多く蓄えられる容器

### Date / 実行日
2026-04-09

### Discussion / 解説
**English:**
This problem is a classic application of the **Two Pointers** technique. The goal is to maximize the area $(right - left) \times \min(height[left], height[right])$. 
The core logic is to start with the maximum possible width (both ends) and move the pointer pointing to the **shorter line** inward. 
- **Why move the shorter line?** Since the height of the container is limited by the shorter line, moving the taller line will always result in a smaller area (the width decreases, and the height can never increase beyond the current shorter line). By moving the shorter line, we trade width for a potential increase in height, which is the only way to find a larger area.

**日本語:**
この問題は、**2ポインタ（Two Pointers）** 手法の典型的な応用例です。面積 $(right - left) \times \min(height[left], height[right])$ を最大化することが目的です。
最大幅（配列の両端）から開始し、常に**低い方の柱**を指すポインタを内側に動かすのが核心となるロジックです。
- **なぜ低い方を動かすのか？**: 容器の高さは低い方の柱によって制限されています。高い方の柱を動かしても、幅が狭まる一方で、高さが現在の低い柱を超えることは絶対にありません（面積は必ず減少します）。低い方の柱を動かすことで、幅の減少を補うほど高い柱が見つかる可能性に賭けるのが、最適解に辿り着く唯一の戦略です。

### Complexity Analysis / 計算量分析
* **Time Complexity / 時間計算量**: $O(n)$
  - The array is traversed exactly once by the two pointers meeting in the middle.
  - 左右のポインタが中央で出会うまで、配列を1回走査するだけで完了するため。
* **Space Complexity / 空間計算量**: $O(1)$
  - Only a few integer variables are used, regardless of the input size.
  - 入力サイズに関わらず、定数個の整数変数のみを使用するため。

### Key Learnings / 習得した知見
- **Greedy Logic in Two Pointers**: Learned how to prune the search space by recognizing that certain movements (moving the taller bar) can never yield a better result.
- **Optimization from $O(n^2)$ to $O(n)$**: Understood how identifying the "limiting factor" (the shorter bar) allows for a single-pass solution instead of a nested loop.
- **Mathematical Intuition**: Realized the importance of analyzing the formula ($Area = W \times H$) to determine pointer movement.

- **2ポインタにおける強欲法（Greedy）の適用**: 「改善の可能性が絶対にない状態（高い方の柱を動かすこと）」を切り捨てることで、探索範囲を劇的に絞り込めることを学んだ。
- **$O(n^2)$ から $O(n)$ への最適化**: 「何がボトルネックになっているか（低い方の柱）」を特定することで、2重ループを回避し、単一走査で解けることを理解した。
- **数式に基づいた直感**: 面積の公式（幅 × 高さ）の各要素が、ポインタの移動によってどう変化するかを数理的に分析する重要性を実感した。