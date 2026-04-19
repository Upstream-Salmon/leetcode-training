 # 21. Merge Two Sorted Lists / 21. ソート済みリストの結合

## Date / 実行日
2026-04-14

## Discussion / 考察
### English
The key to this problem is using a "Dummy Node" to simplify the initialization of the merged list. Without a dummy node, we would need extra logic to determine which node becomes the head. The core logic involves comparing the current nodes of both lists and attaching the smaller one to our result list. A common mistake is using an incorrect loop condition; it must continue as long as both lists have nodes remaining (`list1 != null && list2 != null`). Once one list is exhausted, the remaining part of the other list is appended in $O(1)$ time since it is already sorted.

### 日本語
この問題のポイントは、「ダミーノード」を使用して結合リストの初期化を簡略化することにあります。ダミーノードがない場合、どちらのリストの先頭を結果のヘッドにするかを判定する余計なロジックが必要になります。中心となるロジックは、両方のリストの現在のノードを比較し、小さい方を結果リストに接続していくことです。よくある間違いとしてループ条件のミスがありますが、両方のリストにノードが残っている限り継続する必要があります（`list1 != null && list2 != null`）。片方のリストを使い切った後は、もう片方の残りの部分は既にソート済みであるため、$O(1)$ で末尾に連結するだけで済みます。

## Complexity Analysis / 計算量分析
- **Time Complexity / 時間計算量**: $O(n + m)$
  - We traverse each node of both lists at most once. / 両方のリストの全ノードを最大1回ずつ走査するため。
- **Space Complexity / 空間計算量**: $O(1)$
  - We only use a constant amount of extra space for the dummy node and pointers. / ダミーノードとポインタ用に一定の追加メモリしか使用しないため。

## Key Learnings / 習得した知識
- **The Dummy Node Pattern**: This is a powerful technique in Linked List problems to avoid null pointer exceptions and handle head assignment gracefully. / ダミーノードパターンは、NullPointer傾向を回避し、ヘッドの割り当てを優雅に行うための強力なテクニックである。
- **In-place Reordering**: Reusing existing nodes by changing their `next` references is memory efficient, which is a critical evaluation point in Big Tech interviews. / `next` の参照を書き換えて既存のノードを再利用することはメモリ効率が良く、Big Techの面接において重要な評価ポイントとなる。