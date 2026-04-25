# 11. Container With Most Water / 最も多くの水を入れることができる容器

## Date / 実行日
2026-04-25

## Discussion / 考察

### English
The problem requires finding two lines that form a container holding the most water. A naive brute-force approach would compare all pairs, resulting in $O(n^2)$. To optimize, we employ the Two-Pointer technique. We start with the widest possible container (left and right ends). Since the area is limited by the shorter line, moving the pointer of the longer line inward cannot increase the area (width decreases, while height remains bottlenecked by the same shorter line). Thus, we must move the pointer of the shorter line to seek a potentially taller boundary.

### 日本語
この問題の本質は、最も多くの水を保持できる2本の線を見つけることにある。力任せの解法では全ペアを比較するため $O(n^2)$ となるが、2ポインタ法を用いることで $O(n)$ に最適化できる。まず、最大幅となる両端から開始する。面積は短い方の壁によって制限されるため、長い方の壁を内側に動かしても（幅が狭まる一方でボトルネックは変わらないため）面積が増えることはない。したがって、より高い壁を見つけるために、常に「短い方の壁」を指すポインタを内側へ進める必要がある。

## Complexity Analysis / 計算量分析
- **Time Complexity / 時間計算量**: $O(n)$
  - We only pass through the array once. / 配列を1回走査するだけで完了するため。
- **Space Complexity / 空間計算量**: $O(1)$
  - Constant space is used regardless of input size. / 入力サイズに関わらず、一定の変数空間のみを使用するため。

## Key Learnings / 学習ポイント
- **Greedy Strategy in Two Pointers**: Understanding why we discard certain possibilities (moving the shorter line) is the key to reducing time complexity. / なぜ特定の可能性（短い方の移動）を切り捨ててよいのかという貪欲法の考え方を理解することが、計算量削減の鍵となる。
- **Robustness with Guard Clauses**: Explicitly handling `null` or edge cases at the beginning of the function demonstrates professional coding standards required at Microsoft or Amazon. / 関数の冒頭で `null` やエッジケースを明示的に処理することは、MicrosoftやAmazonで求められるプロフェッショナルなコーディング基準を示す。