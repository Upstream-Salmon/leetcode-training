# 22. Generate Parentheses / 22. カッコの生成

## Date / 実行日
2026-04-15

## Discussion / 考察
### English
This problem introduces the **Backtracking** algorithm, a specialized form of recursion. The core idea is to explore a decision tree by making a choice, moving deeper, and then "undoing" that choice (backtracking) to explore other paths. To generate only valid parentheses, we apply two constraints: add '(' if its count is less than `n`, and add ')' only if its count is less than the number of opening parentheses. Using a `StringBuilder` as a stack to track the current path and performing a `pop`-like operation (`deleteCharAt`) after each recursive call is the standard template for this pattern.

### 日本語
再帰の応用形である**バックトラッキング（後戻り法）**の典型問題です。
「条件を満たすなら進む（再帰）」→「戻ってきたら、自分が追加した要素を削除する（pop）」という一連の流れ（セルフfor文のような構造）がセットになります。
有効なカッコを生成するための制約は以下の2点です：
1. 開きカッコ `(` が `n` 個未満なら追加可能。
2. 閉じカッコ `)` の数が現在の開きカッコの数より少なければ追加可能（ペアが成立するため）。
このルールで探索を行い、探索終了時に `StringBuilder` の末尾を削除して状態をリセットすることで、全てのパターンを効率よく網羅します。

## Complexity Analysis / 計算量分析
- **Time/Space Complexity**: $O(\frac{4^n}{\sqrt{n}})$
  - The number of valid combinations follows the **Catalan number** $C_n$. The search space is bounded by this exponential growth. / 生成される組み合わせの数はカタラン数 $C_n$ に従い、指数関数的に増加します。

## Key Learnings / 習得した知識
- **Backtracking Template**: Learned the "Push -> Recurse -> Pop" pattern. Understanding that "cleaning up" your state is essential for exploring other branches. / 「進む -> 再帰 -> 戻る（掃除）」というバックトラッキングの基本テンプレートの習得。
- **Variable State in Recursion**: Recognized that passing `openN + 1` as an argument does not change the variable's value in the current frame, whereas `StringBuilder` (object) requires manual restoration via `deleteCharAt`. / 引数での計算（値渡し）は自動で戻るが、`StringBuilder` のようなオブジェクトは手動で復元が必要であるという違いを理解。
- **Conceptual Stack**: Realized that even if we use `StringBuilder`, the underlying logic is a **Stack** representing the current path in a decision tree. / 物理的なデータ構造に関わらず、再帰探索は本質的にスタック（コールスタック）を利用していることを理解。

## Code Snippet / 実装のポイント
```java
// バックトラッキングの基本構造（テンプレート）
if (openN < n) {
    stack.append("("); // 1. 選択 (Push)
    backtrack(openN + 1, closedN, n, stack, res); // 2. 探索 (再帰)
    stack.deleteCharAt(stack.length() - 1); // 3. 復元 (Pop)
}

if (closedN < openN) {
    stack.append(")"); // 1. 選択 (Push)
    backtrack(openN, closedN + 1, n, stack, res); // 2. 探索 (再帰)
    stack.deleteCharAt(stack.length() - 1); // 3. 復元 (Pop)
}