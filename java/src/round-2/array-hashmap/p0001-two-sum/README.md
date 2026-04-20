## 1. Two Sum / 2つの合計

**Date**: 2026-04-20

### Discussion: English / 日本語

**English:** In the first round of learning, a two-pass approach or brute force might have been used. In this second round, I implemented a more optimized **one-pass HashMap approach**. The key challenge was to avoid using the same element twice. By checking for the `complement` (target - current) **before** inserting the current element into the Map, I ensured that the current index cannot be matched with itself. I also optimized memory performance by specifying the initial capacity of the HashMap based on the input array length.

**日本語:** 1週目の学習では2パス解法や全探索を用いましたが、2週目の今回はより最適化された**1パスHashMap解法**を実装しました。最大のポイントは「同じ要素を2回使わない」という制約のクリアです。現在の要素をMapに登録する**前**に、相方（target - current）がすでにMapに存在するかをチェックすることで、自分自身とのマッチングを構造的に防いでいます。また、配列の長さをHashMapの初期容量として指定し、内部リサイズによるオーバーヘッドを削減する実戦的な最適化を施しました。

### Complexity Analysis: English / 日本語

* **Time Complexity / 時間計算量**: $O(n)$
    * Single pass through the array with $O(1)$ average time complexity for Map operations. / 配列を1回走査し、各Map操作は平均 $O(1)$。
* **Space Complexity / 空間計算量**: $O(n)$
    * In the worst case, the HashMap stores up to $n$ elements. / 最悪の場合、HashMapに最大 $n$ 個の要素を保存。

### Key Learnings: English / 日本語

* **Guard Clauses**: Implementing checks for `null` or insufficient length (`nums.length < 2`) at the beginning ensures code robustness. / 冒頭での `null` や長さ不足のチェック（ガード句）により、予期せぬ例外を防ぐ堅牢性を担保。
* **One-Pass Logic**: Processing and searching simultaneously reduces constant factor overhead and is highly regarded in Big Tech interviews. / 「記録」と「探索」を同時に行う1パスロジックは、定数倍の処理時間を削減でき、Big Techの面接でも高く評価される手法。
* **HashMap Optimization**: Providing initial capacity is a professional best practice in Java to prevent unnecessary rehashing. / HashMapの初期容量を指定することは、不要な再ハッシュ（メモリ再割り当て）を防ぐ、Javaエンジニアとしての重要なベストプラクティス。