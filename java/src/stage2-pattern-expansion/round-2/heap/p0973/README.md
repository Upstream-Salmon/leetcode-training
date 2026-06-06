# README

## [703 / 1046 / 973] Heap (PriorityQueue) Core Patterns and Mechanics

### Date: 2026/06/07

### Discussion

#### Strategy (戦略)
- **English**: 
  When tracking the top-$k$ elements in a dynamic data stream or large datasets, sorting the entire collection repeatedly costs $O(n \log n)$ time complexity. By leveraging a **Min-Heap** or **Max-Heap** implemented via Java's `PriorityQueue`, we can constrain the data structure's size to exactly $k$ or $k + 1$. This optimizes the time complexity of each dynamic insertion down to $O(\log k)$, providing a highly scalable, real-time solution preferred in enterprise system designs.
- **日本語**:
  動的なデータストリームや大規模データから上位 $k$ 個の要素を追跡する際、全体のソートを繰り返すと $O(n \log n)$ の計算量が必要となる。Javaの `PriorityQueue` を用いた **Min-Heap（最小ヒープ）** または **Max-Heap（最大ヒープ）** を構築し、データ構造のサイズを $k$ または $k + 1$ に制限することで、動的な要素追加の計算量を $O(\log k)$ に抑える。これはエンタープライズなシステムデザインで最も評価される最適化戦略である。

#### Implementation Details (実装の深掘りとJava特有の仕様)
- **English**: 
  1. **Constructor Overloading & Memory Allocation**: Instantiating a `PriorityQueue` without a size parameter defaults to an initial capacity of 11, causing implicit $O(n)$ array re-allocations and data copies as elements grow. To achieve memory efficiency, we explicitly utilize the overloaded constructor `PriorityQueue(int initialCapacity, Comparator<? super E> comparator)` to configure both custom orderings and zero-resize overhead.
  2. **Comparator Architecture**: For simple reverse-order primitives, `Collections.reverseOrder()` is highly expressive and clean. For complex multidimensional arrays (e.g., coordinate distances), lambda expressions combined with `Integer.compare(b, a)` must be used to enforce descending order. Avoid `return b - a` to eliminate the risk of arithmetic integer overflow.
- **日本語**:
  1. **コンストラクタのオーバーロードとメモリ管理**: `PriorityQueue` はデフォルト初期容量が11であり、要素増加に伴い内部配列の拡張（リサイズ）と $O(n)$ のメモリコピーが自動発生する。これを防ぐため、第1引数に初期容量、第2引数にコンパレータを渡す `PriorityQueue(int initialCapacity, Comparator<? super E> comparator)` を明示的に使用し、リサイズ負荷をゼロにする。
  2. **コンパレータ設計**: 単純な基本型の降順には `Collections.reverseOrder()` が可読性・最適化の観点でベスト。多次元配列やオブジェクトの複雑な比較（座標の距離計算など）では、ラムダ式を外部変数へ切り出すかヘルパーメソッド化する。その際、`b - a` のような引き算は整数オーバーフローを招くため、必ず `Integer.compare(b, a)` を用いて堅牢性を担保する。

---

### Complexity Analysis

- **Time Complexity**:
  - **Bounded Heap Operations**: $O(n \log k)$
    Iterating through $n$ elements while maintaining a heap of size $k$ costs $O(\log k)$ per insertion/deletion, leading to $O(n \log k)$, which asymptotically outperforms raw sorting ($O(n \log n)$) when $k \ll n$.
  - **Standard Heapification**: $O(n \log n)$
    Pushing all $n$ elements without capping the size takes $O(n \log n)$. (Passing a collection directly into the constructor triggers internal *Heapify*, reducing bulk construction to $O(n)$, though limited to natural ordering).
- **Space Complexity**: $O(k)$ or $O(n)$
  - Restricting the heap size to $k$ yields optimal $O(k)$ auxiliary space. Storing all raw array elements consumes $O(n)$ space.

---

### Key Learnings

#### 1. Quick-Reference Matrix for PriorityQueue Initialization (初期化パターン早見表)

| Goal (目的) | Code Snippet (実装スタイル) | Best Use Case (最適な用途) |
| :--- | :--- | :--- |
| **Natural Ascending**<br>(自然な昇順 / Min-Heap) | `new PriorityQueue<>(capacity)` | Tracking the overall maximum elements, or finding the $k$-th smallest value. |
| **Simple Descending**<br>(単純な降順 / Max-Heap) | `new PriorityQueue<>(capacity, Collections.reverseOrder())` | Tracking the overall minimum elements, or finding the $k$-th largest value with high readability. |
| **Complex Lambda**<br>(独自の複雑なソート) | `Comparator<int[]> maxHeap = (a, b) -> Integer.compare(dist(b), dist(a));`<br>`new PriorityQueue<>(capacity, maxHeap);` | Multi-dimensional arrays (`int[][]`), object field comparisons, or custom ranking metrics. |

#### 2. The Trap of PriorityQueue Iteration (イテレータの罠)
- **English**: Passing a `PriorityQueue` directly into a collection constructor (e.g., `new ArrayList<>(pq)`) or using a `for-each` loop **does not** guarantee sorted order. The internal iterator traverses the underlying binary heap array sequentially, ignoring priority rules. To extract elements in strict priority order, one must systematically consume the queue using a `while (!pq.isEmpty()) { pq.poll(); }` loop.
- **日本語**: `new ArrayList<>(pq)` や `for-each` ループを使って `PriorityQueue` から一括で要素を取り出す場合、**中身のソート順序は一切保証されない**（Heapの内部配列の生の並び順で取得されるため）。優先度順に厳密に取り出すには、必ず `while` ループを回して `pq.poll()` で1要素ずつ消費しながら回収する必要がある。

#### 3. Defensive Programming against Integer Overflow (防御的プログラミング)
- **English**: In professional coding interviews (MS / Amazon), evaluating object differences via subtraction (`b - a`) is flagged as a critical vulnerability. If `b` is a large positive integer and `a` is a large negative integer, the result overflows the 32-bit signed integer boundary, reversing the intended sort order. `Integer.compare(b, a)` internally performs safe conditional evaluations, entirely avoiding arithmetic overflow.
- **日本語**: 面接官（MS/Amazon）は、コンパレータ内の値の引き算（`b - a`）を致命的な脆弱性とみなす。`b` が巨大な正の数、`a` が巨大な負の数だった場合に32ビット符号付き整数の限界を超えてオーバーフローし、ソート順が反転するバグを誘発するためである。`Integer.compare(b, a)` は内部で安全な大小比較を行うため、このリスクを完全に排除できる。