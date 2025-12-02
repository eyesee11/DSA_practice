package module3;

import utils.ComplexityAnalyzer;
import utils.TestHelper;
import java.util.*;

// Module 3: Backtracking (Lectures 19-24)
// Try something, check if it works, undo if it doesn't
//
// Core idea: Choose → Explore → Unchoose
// Usually O(2^n) or O(n!) time, O(n) space for recursion
//
// Use when:
// - Need ALL solutions
// - Constraint satisfaction (Sudoku, N-Queens)
// - Can't use greedy

public class Backtracking {
    
    // Generate all permutations of an array
    // Swap-based approach
    // Time: O(n! × n), Space: O(n)
    public static List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        permuteHelper(nums, 0, result);
        return result;
    }
    
    private static void permuteHelper(int[] nums, int start, List<List<Integer>> result) {
        // base case - got full permutation
        if (start == nums.length) {
            List<Integer> perm = new ArrayList<>();
            for (int num : nums) perm.add(num);
            result.add(perm);
            return;
        }
        
        // try each element in this position
        for (int i = start; i < nums.length; i++) {
            swap(nums, start, i);           // choose
            permuteHelper(nums, start + 1, result);  // explore
            swap(nums, start, i);           // undo
        }
    }
    
    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    
    // Generate combinations - choose k from n
    // Example: n=4, k=2 → [[1,2], [1,3], [1,4], [2,3], [2,4], [3,4]]
    // Time: O(C(n,k) × k), Space: O(k)
    public static List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> result = new ArrayList<>();
        combineHelper(1, n, k, new ArrayList<>(), result);
        return result;
    }
    
    private static void combineHelper(int start, int n, int k, 
                                      List<Integer> current, List<List<Integer>> result) {
        // base case - got k numbers
        if (current.size() == k) {
            result.add(new ArrayList<>(current));
            return;
        }
        
        // pruning - can't reach k from here
        if (n - start + 1 < k - current.size()) return;
        
        // try including each number
        for (int i = start; i <= n; i++) {
            current.add(i);                    // choose
            combineHelper(i + 1, n, k, current, result); // explore
            current.remove(current.size() - 1); // undo
        }
    }
    
    // Check if any subset sums to target
    // Try including/excluding each element
    // Time: O(2^n), Space: O(n)
    // Note: Can optimize with DP
    public static boolean subsetSum(int[] arr, int target) {
        return subsetSumHelper(arr, 0, target);
    }
    
    private static boolean subsetSumHelper(int[] arr, int index, int target) {
        // base cases
        if (target == 0) return true;  // found it
        if (index == arr.length) return false; // ran out
        
        // try including this element
        if (subsetSumHelper(arr, index + 1, target - arr[index])) {
            return true;
        }
        
        // try excluding it
        return subsetSumHelper(arr, index + 1, target);
    }
    
    // Find all subsets that sum to target
    public static List<List<Integer>> findAllSubsetsWithSum(int[] arr, int target) {
        List<List<Integer>> result = new ArrayList<>();
        findSubsetsHelper(arr, 0, target, new ArrayList<>(), result);
        return result;
    }
    
    private static void findSubsetsHelper(int[] arr, int index, int target,
                                         List<Integer> current, List<List<Integer>> result) {
        if (target == 0) {
            result.add(new ArrayList<>(current));
            return;
        }
        if (index == arr.length || target < 0) return;
        
        // Include current element
        current.add(arr[index]);
        findSubsetsHelper(arr, index + 1, target - arr[index], current, result);
        current.remove(current.size() - 1);
        
        // Exclude current element
        findSubsetsHelper(arr, index + 1, target, current, result);
    }
    
    // Can we split array into two equal-sum subsets?
    // Total must be even, then find subset with sum/2
    // Time: O(2^n) backtracking, O(n×sum) with DP
    public static boolean canPartition(int[] arr) {
        int totalSum = 0;
        for (int num : arr) totalSum += num;
        
        // odd sum can't split evenly
        if (totalSum % 2 != 0) return false;
        
        return subsetSum(arr, totalSum / 2);
    }
    
    // Find if word exists in 2D grid (moving up/down/left/right)
    // DFS with backtracking - mark visited, try all directions, unmark
    // Time: O(m×n×4^L) where L is word length
    // Space: O(L)
    public static boolean wordSearch(char[][] board, String word) {
        int rows = board.length;
        int cols = board[0].length;
        
        // Try starting from each cell
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (wordSearchDFS(board, word, 0, i, j)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    private static boolean wordSearchDFS(char[][] board, String word, 
                                        int index, int row, int col) {
        // base cases
        if (index == word.length()) return true; // found it
        if (row < 0 || row >= board.length || col < 0 || col >= board[0].length) {
            return false; // out of bounds
        }
        if (board[row][col] != word.charAt(index)) return false; // wrong char
        
        // mark as visited
        char temp = board[row][col];
        board[row][col] = '#';
        
        // try all 4 directions
        boolean found = wordSearchDFS(board, word, index + 1, row + 1, col) ||
                       wordSearchDFS(board, word, index + 1, row - 1, col) ||
                       wordSearchDFS(board, word, index + 1, row, col + 1) ||
                       wordSearchDFS(board, word, index + 1, row, col - 1);
        
        // undo - restore cell
        board[row][col] = temp;
        
        return found;
    }
    
    // Place N queens on N×N board so none attack each other
    // Try placing queen in each row, check if safe
    // Time: O(N!) - heavily pruned
    // Space: O(N)
    public static List<List<String>> solveNQueens(int n) {
        List<List<String>> solutions = new ArrayList<>();
        char[][] board = new char[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }
        nQueensHelper(board, 0, solutions);
        return solutions;
    }
    
    private static void nQueensHelper(char[][] board, int row, 
                                     List<List<String>> solutions) {
        if (row == board.length) {
            solutions.add(constructBoard(board));
            return;
        }
        
        // try queen in each column of this row
        for (int col = 0; col < board.length; col++) {
            if (isQueenSafe(board, row, col)) {
                board[row][col] = 'Q';  // place
                nQueensHelper(board, row + 1, solutions); // try next row
                board[row][col] = '.';  // undo
            }
        }
    }
    
    private static boolean isQueenSafe(char[][] board, int row, int col) {
        // Check column
        for (int i = 0; i < row; i++) {
            if (board[i][col] == 'Q') return false;
        }
        
        // Check upper-left diagonal
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 'Q') return false;
        }
        
        // Check upper-right diagonal
        for (int i = row - 1, j = col + 1; i >= 0 && j < board.length; i--, j++) {
            if (board[i][j] == 'Q') return false;
        }
        
        return true;
    }
    
    private static List<String> constructBoard(char[][] board) {
        List<String> result = new ArrayList<>();
        for (char[] row : board) {
            result.add(new String(row));
        }
        return result;
    }
    
    // Solve 9×9 Sudoku - fill grid following rules
    // Try digits 1-9 in empty cells, check if valid
    // Time: O(9^(n×n)) worst case, heavily pruned in practice
    // Space: O(n×n)
    public static boolean solveSudoku(char[][] board) {
        return sudokuHelper(board);
    }
    
    private static boolean sudokuHelper(char[][] board) {
        // find an empty cell
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                if (board[row][col] == '.') {
                    // try each digit 1-9
                    for (char digit = '1'; digit <= '9'; digit++) {
                        if (isValidSudoku(board, row, col, digit)) {
                            board[row][col] = digit; // try it
                            
                            if (sudokuHelper(board)) {
                                return true; // solved!
                            }
                            
                            board[row][col] = '.'; // didn't work, undo
                        }
                    }
                    return false; // no digit works here
                }
            }
        }
        return true; // all cells filled
    }
    
    private static boolean isValidSudoku(char[][] board, int row, int col, char digit) {
        // Check row
        for (int j = 0; j < 9; j++) {
            if (board[row][j] == digit) return false;
        }
        
        // Check column
        for (int i = 0; i < 9; i++) {
            if (board[i][col] == digit) return false;
        }
        
        // Check 3×3 box
        int boxRow = (row / 3) * 3;
        int boxCol = (col / 3) * 3;
        for (int i = boxRow; i < boxRow + 3; i++) {
            for (int j = boxCol; j < boxCol + 3; j++) {
                if (board[i][j] == digit) return false;
            }
        }
        
        return true;
    }
    
    // Find paths from (0,0) to (n-1,n-1) in maze
    // 1=path, 0=wall. Can move Down/Left/Right/Up
    // Time: O(2^(n²)), Space: O(n²)
    public static List<String> ratInMaze(int[][] maze) {
        List<String> paths = new ArrayList<>();
        int n = maze.length;
        boolean[][] visited = new boolean[n][n];
        
        if (maze[0][0] == 1) {
            mazeHelper(maze, 0, 0, "", visited, paths);
        }
        
        return paths;
    }
    
    private static void mazeHelper(int[][] maze, int row, int col, String path,
                                   boolean[][] visited, List<String> paths) {
        int n = maze.length;
        
        // base case - reached end
        if (row == n - 1 && col == n - 1) {
            paths.add(path);
            return;
        }
        
        // Mark visited
        visited[row][col] = true;
        
        // try all 4 directions (D,L,R,U for lexicographic order)
        // Down
        if (row + 1 < n && maze[row + 1][col] == 1 && !visited[row + 1][col]) {
            mazeHelper(maze, row + 1, col, path + "D", visited, paths);
        }
        // Left
        if (col - 1 >= 0 && maze[row][col - 1] == 1 && !visited[row][col - 1]) {
            mazeHelper(maze, row, col - 1, path + "L", visited, paths);
        }
        // Right
        if (col + 1 < n && maze[row][col + 1] == 1 && !visited[row][col + 1]) {
            mazeHelper(maze, row, col + 1, path + "R", visited, paths);
        }
        // Up
        if (row - 1 >= 0 && maze[row - 1][col] == 1 && !visited[row - 1][col]) {
            mazeHelper(maze, row - 1, col, path + "U", visited, paths);
        }
        
        // Backtrack
        visited[row][col] = false;
    }
    
    // Generate all n-bit binary strings
    // Time: O(2^n × n), Space: O(n)
    public static List<String> generateBinaryStrings(int n) {
        List<String> result = new ArrayList<>();
        binaryStringsHelper(n, "", result);
        return result;
    }
    
    private static void binaryStringsHelper(int n, String current, List<String> result) {
        if (current.length() == n) {
            result.add(current);
            return;
        }
        
        // Add '0'
        binaryStringsHelper(n, current + "0", result);
        // Add '1'
        binaryStringsHelper(n, current + "1", result);
    }
    
    // Generate binary strings with no consecutive 1s
    // Constraint: no "11" substring
    public static List<String> generateBinaryNoConsecutiveOnes(int n) {
        List<String> result = new ArrayList<>();
        binaryNoConsecutiveHelper(n, "", result);
        return result;
    }
    
    private static void binaryNoConsecutiveHelper(int n, String current, List<String> result) {
        if (current.length() == n) {
            result.add(current);
            return;
        }
        
        // can always add '0'
        binaryNoConsecutiveHelper(n, current + "0", result);
        
        // add '1' only if last isn't '1'
        if (current.isEmpty() || current.charAt(current.length() - 1) != '1') {
            binaryNoConsecutiveHelper(n, current + "1", result);
        }
    }
    
    // Find path visiting each vertex exactly once
    // Time: O(N!) - try all permutations
    // Space: O(N)
    public static List<Integer> hamiltonianPath(int[][] graph, int start) {
        int n = graph.length;
        boolean[] visited = new boolean[n];
        List<Integer> path = new ArrayList<>();
        
        path.add(start);
        visited[start] = true;
        
        if (hamiltonianHelper(graph, start, visited, path, 1)) {
            return path;
        }
        
        return new ArrayList<>(); // No path found
    }
    
    private static boolean hamiltonianHelper(int[][] graph, int vertex, 
                                            boolean[] visited, List<Integer> path, int count) {
        // base case - visited everyone
        if (count == graph.length) {
            return true;
        }
        
        // try going to each unvisited neighbor
        for (int next = 0; next < graph.length; next++) {
            if (graph[vertex][next] == 1 && !visited[next]) {
                visited[next] = true;
                path.add(next);
                
                if (hamiltonianHelper(graph, next, visited, path, count + 1)) {
                    return true;
                }
                
                // Backtrack
                visited[next] = false;
                path.remove(path.size() - 1);
            }
        }
        
        return false;
    }
    
    // Test cases
    public static void main(String[] args) {
        TestHelper.printHeader("MODULE 3: BACKTRACKING");
        
        testPermutationsAndCombinations();
        testSubsetProblems();
        testGridProblems();
        testConstraintSatisfaction();
        testPathProblems();
        
        TestHelper.printSummary();
    }
    
    private static void testPermutationsAndCombinations() {
        TestHelper.printSubheader("Permutations and Combinations");
        
        int[] arr = {1, 2, 3};
        List<List<Integer>> perms = permute(arr);
        TestHelper.test("Permutations count (3!)", 6, perms.size());
        System.out.println("   Permutations: " + perms);
        
        List<List<Integer>> combs = combine(4, 2);
        TestHelper.test("Combinations C(4,2)", 6, combs.size());
        System.out.println("   Combinations: " + combs);
    }
    
    private static void testSubsetProblems() {
        TestHelper.printSubheader("Subset Sum and Partition");
        
        int[] arr = {3, 34, 4, 12, 5, 2};
        TestHelper.test("Subset Sum (target=9)", true, subsetSum(arr, 9));
        TestHelper.test("Subset Sum (target=30)", false, subsetSum(arr, 30));
        
        List<List<Integer>> subsets = findAllSubsetsWithSum(new int[]{2, 3, 5, 8}, 10);
        TestHelper.test("All subsets with sum 10", 2, subsets.size());
        System.out.println("   Subsets: " + subsets);
        
        TestHelper.test("Can Partition [1,5,11,5]", true, 
                       canPartition(new int[]{1, 5, 11, 5}));
    }
    
    private static void testGridProblems() {
        TestHelper.printSubheader("Grid Problems - Word Search & Rat in Maze");
        
        char[][] board = {
            {'A', 'B', 'C', 'E'},
            {'S', 'F', 'C', 'S'},
            {'A', 'D', 'E', 'E'}
        };
        TestHelper.test("Word Search: ABCCED", true, wordSearch(board, "ABCCED"));
        TestHelper.test("Word Search: SEE", true, wordSearch(board, "SEE"));
        TestHelper.test("Word Search: ABCB", false, wordSearch(board, "ABCB"));
        
        int[][] maze = {
            {1, 0, 0, 0},
            {1, 1, 0, 1},
            {0, 1, 0, 0},
            {1, 1, 1, 1}
        };
        List<String> paths = ratInMaze(maze);
        TestHelper.test("Rat in Maze - paths found", 1, paths.size());
        System.out.println("   Path: " + paths);
    }
    
    private static void testConstraintSatisfaction() {
        TestHelper.printSubheader("Constraint Satisfaction - N-Queens & Sudoku");
        
        List<List<String>> queens4 = solveNQueens(4);
        TestHelper.test("N-Queens (n=4) solutions", 2, queens4.size());
        System.out.println("\n   4-Queens Solution:");
        for (String row : queens4.get(0)) {
            System.out.println("   " + row);
        }
        
        char[][] sudoku = {
            {'5','3','.','.','7','.','.','.','.'},
            {'6','.','.','1','9','5','.','.','.'},
            {'.','9','8','.','.','.','.','6','.'},
            {'8','.','.','.','6','.','.','.','3'},
            {'4','.','.','8','.','3','.','.','1'},
            {'7','.','.','.','2','.','.','.','6'},
            {'.','6','.','.','.','.','2','8','.'},
            {'.','.','.','4','1','9','.','.','5'},
            {'.','.','.','.','8','.','.','7','9'}
        };
        
        boolean solved = solveSudoku(sudoku);
        TestHelper.test("Sudoku Solver", true, solved);
    }
    
    private static void testPathProblems() {
        TestHelper.printSubheader("Path Problems");
        
        List<String> binary3 = generateBinaryStrings(3);
        TestHelper.test("3-bit binary strings", 8, binary3.size());
        System.out.println("   Strings: " + binary3);
        
        List<String> binaryNoConsec = generateBinaryNoConsecutiveOnes(3);
        TestHelper.test("3-bit no consecutive 1s", 5, binaryNoConsec.size());
        System.out.println("   Strings: " + binaryNoConsec);
        
        int[][] graph = {
            {0, 1, 0, 1, 0},
            {1, 0, 1, 1, 1},
            {0, 1, 0, 0, 1},
            {1, 1, 0, 0, 1},
            {0, 1, 1, 1, 0}
        };
        List<Integer> hamPath = hamiltonianPath(graph, 0);
        TestHelper.test("Hamiltonian Path exists", true, !hamPath.isEmpty());
        System.out.println("   Path: " + hamPath);
    }
}

