package module2;

import utils.ComplexityAnalyzer;
import utils.TestHelper;
import java.util.*;

// Module 2: Problem Solving Techniques (Lectures 9-18)
// Core techniques: two pointers, sliding window, divide & conquer, greedy
// These patterns show up everywhere - learn them well

public class ProblemSolvingTechniques {
    
    // Two Pointer Technique - use two indices to scan arrays efficiently
    
    // Two Sum on sorted array - brute force way
    // Check every pair - O(n²) time, O(1) space
    public static int[] twoSumBruteForce(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{-1, -1};
    }
    
    // Two Sum - optimized with two pointers
    // Start from both ends, move pointers based on sum
    // Only works on SORTED arrays
    // Time: O(n), Space: O(1)
    // Shows up in: 3Sum, 4Sum, Container with most water
    public static int[] twoSumTwoPointer(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        
        while (left < right) {
            int sum = arr[left] + arr[right];
            if (sum == target) {
                return new int[]{left, right};
            } else if (sum < target) {
                left++;  // need bigger sum
            } else {
                right--; // need smaller sum
            }
        }
        return new int[]{-1, -1};
    }
    
    // Remove duplicates from sorted array in-place
    // Fast-slow pointer: slow marks unique position, fast scans
    // Time: O(n), Space: O(1)
    public static int removeDuplicates(int[] arr) {
        if (arr.length == 0) return 0;
        
        int slow = 0; // where to put next unique
        
        for (int fast = 1; fast < arr.length; fast++) {
            if (arr[fast] != arr[slow]) {
                slow++;
                arr[slow] = arr[fast];
            }
        }
        
        return slow + 1; // count of unique
    }
    
    // Find two lines forming max water container
    // Start wide, move shorter height (only way to maybe improve)
    // Time: O(n), Space: O(1)
    public static int maxWaterContainer(int[] height) {
        int left = 0, right = height.length - 1;
        int maxArea = 0;
        
        while (left < right) {
            int width = right - left;
            int h = Math.min(height[left], height[right]);
            maxArea = Math.max(maxArea, width * h);
            
            // move shorter height
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        
        return maxArea;
    }
    
    // Max sum subarray of size k - brute force
    // Calculate sum for each window separately
    // Time: O(n*k), Space: O(1)
    public static int maxSumSubarrayBruteForce(int[] arr, int k) {
        int maxSum = Integer.MIN_VALUE;
        
        for (int i = 0; i <= arr.length - k; i++) {
            int sum = 0;
            for (int j = i; j < i + k; j++) {
                sum += arr[j];
            }
            maxSum = Math.max(maxSum, sum);
        }
        
        return maxSum;
    }
    
    // Max sum subarray - sliding window version
    // Calc first window, then slide by removing left & adding right
    // Reuse previous calc instead of starting over
    // Time: O(n), Space: O(1)
    public static int maxSumSubarraySlidingWindow(int[] arr, int k) {
        if (arr.length < k) return -1;
        
        // calc first window sum
        int windowSum = 0;
        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }
        
        int maxSum = windowSum;
        
        // slide the window
        for (int i = k; i < arr.length; i++) {
            windowSum = windowSum - arr[i - k] + arr[i];
            maxSum = Math.max(maxSum, windowSum);
        }
        
        return maxSum;
    }
    
    // Longest substring without repeats
    // Variable window with HashMap - expand right, shrink left if dup
    // Time: O(n), Space: O(min(n, m))
    public static int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> charIndex = new HashMap<>();
        int maxLength = 0;
        int left = 0;
        
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            
            // if we've seen this char in current window
            if (charIndex.containsKey(c) && charIndex.get(c) >= left) {
                left = charIndex.get(c) + 1; // skip past the dup
            }
            
