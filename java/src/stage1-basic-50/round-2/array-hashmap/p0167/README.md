## 167. Two Sum II - Input Array Is Sorted / 両端からの挟み撃ち

**Date**: 2026-04-21

### Discussion: English / 日本語

**English:** Since the input array is already sorted, we can optimize the search by using **Two Pointers** starting from both ends. By comparing the `sum` of the two pointers with the `target`, we can decide whether to move the left pointer (to increase the sum) or the right pointer (to decrease the sum). This achieves $O(n)$ time and $O(1)$ space, which is superior to the $O(n)$ space required by a HashMap.

**日本語:** 入力配列がソート済みであるという特性を活かし、両端から中央に向かう **2ポインタ** 手法を採用しました。左右の合計値とターゲットを比較し、合計が小さければ左端を右へ、大きければ右端を左へ動かすことで、目的のペアを探索します。HashMapを使う手法に比べ、時間計算量は同じ $O(n)$ ですが、空間計算量を $O(1)$ に抑えられる点が最大のメリットです。

### Complexity Analysis: English / 日本語

* **Time Complexity / 時間計算量**: $O(n)$
    * We traverse the array at most once. / 配列を最大で1回走査するのみ。
* **Space Complexity / 空間計算量**: $O(1)$
    * No extra data structures are used. / 追加のデータ構造を使用しないため。

### Key Learnings: English / 日本語

* **Utilizing Sorted Property**: "Sorted" is a huge hint to consider Two Pointers or Binary Search. / 「ソート済み」は2ポインタや二分探索を検討すべき強力なサイン。
* **1-indexed Adjustment**: Always pay attention to whether the problem expects 0-indexed or 1-indexed results. / 問題が0始まりか1始まりのインデックスを求めているか、常に注意を払う。