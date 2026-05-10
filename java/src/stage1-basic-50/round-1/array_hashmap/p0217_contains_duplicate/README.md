# 217. Contains Duplicate (重複する要素)

## 課題概要
整数配列 `nums` が与えられたとき、配列内に同じ値が少なくとも2回出現する場合は `true` を返し、すべての要素が異なる場合は `false` を返します。

---

## 実装アプローチの比較

この問題に対して、計算量と特性の異なる3つのアプローチを実装しました。

| 解法 | 時間計算量 | 空間計算量 | 特徴 |
| :--- | :--- | :--- | :--- |
| **Brute Force** | $O(n^2)$ | $O(1)$ | 二重ループによる全探索。低速。 |
| **Sorting** | $O(n \log n)$ | $O(1)$ | 配列を並び替えて隣接比較。メモリ節約型。 |
| **HashSet** | **$O(n)$** | $O(n)$ | **最速のアプローチ。** 実務での標準。 |

---

## 各手法の解説

### 1. Brute Force (二重ループ)
全ての要素の組み合わせをしらみつぶしに比較します。
- **メリット:** 追加のデータ構造（メモリ）を一切使用しない。
- **デメリット:** 要素数 $n$ に対して計算量が指数関数的に増えるため、大規模データには不向き。

### 2. Sorting (ソート)
配列を昇順にソートし、同じ値が隣り合う性質を利用して判定します。
- **メリット:** `HashSet` を作成するメモリを節約できる。
- **デメリット:** `Arrays.sort()` によって元の配列の順序が書き換わる（破壊的変更）。また、ソート自体のコストがかかる。

### 3. HashSet (ハッシュセット)
Javaの `Set` インターフェースが持つ「重複を許さない」という特性を利用します。
- **メリット:** 配列を1回スキャンするだけで判定が完了するため、非常に高速。
- **テクニック:** `set.add(num)` の戻り値（既に存在すれば `false`）を直接 `if` 文の条件に使うことで、無駄な存在チェックを省いています。

---

## まとめ・考察
`Two Sum` では **HashMap** を使用して「値とインデックス」のペアを管理しましたが、今回の問題では「値が存在するかどうか」のみが焦点であるため、メモリ効率の観点から **HashSet** を選択するのがベストプラクティスです。

実務においては、処理速度を優先して **HashSet** を第一選択とし、メモリ制約が極めて厳しい環境（組み込み等）でのみ **Sorting** を検討するという使い分けが適切です。

---

## 実行環境
- **言語:** Java 17
- **ライブラリ:** Java Standard Library (java.util)

---
## V2: Optimized HashSet Approach (Update: 2026-04-05)

### Discussion / 解法の変遷
**English / 英語**
In this second iteration, I optimized the duplicate check by directly using the return value of `HashSet.add()`. This approach is more efficient than calling `contains()` followed by `add()`, as it performs the hash calculation and existence check in a single atomic operation.

**Japanese / 日本語**
2周目の挑戦では、`HashSet.add()` の戻り値を直接利用することで重複チェックを最適化した。`contains()` で確認してから `add()` するよりも、ハッシュ計算と存在確認を1回のアトミックな操作で完結できるため、より効率的である。

### Complexity Analysis / 計算量分析
- **Time Complexity**: $O(n)$
- **Space Complexity**: $O(n)$

### Key Learnings / 学んだポイント
- **Utilizing Method Return Values**: `add()` が `false` を返すという仕様を利用し、コードの簡潔さと実行効率を両立させた。
- **Early Exit Strategy**: 重複を発見した瞬間に処理を打ち切ることで、平均的な実行時間を短縮した。