            charIndex.put(c, right);
            maxLength = Math.max(maxLength, right - left + 1);
        }
        
        return maxLength;
    }
    
    // Find smallest substring containing all chars of t
    // Sliding window with frequency tracking
    // Time: O(n + m), Space: O(1)
    public static String minWindowSubstring(String s, String t) {
        if (s.length() < t.length()) return "";
        
        Map<Character, Integer> targetFreq = new HashMap<>();
        for (char c : t.toCharArray()) {
            targetFreq.put(c, targetFreq.getOrDefault(c, 0) + 1);
        }
        
        int required = targetFreq.size();
        int formed = 0;
        Map<Character, Integer> windowFreq = new HashMap<>();
        
        int left = 0, right = 0;
        int minLen = Integer.MAX_VALUE;
        int minLeft = 0;
        
        while (right < s.length()) {
            // Expand window
            char c = s.charAt(right);
            windowFreq.put(c, windowFreq.getOrDefault(c, 0) + 1);
            
            if (targetFreq.containsKey(c) && 
                windowFreq.get(c).intValue() == targetFreq.get(c).intValue()) {
                formed++;
            }
            
            // Contract window
            while (left <= right && formed == required) {
                // Update result
                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    minLeft = left;
                }
                
                char leftChar = s.charAt(left);
                windowFreq.put(leftChar, windowFreq.get(leftChar) - 1);
                if (targetFreq.containsKey(leftChar) && 
                    windowFreq.get(leftChar) < targetFreq.get(leftChar)) {
                    formed--;
                }
                left++;
            }
            
            right++;
        }
        
        return minLen == Integer.MAX_VALUE ? "" : s.substring(minLeft, minLeft + minLen);
    }
    
    // Merge Sort - split, sort recursively, merge back
    // Time: O(n log n), Space: O(n)
    public static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            
            // Divide
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            
            // Conquer (Merge)
            merge(arr, left, mid, right);
        }
    }
    
    private static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;
        
        int[] L = new int[n1];
        int[] R = new int[n2];
        
        System.arraycopy(arr, left, L, 0, n1);
        System.arraycopy(arr, mid + 1, R, 0, n2);
        
        int i = 0, j = 0, k = left;
        
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                arr[k++] = L[i++];
            } else {
                arr[k++] = R[j++];
            }
        }
        
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }
    
    // Quick Select - find kth smallest using partitioning
    // Average: O(n), Worst: O(n²)
    public static int quickSelect(int[] arr, int k) {
        return quickSelectHelper(arr, 0, arr.length - 1, k - 1);
    }
    
    private static int quickSelectHelper(int[] arr, int left, int right, int k) {
        if (left == right) return arr[left];
        
        int pivotIndex = partition(arr, left, right);
        
        if (k == pivotIndex) {
            return arr[k];
        } else if (k < pivotIndex) {
            return quickSelectHelper(arr, left, pivotIndex - 1, k);
        } else {
            return quickSelectHelper(arr, pivotIndex + 1, right, k);
        }
    }
    
    private static int partition(int[] arr, int left, int right) {
        int pivot = arr[right];
        int i = left;
        
        for (int j = left; j < right; j++) {
            if (arr[j] <= pivot) {
                swap(arr, i, j);
                i++;
            }
        }
        swap(arr, i, right);
        return i;
    }
    
    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    
    // Max subarray sum (Kadane's algorithm)
    // Track local vs global max
    // Time: O(n), Space: O(1)
    public static int maxSubarraySum(int[] arr) {
        int maxSoFar = arr[0];
        int maxEndingHere = arr[0];
        
        for (int i = 1; i < arr.length; i++) {
            maxEndingHere = Math.max(arr[i], maxEndingHere + arr[i]);
            maxSoFar = Math.max(maxSoFar, maxEndingHere);
        }
        
        return maxSoFar;
    }
    
    // Activity Selection - pick most non-overlapping activities
    // Greedy: always pick earliest finish time
    // Time: O(n log n) for sorting, Space: O(1)
    static class Activity {
        int start, finish;
        Activity(int s, int f) { start = s; finish = f; }
    }
    
    public static int activitySelection(Activity[] activities) {
        // Sort by finish time
        Arrays.sort(activities, (a, b) -> a.finish - b.finish);
        
        int count = 1;
        int lastFinish = activities[0].finish;
        
        for (int i = 1; i < activities.length; i++) {
            if (activities[i].start >= lastFinish) {
                count++;
                lastFinish = activities[i].finish;
            }
        }
        
        return count;
    }
    
    public static void main(String[] args) {
        TestHelper.printHeader("MODULE 2: PROBLEM SOLVING TECHNIQUES");
        
        testTwoPointer();
        testSlidingWindow();
        testDivideAndConquer();
        testGreedy();
        demonstrateComplexity();
        
        TestHelper.printSummary();
    }
    
    private static void testTwoPointer() {
        TestHelper.printSubheader("Two Pointer Technique");
        
        int[] sorted = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        TestHelper.testArray("Two Sum (target=10)", 
            new int[]{2, 7}, twoSumTwoPointer(sorted, 10));
        
        int[] withDups = {1, 1, 2, 2, 3, 4, 4, 5};
        int uniqueCount = removeDuplicates(withDups);
        TestHelper.test("Remove Duplicates - count", 5, uniqueCount);
        
        int[] heights = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        TestHelper.test("Max Water Container", 49, maxWaterContainer(heights));
    }
    
    private static void testSlidingWindow() {
        TestHelper.printSubheader("Sliding Window Technique");
        
        int[] arr = {1, 4, 2, 10, 23, 3, 1, 0, 20};
        TestHelper.test("Max Sum Subarray (k=4) - Brute", 39, 
            maxSumSubarrayBruteForce(arr, 4));
        TestHelper.test("Max Sum Subarray (k=4) - Sliding", 39, 
            maxSumSubarraySlidingWindow(arr, 4));
        
        TestHelper.test("Longest Substring Without Repeating", 3, 
            lengthOfLongestSubstring("abcabcbb"));
        TestHelper.test("Longest Substring Without Repeating", 1, 
            lengthOfLongestSubstring("bbbbb"));
        
        TestHelper.test("Min Window Substring", "BANC", 
            minWindowSubstring("ADOBECODEBANC", "ABC"));
    }
    
    private static void testDivideAndConquer() {
        TestHelper.printSubheader("Divide and Conquer");
        
        int[] arr = {12, 3, 5, 7, 19, 1, 4, 8};
        int[] original = arr.clone();
        mergeSort(arr, 0, arr.length - 1);
        TestHelper.testArray("Merge Sort", 
            new int[]{1, 3, 4, 5, 7, 8, 12, 19}, arr);
        
        TestHelper.test("Quick Select (3rd smallest)", 4, 
            quickSelect(original.clone(), 3));
        
        int[] subarray = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        TestHelper.test("Maximum Subarray Sum", 6, maxSubarraySum(subarray));
    }
    
    private static void testGreedy() {
        TestHelper.printSubheader("Greedy Algorithms");
        
        Activity[] activities = {
            new Activity(1, 3), new Activity(2, 4),
            new Activity(3, 5), new Activity(0, 6),
            new Activity(5, 7), new Activity(8, 9),
            new Activity(5, 9)
        };
        
        TestHelper.test("Activity Selection", 4, activitySelection(activities));
    }
    
    private static void demonstrateComplexity() {
        TestHelper.printSubheader("Complexity Comparison");
        
        int[] testArr = new int[10000];
        Random rand = new Random(42);
        for (int i = 0; i < testArr.length; i++) {
            testArr[i] = rand.nextInt(1000);
        }
        
        System.out.println("\n📊 Sliding Window vs Brute Force (k=100)");
        ComplexityAnalyzer.compareApproaches(
            "Brute Force O(n*k)", 
            () -> maxSumSubarrayBruteForce(testArr, 100),
            "Sliding Window O(n)", 
            () -> maxSumSubarraySlidingWindow(testArr, 100)
        );
        
        ComplexityAnalyzer.printComplexityInfo(
            "Sliding Window", "O(n)", "O(1)",
            "Reuses computation from previous window"
        );
    }
}

// Quick reference:
// - Two pointers: sorted arrays, O(n²) → O(n)
// - Sliding window: subarrays/substrings, reuse computation
// - Divide & conquer: split, solve, merge (merge sort, quick sort)
// - Greedy: pick local best (needs proof it works globally)
