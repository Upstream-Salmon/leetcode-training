# 150. Evaluate Reverse Polish Notation / 150. 逆ポーランド記法の実装

## Date / 実行日
2026-04-15

## Discussion / 考察
### English
This problem implements the Reverse Polish Notation (RPN) using a Stack. The key is to recognize that when an operator appears, it applies to the most recently seen numbers—a perfect use case for LIFO. I optimized the process by storing numbers as `Integer` in the stack to avoid repeated parsing. A crucial technical detail is handling the order of operands: the first popped value is the right-hand operand (`b`), and the second is the left-hand (`a`). For the implementation, I used the modern Java **Switch Expression** (introduced in Java 12), which returns a value directly and prevents "fall-through" bugs without needing `break` statements.

### 日本語
スタックを用いた逆ポーランド記法（RPN）の実装です。「演算子が現れたとき、直近の数値に対して操作を行う」という性質上、LIFO（後入れ先出し）構造が最適です。効率化のため、スタックには最初から `Integer` 型で数値を格納し、演算時に都度パースする手間を省きました。技術的な重要ポイントは、`pop()` する際の順序です。最初に取り出した値が右辺（`b`）、次が左辺（`a`）になるよう制御し、引き算や割り算での誤りを防いでいます。また、Java 12以降の**Switch式**を採用し、値を直接変数に代入する記述にすることで、`break` 忘れによるバグを構造的に排除し、簡潔なコードを実現しました。

## Complexity Analysis / 計算量分析
- **Time Complexity / 時間計算量**: $O(n)$
  - We traverse the input tokens once. Each push/pop operation is $O(1)$. / トークンを1回走査し、各スタック操作は定数時間で完了するため。
- **Space Complexity / 空間計算量**: $O(n)$
  - In the worst case, we store all numbers in the stack before encountering any operator. / 演算子が現れる前にすべての数値がスタックに積まれる可能性があるため。

## Key Learnings / 習得した知識
- **Modern Switch Expressions**: Learned how to use `switch` as an expression that returns a value using the arrow (`->`) syntax. / 値を直接返す `switch` 式（アロー演算子 `->`）の使い方と、セミコロンでの終端ルールの習得。
- **Operand Order for Non-commutative Ops**: Reinforced the logic that `first pop = right operand`, `second pop = left operand`. / 交換法則が成り立たない計算（`-`, `/`）における、スタックからの取り出し順序の重要性を再認識。
- **String vs. Integer Handling**: Understood the necessity of `Integer.parseInt()` to avoid string concatenation (`+`) and type-safety within Generics (`Deque<Integer>`). / 文字列結合を避け算術演算を行うための `parseInt` の必要性と、ジェネリクスにおけるラッパークラスの役割を理解。

## Code Snippet / 実装のポイント
```java
// Switch式による戻り値の直接代入
int res = switch (token) {
    case "+" -> a + b;
    case "-" -> a - b;
    case "*" -> a * b;
    case "/" -> a / b;
    default -> 0;
};