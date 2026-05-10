# 141. Linked List Cycle / 141. 連結リストのサイクル検出

## Date / 実行日
2026-04-14

## Discussion / 考察
### English
The primary challenge in detecting a cycle in a linked list is avoiding an infinite loop. While using a `HashSet` to store visited nodes is a valid $O(n)$ space approach, the most efficient method is "Floyd's Cycle-Finding Algorithm" (Two Pointers). By having a "fast" pointer moving two steps and a "slow" pointer moving one step, the relative speed difference of 1 ensures they will eventually overlap if a cycle exists. It is mathematically impossible for the fast pointer to "jump over" the slow pointer because the distance between them decreases by exactly one each step.

### 日本語
連結リストのサイクル検出における最大の課題は、無限ループをいかに回避するかです。訪問済みのノードを `HashSet` に保存する $O(n)$ 空間の解法も有効ですが、最も効率的な手法は「フロイドの循環検出法（2ポインタ法）」です。「速い」ポインタ（ウサギ）が2歩進み、「遅い」ポインタ（カメ）が1歩進むことで、相対速度の差が1となり、サイクルが存在すれば必ずどこかで重なります。ステップごとに距離がちょうど1ずつ縮まるため、数学的にウサギがカメを「飛び越す」ことはあり得ません。

## Complexity Analysis / 計算量分析
- **Time Complexity / 時間計算量**: $O(n)$
  - If no cycle exists, the fast pointer reaches the end in $n/2$ steps. If a cycle exists, the pointers meet within a linear number of operations proportional to the list length. / サイクルがない場合は $n/2$ ステップで終了し、ある場合もリストの長さに比例する線形時間内で出会うため。
- **Space Complexity / 空間計算量**: $O(1)$
  - Only two pointers are used regardless of the input size. / 入力サイズに関わらず、2つのポインタ変数のみを使用するため。

## Key Learnings / 習得した知識
- **Relative Speed Logic**: Understanding why the pointers meet (relative speed of 1) is a common deep-dive question in Big Tech interviews. / ポインタが出会う理由（相対速度1）を理解していることは、Big Techの面接における深掘り質問への対策となる。
- **Null Safety in Fast Pointers**: Always checking `fast != null` and `fast.next != null` is crucial to prevent `NullPointerException` when moving multiple steps. / 複数ステップ移動する際、`NullPointerException` を防ぐために `fast != null` と `fast.next != null` を常にチェックする癖をつける。