# 42. Trapping Rain Water / 雨水のトラップ

## Date / 実行日
2026-04-25

## Discussion / 考察

### English
The optimal solution utilizes the Two-Pointer technique to achieve $O(1)$ space complexity. The core principle is that the water trapped at any index is limited by the lower of the maximum heights to its left and right. By comparing `height[left]` and `height[right]`, we can determine which side is the current bottleneck. If `height[left] <= height[right]`, we are certain that a wall at least as high as `height[right]` exists to the right, allowing us to calculate the water at `left` based solely on `leftMax`. A crucial implementation detail is the `left <= right` condition, ensuring no element is skipped during the final pointer convergence.

### 日本語
本問題の最適解は、2ポインタ法を用いて空間計算量 $O(1)$ を実現するものである。核心となる原理は、ある地点に溜まる水の量は「左右の最大高さのうち低い方」に制約されるという点にある。`height[left]` と `height[right]` を比較することで、どちらの側が現在のボトルネックかを判断できる。`height[left] <= height[right]` であれば、右側に少なくとも現在の `height[right]` 以上の壁が存在することが保証されるため、左側の `leftMax` のみに基づいてその地点の貯水量を確定できる。実装上の重要な詳細として、ポインタが重なる瞬間まで処理を行う `left <= right` 条件を採用し、全要素を漏れなく走査することが挙げられる。

## Complexity Analysis / 計算量分析
- **Time Complexity / 時間計算量**: $O(n)$
  - The entire array is traversed exactly once. / 配列全体を正確に1回走査するため。
- **Space Complexity / 空間計算量**: $O(1)$
  - Only constant extra space is required for pointers and max variables. / ポインタと最大値保持用の変数にのみ一定の空間を使用するため。

## Key Learnings / 学習ポイント
- **Decision making under uncertainty**: Learning how to calculate local values by leveraging global constraints (e.g., knowing a higher wall exists on the other side) is a hallmark of advanced algorithmic thinking. / 他方に高い壁があるという制約を利用して局所的な値を確定させる考え方は、高度なアルゴリズム思考の典型である。
- **Memory Optimization**: While the $O(n)$ space solution using Prefix/Suffix arrays is easier to conceive, the $O(1)$ space Two-Pointer approach is significantly more valued in interviews at companies like Amazon and Microsoft for its efficiency. / Prefix/Suffix配列を用いた $O(n)$ 空間の解法は直感的だが、AmazonやMicrosoftの面接では、よりメモリ効率の良い $O(1)$ の2ポインタ法が非常に高く評価される。