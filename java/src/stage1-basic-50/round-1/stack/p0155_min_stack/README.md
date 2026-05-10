# 155. Min Stack / 155. 最小値保持スタック

## Date / 実行日
2026-04-14

## Discussion / 考察
### English
The core requirement of this problem is to perform `getMin()` in $O(1)$ time. Since a standard Stack (LIFO) discards its previous state upon a `pop()`, we must maintain a "history" of minimum values. My implementation uses a dual-stack approach with an optimization: the `minStack` only pushes a new value if it is less than or equal to the current minimum. This significantly reduces memory usage when pushed values are increasing. In Java, I used `ArrayDeque` instead of the legacy `Stack` class for better performance and ensured thread-safety by not using synchronized methods unnecessarily.

### 日本語
この問題の核心は、`getMin()` を $O(1)$ で実行することです。標準的なスタック（LIFO）は `pop()` によって以前の状態を破棄してしまうため、最小値の「履歴」を保持する必要があります。今回の実装では、2つのスタック（メインと補助）を使用し、さらに「新しい値が現在の最小値以下である場合のみ `minStack` に追加する」という最適化を行いました。これにより、値が増加し続けるような入力に対してメモリ消費を大幅に抑制できます。Javaの実装においては、古い `Stack` クラスではなく、より高速な `ArrayDeque` を採用し、パフォーマンスを最大化しました。

## Complexity Analysis / 計算量分析
- **Time Complexity / 時間計算量**: $O(1)$
  - All operations (`push`, `pop`, `top`, `getMin`) are executed in constant time. / すべての操作が定数時間で実行されます。
- **Space Complexity / 空間計算量**: $O(n)$
  - In the worst case (monotonically decreasing values), the `minStack` grows linearly with the main stack. / 最悪の場合（値が減少し続ける場合）、`minStack` はメインスタックに比例してメモリを消費します。

## Key Learnings / 習得した知識
- **Space Optimization logic**: Storing the minimum value only when it *changes* or is *duplicated* (using `<=`) to save memory. / 最小値が「変化」または「重複」した時（`<=`）のみ保存することでメモリを節約。
- **Java Constructor Rules**: A constructor must have the exact same name as the class and does not have a return type. / コンストラクタはクラス名と完全に一致し、戻り値の型を持たないJavaの基本ルールを再確認。
- **Object Equality**: Using `.equals()` for `Integer` objects to avoid the "Integer Cache" trap (values over 127). / 127を超える数値でも正しく比較できるよう、`Integer` オブジェクトの比較には `.equals()` を使用。