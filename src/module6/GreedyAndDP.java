package module6;

import utils.TestHelper;
import java.util.*;

// Module 6 & 7: Greedy Algorithms & Dynamic Programming
//
// Greedy: make locally optimal choice at each step
// DP: solve overlapping subproblems once
//
// When to use:
// - Greedy: optimal substructure + greedy choice property
// - DP: optimal substructure + overlapping subproblems
public class GreedyAndDP {
    
    // Greedy: Fractional Knapsack
    
    // Can take fractions, so greedy works - take by value/weight ratio
    // Time: O(n log n), Space: O(1)
    public static double fractionalKnapsack(int capacity, Item[] items) {
        Arrays.sort(items, (a, b) -> 
            Double.compare((double)b.value/b.weight, (double)a.value/a.weight)
        );
        
        double totalValue = 0.0;
        
        for (Item item : items) {
            if (capacity >= item.weight) {
                capacity -= item.weight;
                totalValue += item.value;
            } else {
                totalValue += item.value * ((double)capacity / item.weight);
                break;
            }
        }
        
        return totalValue;
    }
    
    // Greedy: Job Scheduling with Deadlines
    
    // Sort by profit, schedule if slot available
    // Time: O(n²), Space: O(n)
    public static int jobScheduling(Job[] jobs) {
        Arrays.sort(jobs, (a, b) -> b.profit - a.profit);
        
        int maxDeadline = 0;
        for (Job job : jobs) {
            maxDeadline = Math.max(maxDeadline, job.deadline);
        }
        
        char[] schedule = new char[maxDeadline];
        Arrays.fill(schedule, '-');
        
        int totalProfit = 0;
        
        for (Job job : jobs) {
            for (int slot = job.deadline - 1; slot >= 0; slot--) {
                if (schedule[slot] == '-') {
                    schedule[slot] = job.id;
                    totalProfit += job.profit;
                    break;
                }
            }
        }
        
        return totalProfit;
    }
    
    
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
    
    // ═══════════════════════════════════════════════════════════════════════════
    // DP: MATRIX CHAIN MULTIPLICATION
    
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
    
    // ═══════════════════════════════════════════════════════════════════════════
    // GREEDY: INTERVAL SCHEDULING
    // ═══════════════════════════════════════════════════════════════════════════
    
    static class Interval {
        int start, end;
        Interval(int s, int e) { start = s; end = e; }
    }
    
    /**
     * Maximum non-overlapping intervals
     * Greedy: Sort by end time, pick earliest ending
     * Time: O(n log n), Space: O(1)
     */
    public static int intervalScheduling(Interval[] intervals) {
        Arrays.sort(intervals, (a, b) -> a.end - b.end);
        
        int count = 1;
        int lastEnd = intervals[0].end;
        
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i].start >= lastEnd) {
                count++;
                lastEnd = intervals[i].end;
            }
        }
        
        return count;
    }
    
    // ═══════════════════════════════════════════════════════════════════════════
    // TEST CASES
    // ═══════════════════════════════════════════════════════════════════════════
    
    public static void main(String[] args) {
        TestHelper.printHeader("MODULE 6-7: GREEDY & DYNAMIC PROGRAMMING");
        
        testGreedy();
        testDP();
        
        TestHelper.printSummary();
    }
    
    private static void testGreedy() {
        TestHelper.printSubheader("Greedy Algorithms");
        
        // Fractional Knapsack
        Item[] items = {
            new Item(60, 10), new Item(100, 20), new Item(120, 30)
        };
        TestHelper.test("Fractional Knapsack (cap=50)", 240.0, 
                       fractionalKnapsack(50, items));
        
        // Job Scheduling
        Job[] jobs = {
            new Job('a', 2, 100), new Job('b', 1, 19),
            new Job('c', 2, 27), new Job('d', 1, 25),
            new Job('e', 3, 15)
        };
        TestHelper.test("Job Scheduling", 142, jobScheduling(jobs));
        
        // Interval Scheduling
        Interval[] intervals = {
            new Interval(1, 3), new Interval(2, 4),
            new Interval(3, 5), new Interval(0, 6),
            new Interval(5, 7), new Interval(8, 9)
        };
        TestHelper.test("Interval Scheduling", 4, intervalScheduling(intervals));
    }
    
    private static void testDP() {
        TestHelper.printSubheader("Dynamic Programming");
        
        // 0/1 Knapsack
        int[] weights = {10, 20, 30};
        int[] values = {60, 100, 120};
        TestHelper.test("0/1 Knapsack", 220, knapsack01(weights, values, 50));
        TestHelper.test("0/1 Knapsack (optimized)", 220, 
                       knapsack01Optimized(weights, values, 50));
        
        // LCS
        TestHelper.test("LCS length", 4, 
                       longestCommonSubsequence("ABCDGH", "AEDFHR"));
        TestHelper.test("LCS string", "ADH", getLCS("ABCDGH", "AEDFHR"));
        
        // Matrix Chain
        TestHelper.test("Matrix Chain", 18, 
                       matrixChainOrder(new int[]{1, 2, 3, 4}));
        
        // Count Ways
        TestHelper.test("Count Ways (n=4)", 7, countWays(4));
        
        // Coin Change
        TestHelper.test("Coin Change", 3, 
                       coinChange(new int[]{1, 2, 5}, 11));
        
        // Edit Distance
        TestHelper.test("Edit Distance", 3, 
                       editDistance("sunday", "saturday"));
        
        // LIS
        TestHelper.test("LIS", 4, 
                       lengthOfLIS(new int[]{10, 9, 2, 5, 3, 7, 101, 18}));
    }
}

// Quick reference:
// Greedy: locally optimal → globally optimal (fast but needs proof)
// DP: optimal substructure + overlapping subproblems (always correct but slower)
// DP pattern: define state, write recurrence, set base case, compute in right order
// Optimize: rolling array (2D→1D), memoization vs tabulation
