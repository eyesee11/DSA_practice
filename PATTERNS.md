# 📖 STUDY GUIDE: Pattern Recognition in DSA

## 🎯 Core Pattern Categories

### 1. RECURSION PATTERNS

**When to use:** Problem naturally divides into similar smaller problems

#### Pattern: Basic Recursion

```
function solve(n):
    if base_case: return base_value
    return operation(solve(n-1), solve(n-2), ...)
```

**Examples:**

- Fibonacci, Factorial
- Tree Traversal
- Backtracking
- Divide & Conquer

**Modules:** 1, 3, 4, 6

---

### 2. TWO POINTER PATTERNS

**When to use:** Sorted array or need to find pair/triplet

#### Pattern: Opposite Ends

```
left = 0, right = n-1
while left < right:
    if condition: move appropriate pointer
```

**Examples:**

- Two Sum (sorted)
- Container with Most Water
- Remove Duplicates

**Modules:** 2

#### Pattern: Fast-Slow Pointer

```
slow = 0, fast = 0
while fast < n:
    if condition: slow++
    fast++
```

**Examples:**

- Remove Duplicates
- Partition Array
- Cycle Detection (Linked List)

---

### 3. SLIDING WINDOW PATTERNS

**When to use:** Contiguous subarray/substring problems

#### Pattern: Fixed Size Window

```
windowSum = sum(arr[0:k])
for i in k to n:
    windowSum = windowSum - arr[i-k] + arr[i]
    update result
```

**Examples:**

- Max Sum Subarray of Size K
- Average of Subarrays

**Modules:** 2

#### Pattern: Variable Size Window

```
left = 0
for right in 0 to n:
    add arr[right] to window
    while window invalid:
        remove arr[left]
        left++
    update result
```

**Examples:**

- Longest Substring Without Repeating
- Minimum Window Substring

---

### 4. BACKTRACKING PATTERNS

**When to use:** Need ALL solutions, constraint satisfaction

#### Template:

```
function backtrack(state):
    if is_solution(state):
        add to result
        return

    for choice in choices:
        make_choice(choice)
        backtrack(updated_state)
        unmake_choice(choice)  # BACKTRACK
```

**Examples:**

- Permutations, Combinations
- N-Queens, Sudoku
- Word Search
- Subsets

**Modules:** 3

**Key Insight:** Try → Explore → Undo

---

### 5. TREE PATTERNS

#### Pattern: DFS Traversal

```
function dfs(node):
    if node == null: return

    // Preorder:  process → left → right
    // Inorder:   left → process → right
    // Postorder: left → right → process
```

**Examples:**

- Tree Traversals
- Path Sum
- Validate BST

**Modules:** 4

#### Pattern: BFS (Level Order)

```
queue = [root]
while queue not empty:
    level_size = queue.size()
    for i in 0 to level_size:
        node = queue.dequeue()
        process(node)
        enqueue children
```

**Examples:**

- Level Order Traversal
- Binary Tree Right Side View
- Minimum Depth

---

### 6. HEAP PATTERNS

**When to use:** Need min/max repeatedly, top-K problems

#### Pattern: Top K Largest (Use MIN Heap)

```
minHeap = empty
for element in array:
    if heap.size < k:
        heap.insert(element)
    elif element > heap.peek():
        heap.extract_min()
        heap.insert(element)
```

**Key Insight:** Top-K largest uses MIN heap, Top-K smallest uses MAX heap

**Examples:**

- K Largest Elements
- Median in Stream (Two Heaps)
- Merge K Sorted Lists

**Modules:** 5

---

### 7. GREEDY PATTERNS

**When to use:** Local optimal → global optimal

#### Pattern: Activity Selection

```
sort by end_time
selected = [first_activity]
for activity in activities:
    if activity.start >= last_end:
        selected.append(activity)
        last_end = activity.end
```

**Examples:**

- Activity Selection
- Fractional Knapsack
- Huffman Coding

**Modules:** 6

**Key Question:** Does greedy choice property hold?

---

### 8. DYNAMIC PROGRAMMING PATTERNS

#### Pattern: 1D DP

```
dp[0] = base_case
for i in 1 to n:
    dp[i] = function(dp[i-1], dp[i-2], ...)
```

**Examples:**

- Fibonacci
- Climbing Stairs
- House Robber

#### Pattern: 2D DP

```
dp[i][j] = answer for subproblem (i, j)

for i in 0 to m:
    for j in 0 to n:
        if base_case:
            dp[i][j] = value
        else:
            dp[i][j] = function(dp[i-1][j], dp[i][j-1], ...)
```

**Examples:**

