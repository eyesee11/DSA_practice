package module7;

import utils.TestHelper;
import java.util.*;

// Module 7: Dynamic Programming
//
// DP: solve overlapping subproblems once, store results
// Works when: optimal substructure + overlapping subproblems
// Slower than greedy but always correct
public class DynamicProgramming {
    
    // 0/1 Knapsack - either take whole item or skip it
    // Time: O(n × W), Space: O(n × W)
    public static int knapsack01(int[] weights, int[] values, int capacity) {
        int n = weights.length;
        int[][] dp = new int[n + 1][capacity + 1];
        
        for (int i = 1; i <= n; i++) {
            for (int w = 1; w <= capacity; w++) {
                if (weights[i-1] <= w) {
                    dp[i][w] = Math.max(
                        values[i-1] + dp[i-1][w - weights[i-1]], // Include
                        dp[i-1][w]  // Exclude
                    );
                } else {
                    dp[i][w] = dp[i-1][w];
                }
            }
        }
        
        return dp[n][capacity];
    }
    
    // Space optimized knapsack - O(W)
    public static int knapsack01Optimized(int[] weights, int[] values, int capacity) {
        int[] dp = new int[capacity + 1];
        
        for (int i = 0; i < weights.length; i++) {
            for (int w = capacity; w >= weights[i]; w--) {
                dp[w] = Math.max(dp[w], values[i] + dp[w - weights[i]]);
            }
        }
        
        return dp[capacity];
    }
    