/*
 * BACKTRACKING PATTERN SUMMARY:
 * =============================
 * 
 * TEMPLATE:
 * ---------
 * void backtrack(parameters) {
 *     if (base_case) {
 *         // Add solution
 *         return;
 *     }
 *     
 *     for (choice in choices) {
 *         // Make choice
 *         make_choice(choice);
 *         
 *         // Explore
 *         backtrack(updated_parameters);
 *         
 *         // Unmake choice (backtrack)
 *         undo_choice(choice);
 *     }
 * }
 * 
 * OPTIMIZATION TECHNIQUES:
 * -----------------------
 * 1. Pruning: Skip branches that can't lead to solution
 * 2. Early termination: Stop when solution found (if only one needed)
 * 3. Ordering: Try most constrained choices first
 * 4. Memoization: Cache results (becomes DP)
 * 
 * WHEN TO USE:
 * -----------
 * ✓ Need ALL solutions
 * ✓ Constraint satisfaction (Sudoku, N-Queens)
 * ✓ Combinatorial enumeration (permutations, subsets)
 * ✓ Path finding with constraints
 * ✗ Large input (exponential time)
 * ✗ Single optimal solution (use DP or Greedy)
 * 
 * CONNECTION TO OTHER MODULES:
 * ---------------------------
 * → Dynamic Programming (Module 7): Add memoization to backtracking
 * → Graphs (Module 8): DFS is specialized backtracking
 * → Trees (Module 5): Tree traversal uses same recursive pattern
 * 
 * NEXT MODULE:
 * ===========
 * Module 4: Trees - Hierarchical data structures with recursive nature
 */
