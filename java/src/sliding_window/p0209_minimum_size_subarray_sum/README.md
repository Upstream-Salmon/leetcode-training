# 209. Minimum Size Subarray Sum / 最小サイズの部分配列の和

### Date / 実行日
2026-04-10

### Discussion / 解説
**English:**
This problem is a classic example of the **Sliding Window** technique. We expand the window using the `right` pointer to find a subarray that satisfies the condition (`curSum >= target`). Once satisfied, we attempt to shrink the window from the `left` to find the **minimum** length. This "expand and then shrink" process ensures that we check all potential minimum subarrays in $O(n)$ time.

**日本語:**
この問題は **スライディングウィンドウ** 手法の典型的な例です。`right` ポインタで窓を広げながら条件（合計がターゲット以上）を満たす範囲を探し、条件を満たした瞬間に `left` ポインタを動かして窓を「縮める」ことで、条件を維持できる**最小**の長さを追い込みます。この「広げてから縮める」一連の動きにより、$O(n^2)$ の全探索を回避し、$O(n)$ で効率的に最適解を見つけることができます。

### Complexity Analysis / 計算量分析
* **Time Complexity / 時間計算量**: $O(n)$
  - Although there is a `while` loop inside a `for` loop, each pointer (`left` and `right`) only moves from index `0` to `n` once.
  - `for` ループの中に `while` ループがありますが、`left` と `right` の各ポインタは配列を最大1回ずつしか走査しないため（合計 $2n$ 回の操作）。
* **Space Complexity / 空間計算量**: $O(1)$
  - Only a few integer variables are used for tracking sum and pointers.
  - 合計値とポインタを管理する数個の整数変数のみを使用するため。

### Key Learnings / 習得した知見
- **While vs If in Sliding Window**: Use `while` to continuously shrink the window until the condition is no longer met, ensuring the minimum window is captured.
- **Initialization for Minimum Problems**: Using `Integer.MAX_VALUE` as an initial value for minimum-finding logic.
- **Amortized Analysis**: Understanding that nested loops can still result in $O(n)$ time complexity if pointers only move in one direction.

- **スライディングウィンドウにおける While の重要性**: 最小値を求める際は、条件を満たさなくなるまで `while` で窓を削り続ける必要がある。
- **最小値問題の初期化**: 最小値を保持する変数は、配列サイズを超える大きな値（`Integer.MAX_VALUE`等）で初期化する定石を再確認。
- **ならし解析（Amortized Analysis）**: 2つのポインタが一方通行で動く限り、2重ループの見た目でも $O(n)$ であるという論理的根拠。