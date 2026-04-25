# 209. Minimum Size Subarray Sum / 最小サイズの部分配列の和

## Date / 実行日
2026-04-25

## Discussion / 考察

### English
In this iteration, I clarified the precise timing for updating the result in a Sliding Window. Updating the `minLen` outside the `while` loop is incorrect because the window no longer satisfies the `sum >= target` condition after the loop terminates. The update must happen while the condition holds true. Additionally, I ensured that the return value correctly handles cases where no valid subarray exists by checking against `Integer.MAX_VALUE`.

### 日本語
今回の実装では、スライディングウィンドウにおける結果更新の正確なタイミングを整理した。`while` ループの外で `minLen` を更新することは誤りである。なぜなら、ループを抜けた時点では `sum >= target` という条件がもはや満たされていないからだ。更新は条件が成立しているループ内で行わなければならない。また、有効な部分配列が存在しない場合に備え、`Integer.MAX_VALUE` かどうかを判定して `0` を返す戻り値の処理を徹底した。

## Complexity Analysis / 計算量分析
- **Time Complexity / 時間計算量**: $O(n)$
  - Each element is processed at most twice. / 各要素は最大2回しか処理されないため。
- **Space Complexity / 空間計算量**: $O(1)$
  - Only a few pointer and sum variables are used. / ポインタと合計用の変数のみを使用するため。

## Key Learnings / 学習ポイント
- **Logic Placement**: Code inside vs. outside a loop matters significantly for correctness. Always ask: "Is the condition still true here?" / ループの内外どちらに記述するかは正確性に大きく影響する。常に「ここで条件はまだ成立しているか？」と自問することが重要。
- **Return Value Guarding**: Handling "not found" cases is a requirement for professional coding interviews at Big Tech firms like Amazon. / 「見つからなかった場合」の処理を完遂することは、Amazon等のBig Tech面接において必須の要件である。