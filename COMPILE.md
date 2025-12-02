# Advanced Data Structures and Algorithms - Compilation Guide

## 📁 Project Structure

```
DSA/
├── src/
│   ├── utils/
│   │   ├── ComplexityAnalyzer.java
│   │   └── TestHelper.java
│   ├── module1/
│   │   └── TimeSpaceComplexity.java
│   ├── module2/
│   │   └── ProblemSolvingTechniques.java
│   ├── module3/
│   │   └── Backtracking.java
│   ├── module4/
│   │   └── Trees.java
│   ├── module5/
│   │   └── Heaps.java
│   ├── module6/
│   │   └── GreedyAndDP.java
│   ├── module8/
│   │   └── Graphs.java
│   └── module9/
│       └── Hashing.java
├── bin/ (compiled classes)
└── README.md
```

## 🔨 Compilation Instructions

### Windows (PowerShell)

```powershell
# Create bin directory
New-Item -ItemType Directory -Force -Path bin

# Compile all modules
javac -d bin -sourcepath src src/utils/*.java src/module1/*.java src/module2/*.java src/module3/*.java src/module4/*.java src/module5/*.java src/module6/*.java src/module8/*.java src/module9/*.java
```

### Linux/Mac (Bash)

```bash
# Create bin directory
mkdir -p bin

# Compile all modules
javac -d bin -sourcepath src src/utils/*.java src/module*/*.java
```

## ▶️ Running Individual Modules

### Module 1: Time & Space Complexity

```powershell
java -cp bin module1.TimeSpaceComplexity
```

### Module 2: Problem Solving Techniques

```powershell
java -cp bin module2.ProblemSolvingTechniques
```

### Module 3: Backtracking

```powershell
java -cp bin module3.Backtracking
```

### Module 4: Trees (BST & AVL)

```powershell
java -cp bin module4.Trees
```

### Module 5: Heaps & Priority Queues

```powershell
java -cp bin module5.Heaps
```

### Module 6: Greedy & Dynamic Programming

```powershell
java -cp bin module6.GreedyAndDP
```

### Module 8: Graphs

```powershell
java -cp bin module8.Graphs
```

### Module 9: Hashing

```powershell
java -cp bin module9.Hashing
```

## 🚀 Run All Modules

```powershell
# Windows PowerShell
Get-ChildItem bin/module*/*.class | ForEach-Object {
    $className = $_.FullName -replace '.*\\bin\\', '' -replace '\\', '.' -replace '.class$', ''
    if ($className -notmatch '\$') {
        Write-Host "`n========== Running $className ==========" -ForegroundColor Cyan
        java -cp bin $className
    }
}
```

## 📚 Learning Path

**Week 1-2:** Module 1 (Complexity) → Module 2 (Techniques)

- Master recursion, iteration, two pointers, sliding window

**Week 3-4:** Module 3 (Backtracking) → Module 4 (Trees)

- Practice permutations, combinations, tree traversals

**Week 5:** Module 5 (Heaps)

- Understand priority queues, heap sort

**Week 6-7:** Module 6 (Greedy & DP)

- Solve knapsack variations, LCS, matrix chain

**Week 8-9:** Module 8 (Graphs)

- Implement BFS, DFS, Dijkstra, MST algorithms

**Week 10:** Module 9 (Hashing)

- Practice hash table problems, LRU cache

## 🎯 Practice Strategy

1. **Understand the Pattern**: Each module introduces key patterns
2. **Code Without Looking**: Try implementing from scratch
3. **Test with Edge Cases**: Use the provided test cases
4. **Analyze Complexity**: Always think about time/space trade-offs
5. **Connect Concepts**: See how modules relate to each other

## 🔗 Pattern Connections

- **Recursion** → Trees, Backtracking, DP
- **Two Pointers** → Arrays, Sliding Window
- **BFS/DFS** → Trees, Graphs, Backtracking
- **Greedy Choice** → Activity Selection, MST
- **DP** → Optimization problems
- **Hashing** → Fast lookups in all modules

## 💡 Tips for Success

1. **Code Daily**: Even 1 hour makes a difference
2. **Explain Out Loud**: Teach concepts to solidify understanding
3. **Draw Pictures**: Visualize data structures
4. **Time Yourself**: Practice under time constraints
5. **Review Patterns**: Keep a pattern cheat sheet

## 📊 Complexity Quick Reference

| Operation | Array | Linked List | BST      | Heap     | Hash Table |
| --------- | ----- | ----------- | -------- | -------- | ---------- |
| Access    | O(1)  | O(n)        | O(log n) | -        | -          |
| Search    | O(n)  | O(n)        | O(log n) | -        | O(1) avg   |
| Insert    | O(n)  | O(1)        | O(log n) | O(log n) | O(1) avg   |
| Delete    | O(n)  | O(1)        | O(log n) | O(log n) | O(1) avg   |

## 🎓 Next Steps After This Course

1. **Practice Platforms**: LeetCode, HackerRank, CodeForces
2. **Advanced Topics**: Segment Trees, Trie, Suffix Arrays
3. **System Design**: Apply DSA to real-world problems
4. **Competitive Programming**: Participate in contests
5. **Interview Preparation**: Focus on common patterns

Good luck with your DSA journey! 🚀