    // LCS - longest common subsequence
    // If chars match: 1 + LCS(i-1, j-1), else: max of skipping one
    // Time: O(m × n), Space: O(m × n)
    public static int longestCommonSubsequence(String s1, String s2) {
        int m = s1.length(), n = s2.length();
        int[][] dp = new int[m + 1][n + 1];
        
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i-1) == s2.charAt(j-1)) {
                    dp[i][j] = 1 + dp[i-1][j-1];
                } else {
                    dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]);
                }
            }
        }
        
        return dp[m][n];
    }
    
    // Get actual LCS string by backtracking in DP table
    public static String getLCS(String s1, String s2) {
        int m = s1.length(), n = s2.length();
        int[][] dp = new int[m + 1][n + 1];
        
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i-1) == s2.charAt(j-1)) {
                    dp[i][j] = 1 + dp[i-1][j-1];
                } else {
                    dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]);
                }
            }
        }
        
        // Backtrack to find LCS
        StringBuilder lcs = new StringBuilder();
        int i = m, j = n;
        while (i > 0 && j > 0) {
            if (s1.charAt(i-1) == s2.charAt(j-1)) {
                lcs.insert(0, s1.charAt(i-1));
                i--; j--;
            } else if (dp[i-1][j] > dp[i][j-1]) {
                i--;
            } else {
                j--;
            }
        }
        
        return lcs.toString();
    }
    
    // Matrix chain - min scalar multiplications
    // Time: O(n³), Space: O(n²)
    public static int matrixChainOrder(int[] dims) {
        int n = dims.length - 1;
        int[][] dp = new int[n][n];
        
        // Length of chain
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i < n - len + 1; i++) {
                int j = i + len - 1;
                dp[i][j] = Integer.MAX_VALUE;
                
                for (int k = i; k < j; k++) {
                    int cost = dp[i][k] + dp[k+1][j] + 
                              dims[i] * dims[k+1] * dims[j+1];
                    dp[i][j] = Math.min(dp[i][j], cost);
                }
            }
        }
        
        return dp[0][n-1];
    }
    
    // Count ways to reach nth stair (1, 2, or 3 steps)
    // ways[n] = ways[n-1] + ways[n-2] + ways[n-3]
    // Time: O(n), Space: O(1)
    public static int countWays(int n) {
        if (n <= 1) return 1;
        
        int a = 1, b = 1, c = 2;
        
        for (int i = 3; i <= n; i++) {
            int temp = a + b + c;
            a = b;
            b = c;
            c = temp;
        }
        
        return c;
    }
    
    // Min coins to make amount
    // Time: O(n × amount), Space: O(amount)
    public static int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);
        dp[0] = 0;
        
        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (coin <= i) {
                    dp[i] = Math.min(dp[i], 1 + dp[i - coin]);
                }
            }
        }
        
        return dp[amount] > amount ? -1 : dp[amount];
    }
    
    // Edit distance - min operations to convert s1 to s2 (insert/delete/replace)
    // Time: O(m × n), Space: O(m × n)
    public static int editDistance(String s1, String s2) {
        int m = s1.length(), n = s2.length();
        int[][] dp = new int[m + 1][n + 1];
        
        for (int i = 0; i <= m; i++) dp[i][0] = i;
        for (int j = 0; j <= n; j++) dp[0][j] = j;
        
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i-1) == s2.charAt(j-1)) {
                    dp[i][j] = dp[i-1][j-1];
                } else {
                    dp[i][j] = 1 + Math.min(Math.min(
                        dp[i-1][j],    // Delete
                        dp[i][j-1]),   // Insert
                        dp[i-1][j-1]   // Replace
                    );
                }
            }
        }
        
        return dp[m][n];
    }
    
    // Longest increasing subsequence - O(n²)
    // dp[i] = longest LIS ending at i
    public static int lengthOfLIS(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];
        Arrays.fill(dp, 1);
        
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[j] < nums[i]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
        }
        
        int maxLen = 0;
        for (int len : dp) {
            maxLen = Math.max(maxLen, len);
        }
        return maxLen;
    }
    
    // Fibonacci - classic DP example
    // Time: O(n), Space: O(1)
    public static int fibonacci(int n) {
        if (n <= 1) return n;
        
        int a = 0, b = 1;
        for (int i = 2; i <= n; i++) {
            int temp = a + b;
            a = b;
            b = temp;
        }
        
        return b;
    }
    
    // Subset sum - can we make target sum from array?
    // Time: O(n × sum), Space: O(n × sum)
    public static boolean subsetSum(int[] nums, int target) {
        boolean[][] dp = new boolean[nums.length + 1][target + 1];
        
        // Base case: sum 0 always possible
        for (int i = 0; i <= nums.length; i++) {
            dp[i][0] = true;
        }
        
        for (int i = 1; i <= nums.length; i++) {
            for (int j = 1; j <= target; j++) {
                if (nums[i-1] <= j) {
                    dp[i][j] = dp[i-1][j] || dp[i-1][j - nums[i-1]];
                } else {
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        
        return dp[nums.length][target];
    }
    
    // Test cases
    public static void main(String[] args) {
        TestHelper.printHeader("MODULE 7: DYNAMIC PROGRAMMING");
        
        testKnapsack();
        testLCS();
        testOtherProblems();
        
        TestHelper.printSummary();
    }
    
    private static void testKnapsack() {
        TestHelper.printSubheader("Knapsack Problems");
        
        int[] weights = {10, 20, 30};
        int[] values = {60, 100, 120};
        TestHelper.test("0/1 Knapsack", 220, knapsack01(weights, values, 50));
        TestHelper.test("0/1 Knapsack (optimized)", 220, 
                       knapsack01Optimized(weights, values, 50));
    }
    
    private static void testLCS() {
        TestHelper.printSubheader("Longest Common Subsequence");
        
        TestHelper.test("LCS length", 4, 
                       longestCommonSubsequence("ABCDGH", "AEDFHR"));
        TestHelper.test("LCS string", "ADH", getLCS("ABCDGH", "AEDFHR"));
    }
    
    private static void testOtherProblems() {
        TestHelper.printSubheader("Other DP Problems");
        
        TestHelper.test("Matrix Chain", 18, 
                       matrixChainOrder(new int[]{1, 2, 3, 4}));
        TestHelper.test("Count Ways (n=4)", 7, countWays(4));
        TestHelper.test("Coin Change", 3, 
                       coinChange(new int[]{1, 2, 5}, 11));
        TestHelper.test("Edit Distance", 3, 
                       editDistance("sunday", "saturday"));
        TestHelper.test("LIS", 4, 
                       lengthOfLIS(new int[]{10, 9, 2, 5, 3, 7, 101, 18}));
        TestHelper.test("Fibonacci(10)", 55, fibonacci(10));
        TestHelper.test("Subset Sum", true, 
                       subsetSum(new int[]{3, 34, 4, 12, 5, 2}, 9));
    }
}

// Quick reference:
// DP: optimal substructure + overlapping subproblems (always correct but slower)
// DP pattern: define state, write recurrence, set base case, compute in right order
// Optimize: rolling array (2D→1D), memoization vs tabulation
// Examples: knapsack, LCS, edit distance, shortest paths with negative weights
