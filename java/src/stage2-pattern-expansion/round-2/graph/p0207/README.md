## README: 207. Course Schedule (履修登録)

### Date: 2026/06/04

### Discussion (解説)

#### Strategy (探索戦略)
- **EN**: The core of this challenge is to determine whether a valid sequencing exists to complete all $N$ university courses under a set of rigid, one-way directional prerequisites (`[course, preCourse]`). In graph theory, this structure maps directly to a **Directed Graph**. The question of whether it is possible to finish all courses is mathematically equivalent to verifying if the graph is a **DAG (Directed Acyclic Graph)**—meaning it contains absolutely no **deadlocks or cycles**. If a cycle exists (e.g., $A \rightarrow B \rightarrow C \rightarrow A$), a deadlock occurs because no course in the loop can ever satisfy its prerequisites, rendering the schedule impossible.
- **JA**: この問題の核心は、一方向の依存関係（`[course, preCourse]`）を持つ $N$ 個の授業を、矛盾なくすべて履修完了できるか判定することです。グラフ理論において、この構造はまさに**「有向グラフ」**そのものです。すべての授業を履修できるかという問いは、数学的にはグラフが **DAG（有向非巡回グラフ）** であるか、つまり内部に**「デッドロック（閉路/サイクル）」が1つも存在しないか**を判定することと同義です。もしサイクル（例：$A \rightarrow B \rightarrow C \rightarrow A$）があると、お互いが相手の完了を待ち合う三すくみ（デッドロック）状態になり、誰も履修できなくなります。

#### Implementation Details (Kahn's Algorithm - BFS Approach / 実装の詳細)
- **EN**: To solve this with optimal efficiency, **Kahn's Algorithm (In-degree induction)** via a Queue-based BFS framework is utilized:
  1. **Graph Construction via Adjacency List**: Initializes an array of empty lists to guard against Java's collection boundaries (`IndexOutOfBoundsException`), and populates the `inDegree` array counting how many prerequisites each course directly depends on.
  2. **Multi-Source Ingestion Layer**: Seeds the `ArrayDeque` buffer with all baseline courses that have an `inDegree == 0` (courses with zero remaining prerequisites that are immediately unlockable).
  3. **The Wavefront Deduction**: Progressively polls an available course (`curr`) from the queue, increments a validated course counter (`count++`), and chops away the edge by decrementing their dependency count (`inDegree[next]--`). The exact millisecond `inDegree[next]` drops to `0`, that node is dynamically funneled into the processing queue (`queue.offer(next)`).
- **JA**: 最も効率よくこれを解くため、QueueベースのBFSフレームワークである**「カーンのアルゴリズム（入次数誘導法）」**を採用します：
  1. **隣接リストによるグラフ構築**: Javaのコレクション境界エラー（`IndexOutOfBoundsException`）を防ぐため、最初にあらかじめ全授業分の空リストを生成しておき、その後 `prev -> next` の矢印と、各授業の前提条件の数である「入次数（`inDegree`）」を同時に集計します。
  2. **マルチソース初期化層**: `inDegree == 0`（＝前提授業が何もなく、今すぐ受けられる授業）をすべて探し、探索の起点として `ArrayDeque` に一斉に投入します。
  3. **波紋による依存関係の削減**: キューから授業（`curr`）を取り出すたびに履修完了カウンターをインクリメント（`count++`）し、その授業の先にある応用授業（`next`）の前提条件を1つずつ切り落とします（`inDegree[next]--`）。切り落とした結果、`inDegree` がちょうど `0` になった瞬間、その応用授業をキューに流し込みます（`queue.offer(next)`）。

#### Why Cycles are Exposed (閉路が炙り出される理由)
- **EN**: Nodes trapped inside a directional cycle point back to each other in a perpetual loop of dependency. Even if all external, legitimate paths leading into the cycle are chopped away, the nodes inside the loop will eternally hold onto a residual `inDegree >= 1`. Consequently, they are barred from ever entering the Queue's processing gate. The BFS frontier freezes early, and the final check (`count == numCourses`) instantly fails (`false`), elegantly detecting the cycle without redundant state backtracking.
- **JA**: 閉路（サイクル）に巻き込まれているノードは、お互いに矢印を向け合っているため、外側からのまともな矢印をどれだけ切り落としていっても、内部の `inDegree` は**永遠に `1` 以上のまま残り続ける呪い**にかかります。その結果、彼らは絶対にキューの入場ゲート（`inDegree == 0`）を叩くことができず、BFSの波紋はサイクルの手前でピタッとフリーズします。最後に「無事に履修できた数」と「全授業の数」を比較（`count == numCourses`）するだけで、無駄な全探索をすることなく、エレガントに閉路の存在を断定（`false`）できます。

