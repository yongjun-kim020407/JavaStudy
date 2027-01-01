# 03. Algorithms

코딩 테스트와 문제 해결에 필요한 알고리즘을 정리합니다.

## 학습 범위
- 정렬과 이진 탐색
- 재귀와 백트래킹
- DFS와 BFS
- 다익스트라, 플로이드-워셜
- 최소 신장 트리: 크루스칼과 프림
- 동적 계획법과 그리디

## 문제 기록 형식
1. 문제 요약 및 입력 조건
2. 핵심 아이디어
3. 구현
4. 시간·공간 복잡도
5. 테스트 케이스와 예외 상황
6. 다른 접근법과 비교

기존 Binary Search 등 알고리즘 코드는 검토 후 이 영역으로 편입합니다.

## Merge Sort and Inversion Counting

[`MergeSortInversionCount.java`](sort/MergeSortInversionCount.java) implements stable merge sort and counts *strict inversions*: pairs `(i, j)` where `i < j` and `values[i] > values[j]`.

During merge, when the next right-half value is smaller than the current left-half value, it is also smaller than every remaining value in the left half. Therefore, add `mid - i` to the inversion count in one step. Equality is merged from the left first, so duplicate values are not incorrectly counted as inversions.

- Time complexity: `O(n log n)`
- Auxiliary space: `O(n)`
- The input array is sorted in place; the inversion count is a `long`.

Run the built-in test cases with JDK 17 or later:

```bash
cd 03-algorithms/sort
javac MergeSortInversionCount.java
java MergeSortInversionCount
```

The examples cover mixed values, reverse order, duplicates, negative values, empty and single-element arrays, already-sorted input, and null rejection.


## Topological Sort with Kahn's Algorithm

[`TopologicalSortKahn.java`](graph/TopologicalSortKahn.java) orders the vertices of a directed acyclic graph (DAG) so that every edge `u -> v` places `u` before `v`.

The implementation:
- Builds an adjacency list and computes each vertex's indegree.
- Starts with all zero-indegree vertices in a min-priority queue.
- Repeatedly removes a ready vertex, appends it to the result, and decreases the indegree of its outgoing neighbors.
- Detects a directed cycle when fewer than `V` vertices can be processed.

The priority queue makes the result deterministic when several vertices are available. Parallel edges are supported because each edge contributes one indegree increment and one decrement.

- Time complexity: `O((V + E) log V)` with the priority queue.
- Space complexity: `O(V + E)`.

Run the built-in checks with JDK 17 or later:

```bash
cd 03-algorithms/graph
javac TopologicalSortKahn.java
java TopologicalSortKahn
```

The checks cover a DAG with multiple valid choices, disconnected vertices, an empty graph, parallel edges, cycles, self-loops, and invalid input.