- 0/1 Knapsack
- Longest Common Subsequence
- Edit Distance

**Modules:** 6

#### DP vs Backtracking

- **Backtracking:** Need ALL solutions
- **DP:** Need ONE optimal solution
- **DP = Backtracking + Memoization**

---

### 9. GRAPH PATTERNS

#### Pattern: BFS (Shortest Path)

```
queue = [start]
distance[start] = 0
while queue:
    node = queue.dequeue()
    for neighbor in adjacency[node]:
        if not visited[neighbor]:
            distance[neighbor] = distance[node] + 1
            queue.enqueue(neighbor)
```

**Examples:**

- Shortest Path (unweighted)
- Level Order (Tree)
- Word Ladder

#### Pattern: DFS (Exploration)

```
function dfs(node):
    visited[node] = true
    for neighbor in adjacency[node]:
        if not visited[neighbor]:
            dfs(neighbor)
```

**Examples:**

- Connected Components
- Cycle Detection
- Path Finding

**Modules:** 8

#### Pattern: Dijkstra (Weighted Shortest Path)

```
distance[start] = 0
priority_queue = [(0, start)]

while priority_queue:
    dist, node = extract_min()
    for neighbor, weight in adjacency[node]:
        if dist + weight < distance[neighbor]:
            distance[neighbor] = dist + weight
            priority_queue.insert((distance[neighbor], neighbor))
```

---

### 10. HASHING PATTERNS

#### Pattern: Frequency Map

```
freq = {}
for element in array:
    freq[element] = freq.get(element, 0) + 1
```

**Examples:**

- Two Sum
- Group Anagrams
- Top K Frequent

#### Pattern: Prefix Sum with HashMap

```
prefix_sum = 0
map = {0: 1}
for element in array:
    prefix_sum += element
    if (prefix_sum - target) in map:
        count += map[prefix_sum - target]
    map[prefix_sum] = map.get(prefix_sum, 0) + 1
```

**Examples:**

- Subarray Sum Equals K
- Continuous Subarray Sum

**Modules:** 9

---

## 🔗 PATTERN CONNECTIONS

### Recursion Hierarchy

```
Recursion
├── Trees (recursive structure)
├── Backtracking (try + recurse + undo)
└── Dynamic Programming (recursion + memoization)
```

### Traversal Patterns

```
Linear: Two Pointers, Sliding Window
Tree: DFS (Preorder, Inorder, Postorder), BFS
Graph: DFS, BFS, Dijkstra
```

### Optimization Patterns

```
Brute Force → Greedy (local optimal)
Brute Force → DP (optimal substructure)
Recursion → DP (add memoization)
```

---

## 🎯 PROBLEM-TO-PATTERN MAPPING

| Problem Type       | Pattern                | Module |
| ------------------ | ---------------------- | ------ |
| Find pair with sum | Two Pointers / Hashing | 2, 9   |
| Subarray/substring | Sliding Window         | 2      |
| All permutations   | Backtracking           | 3      |
| Tree problems      | DFS/BFS                | 4      |
| Top K elements     | Heap                   | 5      |
| Optimization       | Greedy / DP            | 6      |
| Path finding       | Graph BFS/DFS          | 8      |
| Fast lookup        | Hashing                | 9      |

---

## 📝 RECOGNITION TIPS

**See "all possible"** → Backtracking
**See "optimal"** → DP or Greedy
**See "subarray/substring"** → Sliding Window
**See "sorted array"** → Two Pointers or Binary Search
**See "tree/graph"** → DFS/BFS
**See "top K"** → Heap
**See "frequency/count"** → Hashing
**See "shortest path"** → BFS (unweighted) or Dijkstra (weighted)

---

## 💡 STUDY STRATEGY

1. **Week 1-2:** Master basic patterns (Two Pointers, Sliding Window)
2. **Week 3-4:** Learn tree recursion and backtracking
3. **Week 5-6:** Understand DP by solving 10+ problems
4. **Week 7-8:** Practice graph algorithms
5. **Week 9-10:** Apply hashing to optimize solutions

**Daily Routine:**

- 1 new problem (30 min)
- 2 review problems (20 min)
- 1 pattern study (10 min)

---

## 🏆 MASTERY CHECKLIST

- [ ] Can explain time/space complexity for any solution
- [ ] Recognize pattern from problem description in 2 minutes
- [ ] Code solution from scratch in 15-20 minutes
- [ ] Optimize brute force to efficient solution
- [ ] Explain trade-offs between different approaches
- [ ] Connect current problem to similar problems solved before

---

**Remember:** Patterns are tools in your toolbox. The more you practice, the faster you'll recognize which tool to use! 🚀
