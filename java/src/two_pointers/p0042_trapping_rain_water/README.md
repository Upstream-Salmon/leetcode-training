# 42. Trapping Rain Water / 雨水トラッピング

### Date / 実行日
2026-04-10

### Discussion / 解説
**English:**
This problem is solved using the **Two Pointers** technique, achieving $O(n)$ time complexity. The amount of water trapped at any bar depends on the minimum of the maximum height of bars on its left and right.
By using two pointers starting from both ends, we can maintain `leftMax` and `rightMax` on the fly. We always move the pointer pointing to the smaller height, because the water level is constrained by the lower boundary. If `height[left] < height[right]`, we know for sure that `leftMax` is the limiting factor for the current `left` position, regardless of the intermediate bars.

**日本語:**
この問題は **2ポインタ** 手法を用いることで、時間計算量 $O(n)$ で解くことができます。各地点に溜まる水の量は、「その地点の左側にある最大の高さ」と「右側にある最大の高さ」のうち、低い方に依存します。
配列の両端からポインタを動かし、その都度 `leftMax` と `rightMax` を更新します。水位は低い方の境界に制限されるため、常に「現在の高さが低い方」のポインタを内側へ進めます。`height[left] < height[right]` であるなら、右側に自分以上の壁があることが保証されているため、左側の最大値（`leftMax`）だけを考慮してその地点の貯水量を確定できます。

### Complexity Analysis / 計算量分析
* **Time Complexity / 時間計算量**: $O(n)$
  - We traverse the array only once with two pointers.
  - 2つのポインタで配列を1回走査するだけであるため。
* **Space Complexity / 空間計算量**: $O(1)$
  - No extra arrays are used; only four integer variables are maintained.
  - 追加の配列は使用せず、4つの整数変数のみを使用するため。

### Key Learnings / 習得した知見
- **Handling Hard Problems with Patterns**: Realized that even Hard-level problems can be solved by extending familiar patterns like Two Pointers.
- **Water Level Principle**: Understood that the global maximum is not always needed; knowing the local "lower boundary" is sufficient to compute the result.
- **Pointer Symmetry**: Learned the importance of symmetrical logic—moving `left` for `leftMax` and `right` for `rightMax`.

- **Hard問題へのパターン適用**: Hardレベルの問題であっても、2ポインタのような既知のパターンの延長線上で解けることを実感。
- **水位の原理**: 全体の最大値を知る必要はなく、その地点における「低い方の境界」が確定すれば計算可能であるという物理的直感を学んだ。
- **ポインタの対称性**: `left` を動かす時は `leftMax`、`right` を動かす時は `rightMax` という対称的なロジックを正確に実装する重要性を理解。