### Complexity Analysis (計算量分析)

- **Time Complexity (時間計算量)**: $\mathcal{O}(V + E)$
  - **EN**: Where $V$ is the number of vertices (`numCourses`) and $E$ is the number of edges (`prerequisites`). The algorithm sweeps each node and chops each directional arrow exactly once across the initialization and BFS pipeline. This represents the absolute theoretical speed ceiling (Optimal).
  - **JA**: $V$ は頂点数（`numCourses`）、$E$ は辺の数（`prerequisites` の長さ）を表します。初期化とBFSの過程において、すべてのノードを最大1回訪問し、すべての矢印を最大1回しか切り落とさないため、グラフ走査における理論上の限界値（最適解）を達成しています。
- **Space Complexity (空間計算量)**: $\mathcal{O}(V + E)$
  - **EN**: Memory consumption scales linearly. The adjacency list stores $V$ buckets containing a combined total of $E$ targets, bounded by $\mathcal{O}(V + E)$. The tracking array and the BFS queue scale strictly to a maximum bounds of $\mathcal{O}(V)$.
  - **JA**: メモリ消費は線形に収まります。隣接リストが $V$ 個のバケットの中に合計 $E$ 個の行き先を保持するため $\mathcal{O}(V + E)$ となり、入次数配列やキューのサイズは最大でも $\mathcal{O}(V)$ に綺麗に収まります。

### Key Learnings & Architectural Rules (重要な学びと鉄則)

1. **The Golden Rule for Traversal State (Un-directed vs. Directed / 訪問状態管理の鉄則)**:
   - **Un-directed Graph (e.g., Grid, Islands / 無向グラフ)** $\rightarrow$ **Use `boolean[] visited`**. Acts as a strict "no-entry cone" to prevent a search from bouncing backward and forward infinitely.
   - **Directed Graph Cycle Detection (e.g., Prerequisites / 有向グラフの閉路検出)** $\rightarrow$ **Requires 3-Color State Management** (`0: Unvisited`, `1: Visiting`, `2: Visited`) if implemented via DFS. This tells the algorithm whether a node collision is a harmless merge path from a finished route (`2`), or a fatal loop collision against the current call stack (`1`).
   - **JA**: 
     - **無向グラフ（グリッド、島探索など）** $\rightarrow$ 単純な `boolean[]` でOK。1歩進んで1歩戻るような逆流を防ぐための「進入禁止の足跡」として使います。
     - **有向グラフの閉路検出（DFSの場合）** $\rightarrow$ **3つの状態管理**（0:未訪問、1:訪問中、2:訪問完了）が必須。これによって、たまたま別のルートから合流しただけの安全なマス（状態2）なのか、今まさに掘り進めている最中のルートに後ろから激突したサイクル（状態1）なのかを厳密に区別します。

2. **Kahn's BFS Advantage Over DFS (カーン法を選ぶべき理由)**:
   - **EN**: While both share identical $\mathcal{O}(V + E)$ bounds, Kahn's BFS operates purely via iterative loops on the heap. This completely avoids the critical risk of **StackOverflowError** triggered by deep, linear recursion chains inherent to DFS solutions on edge-heavy production servers.
   - **JA**: DFS版も同じ $\mathcal{O}(V + E)$ ですが、あえてカーン法（BFS）を選ぶ最大の理由は「実務の安全性」です。DFSは再帰関数（コールスタック）を使うため、依存関係が一列に長ーーーく繋がった最悪の入力が来た場合、サーバー上で **StackOverflowError** を起こしてシステムをクラッシュさせるリスクがあります。ヒープ上の反復ループとキューで完結するカーン法の方が、圧倒的に堅牢なシニア設計と言えます。